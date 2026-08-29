package com.bharatmc.login.command;

import com.bharatmc.login.BharatLogin;
import com.bharatmc.login.command.impl.*;
import com.velocitypowered.api.command.SimpleCommand;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UserCommandRouter implements SimpleCommand {

    private final Map<String, BaseAuthCommand> commands = new HashMap<>();

    public UserCommandRouter(BharatLogin plugin) {
        commands.put("login", new LoginCommand(plugin));
        commands.put("l", commands.get("login"));

        commands.put("register", new RegisterCommand(plugin));
        commands.put("reg", commands.get("register"));

        commands.put("2fa", new TwoFactorCommand(plugin));

        commands.put("changepassword", new ChangePasswordCommand(plugin));
        commands.put("changepass", commands.get("changepassword"));

        commands.put("premium", new PremiumCommand(plugin));
        commands.put("cracked", new CrackedCommand(plugin));
        
        commands.put("unregister", new UnregisterCommand(plugin));
        
        commands.put("logout", new LogoutCommand(plugin));
        commands.put("destroysession", commands.get("logout"));
    }

    @Override
    public boolean hasPermission(Invocation invocation) {
        return true;
    }

    @Override
    public void execute(Invocation invocation) {
        String alias = invocation.alias().toLowerCase();
        BaseAuthCommand cmd = commands.get(alias);
        if (cmd != null) {
            cmd.execute(invocation);
        }
    }

    @Override
    public List<String> suggest(Invocation invocation) {
        String alias = invocation.alias().toLowerCase();
        BaseAuthCommand cmd = commands.get(alias);
        if (cmd != null) {
            return cmd.suggest(invocation);
        }
        return java.util.Collections.emptyList();
    }
}
