@echo off
chcp 65001 >nul
cd /d %~dp0
title ??AI ?????
python mengyun_rebuild.py
pause
