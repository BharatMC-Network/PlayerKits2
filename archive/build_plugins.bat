@echo off
echo Building BharatHub...
cd /d "d:\BharatMC\BharatMC V5.0\Plugins\BharatHub"
call .\gradlew.bat build

echo.
echo Building BharatSync...
cd /d "d:\BharatMC\BharatMC V5.0\Plugins\BharatSync"
call mvn clean package

echo.
echo Copying built jars to the Plugins folder...
copy /Y "d:\BharatMC\BharatMC V5.0\Plugins\BharatHub\build\libs\BharatHub-3.7.2.jar" "d:\BharatMC\BharatMC V5.0\Plugins\"
copy /Y "d:\BharatMC\BharatMC V5.0\Plugins\BharatSync\target\bharatsync-1.0.1-shaded.jar" "d:\BharatMC\BharatMC V5.0\Plugins\BharatSync.jar"

echo.
echo Done! You can now start your server.
pause
