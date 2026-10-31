import paramiko

client = paramiko.SSHClient()
client.set_missing_host_key_policy(paramiko.AutoAddPolicy())
client.connect('157.15.98.189', username='root', password='AtPWsUQvnh3cFlcjrhM3', timeout=5)

stdin, stdout, stderr = client.exec_command('redis-cli -a "BharatMC_Redis@2580" CLIENT LIST')
for line in stdout:
    print(line.strip())

client.close()
