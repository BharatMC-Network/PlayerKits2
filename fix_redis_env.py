import paramiko

client = paramiko.SSHClient()
client.set_missing_host_key_policy(paramiko.AutoAddPolicy())
client.connect('157.15.98.189', username='root', password='AtPWsUQvnh3cFlcjrhM3')
stdin, stdout, stderr = client.exec_command('sed -i \'s/REDIS_PASSWORD=.*/REDIS_PASSWORD="BharatMC_Redis@2580"/\' /var/www/bharatmc-backend/backend/.env && pm2 restart bmc-backend')
print("STDOUT:\n", stdout.read().decode('utf-8'))
print("STDERR:\n", stderr.read().decode('utf-8'))
client.close()

