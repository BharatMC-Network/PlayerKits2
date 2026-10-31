import paramiko

client = paramiko.SSHClient()
client.set_missing_host_key_policy(paramiko.AutoAddPolicy())
client.connect('157.15.98.189', username='root', password='AtPWsUQvnh3cFlcjrhM3')
stdin, stdout, stderr = client.exec_command('redis-cli -a "BharatMC_Redis@2580" xrevrange bmc:social:events + - COUNT 3')
print("REDIS STREAM RECENT EVENTS:\n", stdout.read().decode('utf-8'))
client.close()

