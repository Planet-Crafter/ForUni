@echo off
echo Starte GhostNet-App...

REM Öffne Frontend im Browser
start http://localhost:3000

REM Starte Docker-Container
docker-compose up --build

pause
