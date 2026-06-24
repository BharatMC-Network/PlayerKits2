package net.bharatmc.bmctools.items;

public enum ToolType {
    HYPER_PICKAXE("pickaxe", "Hyper_Pickaxe"),
    LUMBERJACK_AXE("axe", "Lumberjack_Axe"),
    CULTIVATOR_HOE("hoe", "Cultivator_Hoe"),
    INFINITE_PEARL("pearl", "Infinite_Pearl");

    private final String argument;
    private final String configPath;

    ToolType(String argument, String configPath) {
        this.argument = argument;
        this.configPath = configPath;
    }

    public String getArgument() {
        return argument;
    }

    public String getConfigPath() {
        return configPath;
    }

    public static ToolType fromArgument(String value) {
        if (value == null) {
            return null;
        }
        for (ToolType type : values()) {
            if (type.argument.equalsIgnoreCase(value) || type.name().equalsIgnoreCase(value)) {
                return type;
            }
        }
        return null;
    }
}
