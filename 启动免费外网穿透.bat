@echo off
chcp 936 >nul
cd /d "%~dp0"
title MengYun Free External Tunnel Guardian
set "PYTHON=python"
if exist ".venv\Scripts\python.exe" set "PYTHON=.venv\Scripts\python.exe"
"%PYTHON%" "tools\free_tunnel\pinggy_supervisor.py"
pause