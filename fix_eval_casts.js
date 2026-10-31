const fs = require('fs');

// 1. Update RedisManager.java
let rm = fs.readFileSync('Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/RedisManager.java', 'utf8');

// Replace:
// Long result = withCommands(cmd -> cmd.eval(lua, io.lettuce.core.ScriptOutputType.INTEGER,
// with:
// Long result = com.bharatmc.login.util.RedisNumberUtils.toLong(withCommands(cmd -> cmd.eval(lua, io.lettuce.core.ScriptOutputType.INTEGER, ...)));

rm = rm.replace(
    'Long result = withCommands(cmd -> cmd.eval(lua, io.lettuce.core.ScriptOutputType.INTEGER,\n                new String[]{key}, String.valueOf(ttlSeconds), ownerVal, connId));',
    'Long result = com.bharatmc.login.util.RedisNumberUtils.toLong(withCommands(cmd -> cmd.<Object>eval(lua, io.lettuce.core.ScriptOutputType.INTEGER,\n                new String[]{key}, String.valueOf(ttlSeconds), ownerVal, connId)));'
);

rm = rm.replace(
    'Long result = withCommands(cmd -> cmd.eval(lua, io.lettuce.core.ScriptOutputType.INTEGER,\n                new String[]{key}, connId));',
    'Long result = com.bharatmc.login.util.RedisNumberUtils.toLong(withCommands(cmd -> cmd.<Object>eval(lua, io.lettuce.core.ScriptOutputType.INTEGER,\n                new String[]{key}, connId)));'
);

rm = rm.replace(
    'Long result = withCommands(cmd -> cmd.eval(lua, io.lettuce.core.ScriptOutputType.INTEGER,\n                new String[]{key}, connId, String.valueOf(ownerTtlSeconds), String.valueOf(ttlMs)));',
    'Long result = com.bharatmc.login.util.RedisNumberUtils.toLong(withCommands(cmd -> cmd.<Object>eval(lua, io.lettuce.core.ScriptOutputType.INTEGER,\n                new String[]{key}, connId, String.valueOf(ownerTtlSeconds), String.valueOf(ttlMs))));'
);

rm = rm.replace(
    'Long result = withCommands(cmd -> cmd.eval(lua, io.lettuce.core.ScriptOutputType.INTEGER,\n                new String[]{key}, connId, String.valueOf(ttlSeconds), newTimestamp));',
    'Long result = com.bharatmc.login.util.RedisNumberUtils.toLong(withCommands(cmd -> cmd.<Object>eval(lua, io.lettuce.core.ScriptOutputType.INTEGER,\n                new String[]{key}, connId, String.valueOf(ttlSeconds), newTimestamp)));'
);

rm = rm.replace(
    'Long attempts = withCommands(cmd -> cmd.eval(script, io.lettuce.core.ScriptOutputType.INTEGER, new String[]{key}));',
    'Long attempts = com.bharatmc.login.util.RedisNumberUtils.toLong(withCommands(cmd -> cmd.<Object>eval(script, io.lettuce.core.ScriptOutputType.INTEGER, new String[]{key})));'
);

rm = rm.replace(
    'Long attempts = withCommands(cmd -> cmd.eval(script, io.lettuce.core.ScriptOutputType.INTEGER, new String[]{key}));',
    'Long attempts = com.bharatmc.login.util.RedisNumberUtils.toLong(withCommands(cmd -> cmd.<Object>eval(script, io.lettuce.core.ScriptOutputType.INTEGER, new String[]{key})));'
);

fs.writeFileSync('Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/database/RedisManager.java', rm, 'utf8');
console.log('Updated RedisManager.java with RedisNumberUtils');

// 2. Update BharatLogin.java
let bl = fs.readFileSync('Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java', 'utf8');

bl = bl.replace(
    'Long globalJoins = redisManager.withCommands(cmd -> cmd.eval(throttleScript, io.lettuce.core.ScriptOutputType.INTEGER, new String[]{globalThrottleKey}));',
    'Long globalJoins = com.bharatmc.login.util.RedisNumberUtils.toLong(redisManager.withCommands(cmd -> cmd.<Object>eval(throttleScript, io.lettuce.core.ScriptOutputType.INTEGER, new String[]{globalThrottleKey})));'
);

bl = bl.replace(
    'Long joinsThisSecond = redisManager.withCommands(cmd -> cmd.eval(throttleScript, io.lettuce.core.ScriptOutputType.INTEGER, new String[]{throttleKey}));',
    'Long joinsThisSecond = com.bharatmc.login.util.RedisNumberUtils.toLong(redisManager.withCommands(cmd -> cmd.<Object>eval(throttleScript, io.lettuce.core.ScriptOutputType.INTEGER, new String[]{throttleKey})));'
);

fs.writeFileSync('Plugins/inhouse/velocity/bharatmc-login/src/main/java/com/bharatmc/login/BharatLogin.java', bl, 'utf8');
console.log('Updated BharatLogin.java with RedisNumberUtils');

