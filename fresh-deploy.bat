@echo off
echo ========================================
echo FRESH DEPLOYMENT OF MONEYSACK
echo ========================================
echo.

echo 1. Stopping everything...
taskkill /F /IM java.exe 2>nul >nul
timeout /t 3 >nul

echo 2. Cleaning deployment directory...
del "C:\glashfish\glassfish7\domains\domain1\autodeploy\MoneySack*" 2>nul
del "C:\glashfish\glassfish7\domains\domain1\autodeploy\*.war" 2>nul

echo 3. Creating SIMPLE test application...
cd /d "C:\Users\Kehinde\Documents\NetBeansProjects\MoneySack"

REM Create minimal web app
mkdir MoneySack-simple 2>nul
cd MoneySack-simple

echo Creating index.html...
echo ^<!DOCTYPE html^> > index.html
echo ^<html^> >> index.html
echo ^<head^> >> index.html
echo     ^<title^>MoneySack - Working!^</title^> >> index.html
echo     ^<style^> >> index.html
echo         body { font-family: Arial; padding: 40px; background: #f0f0f0; } >> index.html
echo         .container { background: white; padding: 30px; border-radius: 10px; } >> index.html
echo         h1 { color: green; } >> index.html
echo     ^</style^> >> index.html
echo ^</head^> >> index.html
echo ^<body^> >> index.html
echo     ^<div class="container"^> >> index.html
echo         ^<h1^>✅ MoneySack is WORKING!^</h1^> >> index.html
echo         ^<p^>If you see this, your deployment is successful.^</p^> >> index.html
echo         ^<p^>The application is running on GlassFish.^</p^> >> index.html
echo         ^<p^>Time: %date% %time%^</p^> >> index.html
echo     ^</div^> >> index.html
echo ^</body^> >> index.html
echo ^</html^> >> index.html

echo Creating WEB-INF/web.xml...
mkdir WEB-INF 2>nul
echo ^<?xml version="1.0" encoding="UTF-8"?^> > WEB-INF\web.xml
echo ^<web-app version="6.0" xmlns="https://jakarta.ee/xml/ns/jakartaee"^> >> WEB-INF\web.xml
echo     ^<display-name^>MoneySack^</display-name^> >> WEB-INF\web.xml
echo     ^<welcome-file-list^> >> WEB-INF\web.xml
echo         ^<welcome-file^>index.html^</welcome-file^> >> WEB-INF\web.xml
echo     ^</welcome-file-list^> >> WEB-INF\web.xml
echo ^</web-app^> >> WEB-INF\web.xml

echo Creating WAR file...
jar cf MoneySack.war *

echo 4. Starting GlassFish...
cd /d "C:\glashfish\glassfish7\bin"
start /B cmd /c "asadmin start-domain"
timeout /t 10 >nul

echo 5. Deploying application...
copy "C:\Users\Kehinde\Documents\NetBeansProjects\MoneySack\MoneySack-simple\MoneySack.war" "C:\glashfish\glassfish7\domains\domain1\autodeploy\" >nul

echo 6. Waiting for deployment (15 seconds)...
echo Please wait while GlassFish deploys the application...
timeout /t 15 >nul

echo 7. Testing...
echo Opening browser to: http://localhost:8080/MoneySack/
start http://localhost:8080/MoneySack/

echo.
echo ========================================
echo DEPLOYMENT COMPLETE!
echo.
echo If you still see 404:
echo 1. Check if GlassFish is running: http://localhost:8080/
echo 2. Look for errors in: C:\glashfish\glassfish7\domains\domain1\logs\server.log
echo ========================================
echo.
pause