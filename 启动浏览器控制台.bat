@echo off
setlocal
cd /d "%~dp0"
if not exist ".venv\Scripts\python.exe" (
    python -m venv .venv
    if errorlevel 1 goto failed
)
set "PYTHON=.venv\Scripts\python.exe"
"%PYTHON%" -c "import fastapi,uvicorn,websockets,multipart,httpx,edge_tts,PIL,imageio_ffmpeg,qrcode,playwright" >nul 2>&1
if errorlevel 1 (
    "%PYTHON%" -m pip install -r requirements.txt
    if errorlevel 1 goto failed
)
"%PYTHON%" dianlan_server.py --open
if errorlevel 1 goto failed
exit /b 0
:failed
echo Startup failed. Check Python 3.10+ and network connectivity.
pause
exit /b 1
