package com.sryel.bharatcore.model;

import java.util.List;

public class CustomCommandMeta {
    private final String name;
    private final List<String> aliases;
    private final String permission;
    private final List<String> messages;

    public CustomCommandMeta(String name, List<String> aliases, String permission, List<String> messages) {
        this.name = name;
        this.aliases = aliases;
        this.permission = permission;
        this.messages = messages;
    }

    public String getName() { return name; }
    public List<String> getAliases() { return aliases; }
    public String getPermission() { return permission; }
    public List<String> getMessages() { return messages; }
}
