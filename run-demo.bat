@echo off
setlocal
where java >nul 2>&1 || (echo Java 17 is required. Install it and add it to PATH. & exit /b 1)
where mvn >nul 2>&1 || (echo Maven 3.9+ is required. Install it and add it to PATH. & exit /b 1)
echo Running the visible Chrome interview demonstration...
call mvn clean test -Dcucumber.filter.tags="@demo" -Dbrowser=chrome -Dheadless=false
if errorlevel 1 exit /b %errorlevel%
echo Report: target\cucumber-reports\cucumber.html
endlocal

