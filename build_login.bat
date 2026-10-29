@echo off
set JAVA_HOME=D:\Downloads\openjdk-25+36_windows-x64_bin\jdk-25
set PATH=%JAVA_HOME%\bin;%PATH%
cd /d "d:\BharatMC\BharatMC V5.0\Plugins\bharatmc-login"
call gradlew.bat shadowJar --no-daemon
if %ERRORLEVEL% EQU 0 (
    echo BUILD SUCCESS!
    copy /Y "build\libs\bharatmc-login-5.0.0-all.jar" "d:\BharatMC\BharatMC V5.0\Plugins\bharatmc-login-5.0.0-all.jar"
    copy /Y "build\libs\bharatmc-login-5.0.0-all.jar" "d:\BharatMC\BharatMC V5.0\Plugins\bharatmc-login-5.0.0.jar"
    copy /Y "build\libs\bharatmc-login-5.0.0-all.jar" "d:\BharatMC\BharatMC V5.0\Plugins\bharatmc-login-5.0.jar"
) else (
    echo BUILD FAILED!
)
