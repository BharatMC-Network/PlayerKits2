import paramiko

client = paramiko.SSHClient()
client.set_missing_host_key_policy(paramiko.AutoAddPolicy())
client.connect('157.15.98.189', username='root', password='AtPWsUQvnh3cFlcjrhM3')

cmd1 = 'find / -name "*bharatmc-social*" -o -name "*BharatMCSocial*" 2>/dev/null'
stdin, stdout, stderr = client.exec_command(cmd1)
print("SOCIAL FILES:\n", stdout.read().decode('utf-8'))

cmd2 = 'ps aux | grep -iE "velocity|paper|screen|tmux"'
stdin, stdout, stderr = client.exec_command(cmd2)
print("RUNNING PROCESSES:\n", stdout.read().decode('utf-8'))

client.close()

