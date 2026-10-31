import paramiko

client = paramiko.SSHClient()
client.set_missing_host_key_policy(paramiko.AutoAddPolicy())
client.connect('157.15.98.189', username='root', password='AtPWsUQvnh3cFlcjrhM3')
stdin, stdout, stderr = client.exec_command('''redis-cli -a "BharatMC_Redis@2580" XADD bmc:social:events "*" event_id "test-123" event_type "DM_SENT" event_version "1.0" source_uuid "7895b490-318f-43db-9f1c-5e7d9d786558" target_uuid "dbfb788c-e78a-343f-ba34-9f3db55129c0" sender_name "RoizPlayz" receiver_name "brdShado" game_ciphertext "dGVzdA==" game_iv "AAAAAAAAAAAAAAAA" game_auth_tag "AAAAAAAAAAAAAAAA"''')
print("XADD:\n", stdout.read().decode('utf-8'))
client.close()
