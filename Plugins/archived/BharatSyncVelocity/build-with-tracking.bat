@echo off
REM Build script for BharatMC Store Velocity Plugin with Player Tracking

echo ========================================
echo    BharatMC Store Velocity Plugin
echo    Building with Player Tracking
echo ========================================
echo.

REM Check if Java is available
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo ERROR: Java is not installed!
    echo Please install Java 11 or higher from https://adoptium.net/
    pause
    exit /b 1
)

echo Java version:
java -version
echo.

REM Check if Maven is available
mvn --version >nul 2>&1
if %errorlevel% neq 0 (
    echo ERROR: Maven is not installed!
    echo Please install Maven from https://maven.apache.org/
    pause
    exit /b 1
)

echo Maven version:
mvn --version
echo.

REM Clean previous builds
echo Cleaning previous builds...
mvn clean
if %errorlevel% neq 0 (
    echo ERROR: Maven clean failed!
    pause
    exit /b 1
)

REM Build the plugin
echo Building plugin with player tracking...
mvn package
if %errorlevel% neq 0 (
    echo ERROR: Maven build failed!
    pause
    exit /b 1
)

REM Check if build was successful
if exist "target\BharatSyncVelocity-1.0.0.jar" (
    echo.
    echo ========================================
    echo    BUILD SUCCESSFUL!
    echo ========================================
    echo.
    echo JAR file location: target\BharatSyncVelocity-1.0.0.jar
    
    REM Show file size
    for %%A in ("target\BharatSyncVelocity-1.0.0.jar") do echo JAR file size: %%~zA bytes
    
    echo.
    echo ========================================
    echo    INSTALLATION INSTRUCTIONS
    echo ========================================
    echo.
    echo 1. Copy BharatSyncVelocity-1.0.0.jar to your Velocity server's plugins/ folder
    echo 2. Configure the plugin in velocity.toml
    echo 3. Set system properties for player tracking:
    echo    -Dbharatmc.webstore.url=https://yourdomain.com
    echo    -Dbharatmc.api.key=your_secure_api_key
    echo    -Dbharatmc.tracking.interval=60
    echo 4. Restart your Velocity server
    echo 5. Check the logs for successful initialization
    echo.
    echo ========================================
    echo    NEW FEATURES ADDED
    echo ========================================
    echo.
    echo ✅ Player Tracking Service
    echo ✅ Real-time player count monitoring
    echo ✅ Server-specific player data
    echo ✅ Automatic data sending to webstore backend
    echo ✅ Configurable tracking intervals
    echo ✅ Performance optimized
    echo.
    
) else (
    echo.
    echo ========================================
    echo    BUILD FAILED!
    echo ========================================
    echo.
    echo The JAR file was not created. Check the error messages above.
)

echo.
pause
