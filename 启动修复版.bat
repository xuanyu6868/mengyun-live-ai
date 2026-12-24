@echo off
chcp 65001 >nul
setlocal
cd /d "%~dp0"
title 梦云 AI 直播工作台
set "PYTHON=python"
if exist ".venv\Scripts\python.exe" set "PYTHON=.venv\Scripts\python.exe"
"%PYTHON%" -c "import sys;sys.exit(sys.version_info < (3,10))" >nul 2>&1
if errorlevel 1 (
    echo 请先安装 64 位 Python 3.10 至 3.13，并勾选 Add Python to PATH。
    pause
    exit /b 1
)
"%PYTHON%" -c "import PySide6.QtMultimedia,PySide6.QtSvg,edge_tts,playwright,imageio_ffmpeg" >nul 2>&1
if errorlevel 1 (
    echo 首次运行将创建项目虚拟环境并安装所需组件，请保持网络连接。
    if not exist ".venv\Scripts\python.exe" (
        python -m venv .venv
        if errorlevel 1 goto failed
    )
    ".venv\Scripts\python.exe" -m pip install -r requirements.txt
    if errorlevel 1 goto failed
    set "PYTHON=.venv\Scripts\python.exe"
)
"%PYTHON%" mengyun_rebuild.py
if errorlevel 1 goto failed
exit /b 0
:failed
echo 启动失败，请检查上面的错误信息。
pause
exit /b 1
