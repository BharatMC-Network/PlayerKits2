import paramiko
import os
import tarfile

SSH_HOST = "157.15.98.189"
SSH_USER = "root"
SSH_PASS = "AtPWsUQvnh3cFlcjrhM3"

print("[1] Creating tar of bharatmc-login source...")
tar_path = "bharatmc-login-src.tar.gz"
with tarfile.open(tar_path, "w:gz") as tar:
    tar.add("Plugins/inhouse/velocity/bharatmc-login", arcname="bharatmc-login")

print("[2] Connecting to VPS...")
ssh = paramiko.SSHClient()
ssh.set_missing_key_policy = getattr(ssh, 'set_missing_host_key_policy', None)
ssh.set_missing_host_key_policy(paramiko.AutoAddPolicy())
ssh.connect(SSH_HOST, username=SSH_USER, password=SSH_PASS, timeout=10)

sftp = ssh.open_sftp()
print("[3] Uploading source tar to VPS /tmp...")
sftp.put(tar_path, "/tmp/bharatmc-login-src.tar.gz")
sftp.close()

build_cmd = """
cd /tmp
rm -rf bharatmc-login
tar -xzf bharatmc-login-src.tar.gz
cd bharatmc-login
sed -i 's/\\r$//' gradlew
chmod +x gradlew
export JAVA_HOME=/opt/java/jdk-25.0.5+8
export PATH=$JAVA_HOME/bin:$PATH
./gradlew shadowJar --no-daemon
"""

print("[4] Building shadowJar on VPS using Adoptium JDK 25...")
stdin, stdout, stderr = ssh.exec_command(build_cmd)

for line in iter(stdout.readline, ""):
    print(line, end="")

err_lines = stderr.read().decode()
if err_lines:
    print("STDERR:", err_lines)

exit_code = stdout.channel.recv_exit_status()
print(f"BUILD EXIT CODE: {exit_code}")

if exit_code == 0:
    print("[5] Downloading compiled jar...")
    sftp = ssh.open_sftp()
    remote_jar = "/tmp/bharatmc-login/build/libs/bharatmc-login-5.0.0-all.jar"
    local_jar = "build_artifacts/bharatmc-login-5.0.0.jar"
    os.makedirs("build_artifacts", exist_ok=True)
    try:
        sftp.stat(remote_jar)
        sftp.get(remote_jar, local_jar)
        print(f"DOWNLOADED TO: {local_jar}")
    except Exception as e:
        files = sftp.listdir("/tmp/bharatmc-login/build/libs")
        print("Files in build/libs:", files)
        for f in files:
            if f.endswith(".jar") and not f.endswith("-sources.jar"):
                sftp.get(f"/tmp/bharatmc-login/build/libs/{f}", local_jar)
                print(f"DOWNLOADED {f} TO: {local_jar}")
                break
    sftp.close()

ssh.close()
if os.path.exists(tar_path):
    os.remove(tar_path)
print("COMPLETED!")
