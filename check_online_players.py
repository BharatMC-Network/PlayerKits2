import paramiko

client = paramiko.SSHClient()
client.set_missing_host_key_policy(paramiko.AutoAddPolicy())
client.connect('157.15.98.189', username='root', password='AtPWsUQvnh3cFlcjrhM3', timeout=5)

stdin, stdout, stderr = client.exec_command('redis-cli -a "BharatMC_Redis@2580" HGETALL network:player_servers')
lines = stdout.readlines()
found = False
for i in range(0, len(lines), 2):
    pname = lines[i].strip()
    srv = lines[i+1].strip() if i+1 < len(lines) else ''
    if pname in ['brdshado', 'roizplayz']:
        print(f'Player {pname} is currently ON SERVER: {srv}')
        found = True
if not found:
    print('Neither brdshado nor roizplayz is currently in network:player_servers')

client.close()
