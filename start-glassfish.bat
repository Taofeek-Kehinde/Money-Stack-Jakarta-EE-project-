@echo off
echo ========================================
echo STARTING GLASSFISH SERVER
echo ========================================
echo.

echo 1. Setting Java path...
REM Try to find Java
where java > java.txt 2>nul
set /p JAVAPATH=<java.txt
del java.txt

if "%JAVAPATH%"=="C:\Program Files\Common Files\Oracle\Java\javapath\java.exe" (
    echo Found Oracle javapath
    REM Look for actual JDK
    if exist "C:\Program Files\Java\jdk-17" (
        set JAVA_HOME=C:\Program Files\Java\jdk-17
    ) else (
        echo Please install JDK 17 from: https://www.oracle.com/java/technologies/downloads/
        pause
        exit /b 1
    )
) else (
    set JAVA_HOME=%JAVAPATH:\bin\java.exe=%
)

echo Using Java: %JAVA_HOME%
set PATH=%JAVA_HOME%\bin;%PATH%

echo 2. Fixing GlassFish configuration...
echo AS_JAVA="%JAVA_HOME:\=\\%" > "C:\glashfish\glassfish7\config\asenv.conf"

echo 3. Starting GlassFish...
cd /d "C:\glashfish\glassfish7\bin"
echo Starting domain... Please wait.
asadmin start-domain

echo 4. Testing...
timeout /t 5 >nul
echo Opening browser to test...
start http://localhost:8080/

echo.
echo ========================================
echo If you see GlassFish welcome page, it's working!
echo Then deploy your MoneySack application.
echo ========================================
echo.
pause