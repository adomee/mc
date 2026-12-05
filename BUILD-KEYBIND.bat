@echo off
setlocal
title Building DurabilityInfo (keybind edition)

where java >nul 2>nul
if errorlevel 1 (
  echo.
  echo Java was not found. Install Java 25 first:
  echo   https://adoptium.net/temurin/releases/?version=25
  echo Then run this file again.
  echo.
  pause
  exit /b 1
)

cd /d "%~dp0neoforge\26.2"
echo Building... the first run downloads Minecraft and NeoForge, so it can take 5-10 minutes.
echo.
call gradlew.bat build --no-daemon
if errorlevel 1 (
  echo.
  echo The build FAILED. Copy the red error text above and send it to Claude.
  echo.
  pause
  exit /b 1
)

copy /y "build\libs\durabilityinfo-2.0.0-keybind-neoforge-26.2.jar" "%~dp0" >nul
echo.
echo Done! Your mod is here:
echo   %~dp0durabilityinfo-2.0.0-keybind-neoforge-26.2.jar
echo.
echo Delete the old DurabilityInfo jar from your mods folder and put this one in.
echo.
pause
