@echo off
chcp 65001 >nul
title ??????
powershell -NoProfile -Command "Import-Module 'C:\Users\Administrator\Documents\PowerShell\Modules\AudioDeviceCmdlets'; Set-AudioDevice -ID '{0.0.0.00000000}.{5b4dcc86-e739-4f4a-bacc-537f2d4b2200}' -DefaultOnly | Out-Null; Write-Host 'OK: ??????? Realtek ???' -ForegroundColor Green"
pause
