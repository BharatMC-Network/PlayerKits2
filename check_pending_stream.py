import paramiko

client = paramiko.SSHClient()
client.set_missing_host_key_policy(paramiko.AutoAddPolicy())
client.connect('157.15.98.189', username='root', password='AtPWsUQvnh3cFlcjrhM3', timeout=5)

stdin, stdout, stderr = client.exec_command('redis-cli -a "BharatMC_Redis@2580" XPENDING bmc:social:events grp:velocity - + 10')
print("XPENDING:\n", stdout.read().decode('utf-8'))

stdin, stdout, stderr = client.exec_command('redis-cli -a "BharatMC_Redis@2580" XREADGROUP GROUP grp:velocity velocity-1 COUNT 5 STREAMS bmc:social:events 0')
print("PENDING MESSAGES IN grp:velocity:\n", stdout.read().decode('utf-8'))

client.close()
