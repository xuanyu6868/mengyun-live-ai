@echo off
chcp 936 >nul
setlocal
cd /d "%~dp0"
set "SERVER=http://192.168.1.49:8766"
if not "%~1"=="" set "SERVER=%~1"
echo 正在把 APK 服务器设置为 %SERVER%
python "%~dp0build_local_client.py" --server "%SERVER%"
if errorlevel 1 goto failed
echo.
echo 打包完成。若修改了 IP，请同步修改 D:\mengyun-live-ai\dianlan_config.json 的 public_base_url。
pause
exit /b 0
:failed
echo 打包失败，请检查上方错误。
pause
exit /b 1
