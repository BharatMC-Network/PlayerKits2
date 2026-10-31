import paramiko

client = paramiko.SSHClient()
client.set_missing_host_key_policy(paramiko.AutoAddPolicy())
client.connect('157.15.98.189', username='root', password='AtPWsUQvnh3cFlcjrhM3')
stdin, stdout, stderr = client.exec_command("sudo -u postgres psql -d bharatmc_main -c 'SELECT id, sender_name, receiver_name, sender_uuid, receiver_uuid, substring(game_ciphertext from 1 for 15) as gc, substring(web_ciphertext from 1 for 15) as wc, sent_at FROM social_messages ORDER BY id DESC LIMIT 5;'")
print("RECENT MSGS:\n", stdout.read().decode('utf-8'))

stdin, stdout, stderr = client.exec_command('pm2 logs bmc-backend --lines 20 --nostream')
print("PM2 BACKEND LOGS:\n", stdout.read().decode('utf-8'))

client.close()
