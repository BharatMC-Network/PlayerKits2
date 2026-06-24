package net.bharatmc.sync.velocity.validation;

import java.util.*;
import java.util.regex.Pattern;

/**
 * Command Validator for Velocity Plugin
 * Validates and sanitizes commands to prevent injection attacks
 */
public class CommandValidator {
    
    // Allowed command prefixes
    private static final Set<String> ALLOWED_COMMAND_PREFIXES = Set.of(
        "give", "gamemode", "tp", "teleport", "effect", "enchant", "title", "tell", "msg",
        "kick", "ban", "pardon", "whitelist", "op", "deop", "permission", "group",
        "money", "balance", "pay", "eco", "economy", "shop", "store", "kit", "home",
        "spawn", "warp", "back", "tpa", "tpahere", "tpaccept", "tpdeny", "tpcancel",
        "fly", "god", "vanish", "speed", "heal", "feed", "repair", "fix", "clear",
        "weather", "time", "day", "night", "sun", "rain", "thunder", "storm",
        "gamerule", "difficulty", "peaceful", "easy", "normal", "hard",
        "world", "worldborder", "spreadplayers", "playsound", "stopsound",
        "particle", "execute", "summon", "kill", "killall", "butcher",
        "mob", "entity", "item", "block", "fill", "setblock", "clone",
        "testfor", "testforblock", "testforblocks", "scoreboard", "team",
        "advancement", "recipe", "loot", "data", "datapack", "function",
        "schedule", "tellraw", "me", "say", "broadcast", "announce"
    );
    
    // Dangerous command patterns to block
    private static final Set<Pattern> DANGEROUS_PATTERNS = Set.of(
        Pattern.compile(".*\\b(rm|del|delete|format|fdisk|mkfs|dd|shutdown|reboot|halt|poweroff)\\b.*", Pattern.CASE_INSENSITIVE),
        Pattern.compile(".*\\b(sudo|su|runas|exec|system|cmd|powershell|bash|sh|zsh|fish)\\b.*", Pattern.CASE_INSENSITIVE),
        Pattern.compile(".*\\b(net|ping|tracert|nslookup|dig|wget|curl|ftp|telnet|ssh|scp|rsync)\\b.*", Pattern.CASE_INSENSITIVE),
        Pattern.compile(".*\\b(reg|registry|regedit|gpedit|msconfig|services|taskmgr|taskkill)\\b.*", Pattern.CASE_INSENSITIVE),
        Pattern.compile(".*\\b(attrib|chmod|chown|chgrp|umask|passwd|useradd|userdel|groupadd|groupdel)\\b.*", Pattern.CASE_INSENSITIVE),
        Pattern.compile(".*\\b(echo|cat|type|more|less|head|tail|grep|awk|sed|sort|uniq|cut|tr)\\b.*", Pattern.CASE_INSENSITIVE),
        Pattern.compile(".*\\b(ps|top|htop|kill|killall|pkill|killall|nohup|bg|fg|jobs)\\b.*", Pattern.CASE_INSENSITIVE),
        Pattern.compile(".*\\b(mount|umount|fstab|df|du|lsblk|blkid|parted|fdisk|gdisk)\\b.*", Pattern.CASE_INSENSITIVE),
        Pattern.compile(".*\\b(ifconfig|ip|route|arp|netstat|ss|tcpdump|wireshark|nmap)\\b.*", Pattern.CASE_INSENSITIVE),
        Pattern.compile(".*\\b(crontab|at|anacron|systemctl|service|init|rc)\\b.*", Pattern.CASE_INSENSITIVE)
    );
    
    // Maximum command length
    private static final int MAX_COMMAND_LENGTH = 1000;
    
    // Maximum number of arguments
    private static final int MAX_ARGUMENTS = 50;
    
