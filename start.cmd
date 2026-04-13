@echo off
REM Start database and run application on Windows

setlocal enabledelayedexpansion
echo.
echo ==========================================
echo Register Application - Start Script
echo ==========================================
echo.

REM Check if .env file exists
if not exist .env (
    echo Creating .env file from .env.example...
    copy .env.example .env
    echo Please review and update .env if needed.
)

echo.
echo Starting database...
docker-compose up -d

echo.
echo Waiting for database to be healthy...
timeout /t 5 /nobreak

echo.
echo Building and running application...
call mvnw.cmd clean javafx:run

echo.
echo ==========================================
echo Application stopped
echo ==========================================
pause
