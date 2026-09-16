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
    public void report(Player player, @Suggest("@players") Player target, @Optional String[] reasonArgs) {
        if (reasonArgs == null || reasonArgs.length == 0) {
            com.sryel.bharatcore.utils.DialogManager.showTextInput(player, "REPORT: " + target.getName(), "Reason for report:", "", (input) -> {
                player.performCommand("report " + target.getName() + " " + input);
            }, null);
            return;
        }
        String reason = String.join(" ", reasonArgs);
        plugin.getReportManager().handleReport(player, target.getName(), reason);
    }

    @Command("helpop")
    @Description("Request help from online staff")
    @Usage("/helpop <message>")
    public void helpOp(Player player, @Optional String[] messageArgs) {
        if (messageArgs == null || messageArgs.length == 0) {
            com.sryel.bharatcore.utils.DialogManager.showTextInput(player, "REQUEST HELP", "How can we help you?", "", (input) -> {
                player.performCommand("helpop " + input);
            }, null);
            return;
        }
        String message = String.join(" ", messageArgs);
        plugin.getReportManager().handleHelpOp(player, message);
    }

    @Command("reports")
    @Description("View the list of recent reports")
    @revxrsal.commands.bukkit.annotation.CommandPermission("bharatcore.reports.view")
    public void viewReports(org.bukkit.command.CommandSender sender) {
        java.util.List<ReportManager.ReportData> history = plugin.getReportManager().getReportHistory();
        if (history.isEmpty()) {
            CC.send(sender, "<error>There are no recent reports.");
            return;
        }

        CC.send(sender, "<#FF0000><bold>RECENT REPORTS (" + history.size() + ")");
        for (ReportManager.ReportData data : history) {
            long ago = (System.currentTimeMillis() - data.getTimestamp()) / 1000L / 60L;
            CC.send(sender, " <#FF0000>• <warning>" + data.getReporter() + " <gray>reported <error>" + data.getTarget() + " <gray>(" + ago + "m ago)");
            CC.send(sender, "   <gray>Reason: <white>" + data.getReason());
        }
    }

    @Command("reportsclear")
    @Description("Clear the report history")
    @revxrsal.commands.bukkit.annotation.CommandPermission("bharatcore.reports.admin")
    public void clearReports(org.bukkit.command.CommandSender sender) {
        plugin.getReportManager().clearHistory();
        CC.send(sender, "<success>Report history has been cleared.");
    }
}
