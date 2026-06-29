package com.sryel.bharatcore.commands;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.utils.CC;
import com.sryel.bharatcore.manager.ReportManager;
import org.bukkit.entity.Player;
import revxrsal.commands.annotation.Command;
import revxrsal.commands.annotation.Description;
import revxrsal.commands.annotation.Suggest;
import revxrsal.commands.annotation.Usage;
import revxrsal.commands.annotation.Optional;

public class ReportCommand {

    private final BharatCore plugin;

    public ReportCommand(BharatCore plugin) {
        this.plugin = plugin;
    }

    @Command("report")
    @Description("Report a player for breaking rules")
    @Usage("/report <player> <reason>")
    public void report(Player player, @Suggest("@players") Player target, @Optional String reason) {
        if (reason == null || reason.isEmpty()) {
            com.sryel.bharatcore.utils.DialogManager.showTextInput(player, "REPORT: " + target.getName(), "Reason for report:", "", (input) -> {
                player.performCommand("report " + target.getName() + " " + input);
            }, null);
            return;
        }
        plugin.getReportManager().handleReport(player, target.getName(), reason);
    }

    @Command("helpop")
    @Description("Request help from online staff")
    @Usage("/helpop <message>")
    public void helpOp(Player player, @Optional String message) {
        if (message == null || message.isEmpty()) {
            com.sryel.bharatcore.utils.DialogManager.showTextInput(player, "REQUEST HELP", "How can we help you?", "", (input) -> {
                player.performCommand("helpop " + input);
            }, null);
            return;
        }
        plugin.getReportManager().handleHelpOp(player, message);
    }

    @Command("reports")
    @Description("View the list of recent reports")
    @revxrsal.commands.bukkit.annotation.CommandPermission("bharatcore.reports.view")
    public void viewReports(org.bukkit.command.CommandSender sender) {
        java.util.List<ReportManager.ReportData> history = plugin.getReportManager().getReportHistory();
        if (history.isEmpty()) {
            CC.send(sender, "<red>There are no recent reports.");
            return;
        }

        CC.send(sender, "<#FF0000><bold>RECENT REPORTS (" + history.size() + ")");
        for (ReportManager.ReportData data : history) {
            long ago = (System.currentTimeMillis() - data.getTimestamp()) / 1000L / 60L;
            CC.send(sender, " <#FF0000>• <yellow>" + data.getReporter() + " <gray>reported <red>" + data.getTarget() + " <gray>(" + ago + "m ago)");
            CC.send(sender, "   <gray>Reason: <white>" + data.getReason());
        }
    }

    @Command("reportsclear")
    @Description("Clear the report history")
    @revxrsal.commands.bukkit.annotation.CommandPermission("bharatcore.reports.admin")
    public void clearReports(org.bukkit.command.CommandSender sender) {
        plugin.getReportManager().clearHistory();
        CC.send(sender, "<green>Report history has been cleared.");
    }
}
