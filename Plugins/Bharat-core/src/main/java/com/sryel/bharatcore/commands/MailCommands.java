package com.sryel.bharatcore.commands;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.utils.CC;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;
import revxrsal.commands.annotation.Command;
import revxrsal.commands.annotation.Description;
import revxrsal.commands.annotation.Suggest;
import revxrsal.commands.annotation.Usage;
import revxrsal.commands.annotation.Subcommand;

import java.util.UUID;

@Command("mail")
public class MailCommands {

    private final BharatCore plugin;

    public MailCommands(BharatCore plugin) {
        this.plugin = plugin;
    }

    @Subcommand("send")
    @Description("Send an offline message to a player")
    @Usage("/mail send <player> <message>")
    public void sendMail(Player sender, @Suggest("@players") OfflinePlayer target, String[] messageArgs) {
        if (!plugin.isModuleEnabled("social")) {
            CC.send(sender, "<error>The social module is disabled.");
            return;
        }

        if (sender.getUniqueId().equals(target.getUniqueId())) {
            CC.send(sender, "<error>You cannot mail yourself!");
            return;
        }

        String message = String.join(" ", messageArgs);
        plugin.getSocialManager().sendMail(target.getUniqueId(), sender.getName(), message);
        CC.send(sender, "<success>Mail sent to <warning>" + target.getName() + "<success>.");
    }

    @Subcommand("read")
    @Description("Read your received mail")
    public void readMail(Player sender) {
        if (!plugin.isModuleEnabled("social")) {
            CC.send(sender, "<error>The social module is disabled.");
            return;
        }

        plugin.getSocialManager().getMailAsync(sender.getUniqueId(), mails -> {
            if (mails.isEmpty()) {
                CC.send(sender, "<gray>You have no mail.");
                return;
            }

            CC.send(sender, "<#FFE474><bold>--- YOUR MAIL ---</bold>");
            for (com.sryel.bharatcore.model.Mail mail : mails) {
                String date = new java.text.SimpleDateFormat("MMM dd HH:mm").format(mail.getSentAt());
                CC.send(sender, "<gray>[" + date + "] <white>" + mail.getSenderName() + "<gray>: <white>" + mail.getMessage());
            }
            CC.send(sender, "<gray>Use <white>/mail clear <gray>to delete all mail.");
        });
    }

    @Subcommand("clear")
    @Description("Clear all your received mail")
    public void clearMail(Player sender) {
        if (!plugin.isModuleEnabled("social")) {
            CC.send(sender, "<error>The social module is disabled.");
            return;
        }

        plugin.getSocialManager().clearMail(sender.getUniqueId());
        CC.send(sender, "<success>All mail cleared.");
    }
}
