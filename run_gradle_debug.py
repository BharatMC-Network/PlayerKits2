import paramiko

ssh = paramiko.SSHClient()
ssh.set_missing_host_key_policy(paramiko.AutoAddPolicy())
ssh.connect('157.15.98.189', username='root', password='AtPWsUQvnh3cFlcjrhM3', timeout=10)

stdin, stdout, stderr = ssh.exec_command('ls -la /tmp/bharatmc-login/gradlew')
print('GRADLEW PERMS:\n', stdout.read().decode())

cmd = '''
export JAVA_HOME=/opt/java/jdk-25.0.5+8
export PATH=$JAVA_HOME/bin:$PATH
cd /tmp/bharatmc-login
chmod +x ./gradlew
sh ./gradlew shadowJar --no-daemon --stacktrace
'''
stdin, stdout, stderr = ssh.exec_command(cmd)
print('STDOUT:\n', stdout.read().decode())
print('STDERR:\n', stderr.read().decode())
ssh.close()

