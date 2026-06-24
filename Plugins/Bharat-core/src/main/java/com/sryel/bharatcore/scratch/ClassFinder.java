package com.sryel.bharatcore.scratch;

public class ClassFinder {
    public static void main(String[] args) {
        try {
            Class.forName("revxrsal.commands.annotation.Suggestion");
            System.out.println("Found Suggestion");
        } catch (ClassNotFoundException e) {
            System.out.println("Suggestion NOT found");
        }
        try {
            Class.forName("revxrsal.commands.annotation.AutoComplete");
            System.out.println("Found AutoComplete");
        } catch (ClassNotFoundException e) {
            System.out.println("AutoComplete NOT found");
        }
        try {
            Class.forName("revxrsal.commands.bukkit.actor.BukkitCommandActor");
            System.out.println("Found BukkitCommandActor");
        } catch (ClassNotFoundException e) {
            System.out.println("BukkitCommandActor NOT found");
        }
    }
}
