@echo off
echo Checking Git status...
git status

echo.
echo Adding all files to Git...
git add .

echo.
echo Committing changes...
git commit -m "Initial commit: Student Course Management System - BDA Assignment

Features:
- Complete Spring Boot 3.2.0 application
- Student and Course CRUD operations
- Many-to-many relationship implementation
- JSP-based web interface with responsive design
- H2 database integration
- Professional documentation and README
- Unit tests included
- Auto-populated sample data"

echo.
echo Creating main branch...
git branch -M main

echo.
echo Pushing to GitHub...
git push -u origin main

echo.
echo Upload completed! Check your repository at:
echo https://github.com/lokeshkashyap22/BDA_Assignment.git
pause
