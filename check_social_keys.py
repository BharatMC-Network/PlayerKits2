import paramiko

client = paramiko.SSHClient()
client.set_missing_host_key_policy(paramiko.AutoAddPolicy())
client.connect('157.15.98.189', username='root', password='AtPWsUQvnh3cFlcjrhM3', timeout=5)

stdin, stdout, stderr = client.exec_command("sudo -u postgres psql -d bharatmc_main -c 'SELECT uuid, substring(game_public_key from 1 for 25) as gpk, substring(web_public_key from 1 for 25) as wpk FROM social_keys;'")
print(stdout.read().decode('utf-8'))

client.close()
