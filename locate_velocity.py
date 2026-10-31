import paramiko

client = paramiko.SSHClient()
client.set_missing_host_key_policy(paramiko.AutoAddPolicy())
client.connect('157.15.98.189', username='root', password='AtPWsUQvnh3cFlcjrhM3', timeout=5)

stdin, stdout, stderr = client.exec_command('ps -eo pid,user,args | grep -i velocity | grep -v grep')
print('VELOCITY PROCESSES:\n', stdout.read().decode('utf-8'))

stdin, stdout, stderr = client.exec_command('find / -name "velocity.toml" 2>/dev/null')
print('VELOCITY TOML:\n', stdout.read().decode('utf-8'))

client.close()
