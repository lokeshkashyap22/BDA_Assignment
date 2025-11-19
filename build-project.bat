@echo off
echo Clearing Maven local repository cache for Spring Boot dependencies...
rmdir /s /q "%USERPROFILE%\.m2\repository\org\springframework\boot" 2>nul
echo.
echo Running Maven clean package...
mvn clean package -U
echo.
echo Build completed!
pause

