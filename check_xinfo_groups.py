import paramiko

client = paramiko.SSHClient()
client.set_missing_host_key_policy(paramiko.AutoAddPolicy())
client.connect('157.15.98.189', username='root', password='AtPWsUQvnh3cFlcjrhM3', timeout=5)

stdin, stdout, stderr = client.exec_command('redis-cli -a "BharatMC_Redis@2580" XINFO GROUPS bmc:social:events')
print("XINFO GROUPS:\n", stdout.read().decode('utf-8'))

client.close()
