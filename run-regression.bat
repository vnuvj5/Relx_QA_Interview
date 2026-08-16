@echo off
setlocal
call mvn clean test -Dcucumber.filter.tags="@regression or @smoke" -Dbrowser=chrome -Dheadless=true
if errorlevel 1 exit /b %errorlevel%
echo Report: target\cucumber-reports\cucumber.html
endlocal

