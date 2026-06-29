import re

path = r'd:\BharatMC\BharatMC V5.0\Plugins\Bharat-core\src\main\java\com\sryel\bharatcore\utils\TeamGUI.java'
with open(path, 'r', encoding='utf-8') as f:
    lines = f.readlines()

for i, line in enumerate(lines):
    if 'form.button' in line or '.button1' in line or '.button2' in line:
        line = line.replace('§b', '§1').replace('§a', '§2').replace('§e', '§0').replace('§c', '§4').replace('§d', '§5').replace('§7', '§8')
        lines[i] = line
        
    if 'viewer.performCommand("team disband");' in line:
        lines[i] = line.replace('viewer.performCommand("team disband");', 'BharatCore.getInstance().getTeamManager().disbandTeam(team.getLeader());\n                        CC.send(viewer, "&c&lTEAM DISBANDED! &7Your team and its data have been removed.");')

with open(path, 'w', encoding='utf-8', newline='') as f:
    f.writelines(lines)