    /**
     * Validate a command for safety
     */
    public ValidationResult validateCommand(String command) {
        if (command == null || command.trim().isEmpty()) {
            return new ValidationResult(false, "Command cannot be empty");
        }
        
        // Trim and normalize
        command = command.trim();
        
        // Check length
        if (command.length() > MAX_COMMAND_LENGTH) {
            return new ValidationResult(false, "Command too long (max " + MAX_COMMAND_LENGTH + " characters)");
        }
        
        // Check for dangerous patterns
        for (Pattern pattern : DANGEROUS_PATTERNS) {
            if (pattern.matcher(command).matches()) {
                return new ValidationResult(false, "Command contains dangerous patterns");
            }
        }
        
        // Parse command parts
        String[] parts = command.split("\\s+");
        if (parts.length > MAX_ARGUMENTS) {
            return new ValidationResult(false, "Too many arguments (max " + MAX_ARGUMENTS + ")");
        }
        
        // Check if command starts with allowed prefix
        if (parts.length > 0) {
            String commandName = parts[0].toLowerCase();
            
            // Remove leading slash if present
            if (commandName.startsWith("/")) {
                commandName = commandName.substring(1);
            }
            
            if (!ALLOWED_COMMAND_PREFIXES.contains(commandName)) {
                return new ValidationResult(false, "Command not allowed: " + commandName);
            }
        }
        
        // Check for suspicious characters
        if (containsSuspiciousCharacters(command)) {
            return new ValidationResult(false, "Command contains suspicious characters");
        }
        
        return new ValidationResult(true, "Command is valid");
    }
    
    /**
     * Sanitize a command by removing dangerous elements
     */
    public String sanitizeCommand(String command) {
        if (command == null || command.trim().isEmpty()) {
            return "";
        }
        
        // Trim and normalize
        command = command.trim();
        
        // Remove leading slash if present
        if (command.startsWith("/")) {
            command = command.substring(1);
        }
        
        // Remove dangerous characters
        command = command.replaceAll("[;&|`$(){}[\\]<>\"'\\\\]", "");
        
        // Remove multiple spaces
        command = command.replaceAll("\\s+", " ");
        
        // Trim again
        command = command.trim();
        
        return command;
    }
    
    /**
     * Check if command contains suspicious characters
     */
    private boolean containsSuspiciousCharacters(String command) {
        // Check for shell metacharacters
        String suspiciousChars = ";&|`$(){}[]<>\"'\\";
        for (char c : suspiciousChars.toCharArray()) {
            if (command.indexOf(c) != -1) {
                return true;
            }
        }
        
        // Check for command chaining
        if (command.contains("&&") || command.contains("||") || command.contains(";")) {
            return true;
        }
        
        // Check for redirection
        if (command.contains(">") || command.contains("<") || command.contains("|")) {
            return true;
        }
        
        return false;
    }
    
    /**
     * Get list of allowed command prefixes
     */
    public Set<String> getAllowedCommandPrefixes() {
        return new HashSet<>(ALLOWED_COMMAND_PREFIXES);
    }
    
    /**
     * Check if a command prefix is allowed
     */
    public boolean isCommandAllowed(String commandPrefix) {
        if (commandPrefix == null) {
            return false;
        }
        
        // Remove leading slash if present
        if (commandPrefix.startsWith("/")) {
            commandPrefix = commandPrefix.substring(1);
        }
        
        return ALLOWED_COMMAND_PREFIXES.contains(commandPrefix.toLowerCase());
    }
    
    /**
     * Validation result class
     */
    public static class ValidationResult {
        private final boolean valid;
        private final String message;
        
        public ValidationResult(boolean valid, String message) {
            this.valid = valid;
            this.message = message;
        }
        
        public boolean isValid() {
            return valid;
        }
        
        public String getMessage() {
            return message;
        }
        
        @Override
        public String toString() {
            return "ValidationResult{" +
                    "valid=" + valid +
                    ", message='" + message + '\'' +
                    '}';
        }
    }
}
