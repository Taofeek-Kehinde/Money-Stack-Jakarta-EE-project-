@echo off
echo Fixing GlassFish path from C:\glassfish7 to C:\glashfish\glassfish7

REM Update environment variable
setx GLASSFISH_HOME "C:\glashfish\glassfish7"
echo GLASSFISH_HOME set to: C:\glashfish\glassfish7

REM Update build.xml files
echo Updating build.xml files...

REM Update EJB build.xml
powershell -Command "(Get-Content 'MoneySack-ejb\build.xml') -replace 'C:/glassfish7', 'C:/glashfish/glassfish7' | Set-Content 'MoneySack-ejb\build.xml'"

REM Update WAR build.xml  
powershell -Command "(Get-Content 'MoneySack-war\build.xml') -replace 'C:/glassfish7', 'C:/glashfish/glassfish7' | Set-Content 'MoneySack-war\build.xml'"

REM Update root build.xml
powershell -Command "(Get-Content 'build.xml') -replace 'C:/glassfish7', 'C:/glashfish/glassfish7' | Set-Content 'build.xml'"

echo.
echo Files updated!
echo Now try: ant clean dist
pause