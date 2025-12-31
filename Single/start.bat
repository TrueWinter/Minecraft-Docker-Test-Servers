@echo off
SetLocal EnableDelayedExpansion
set DirName=%cd%

:: Remove some special characters that cause issues with the script
set RemoveChars=( )
for %%I in (!RemoveChars!) do (
	set DirName=!DirName:%%I=!
)

:: The loop splits by space, so replace that with something else
set DirParts=%DirName: =_%
set DirParts=%DirParts:\= %
for %%D in (%DirParts%) do (
	if "%%D" == "__template" (
		echo Refusing to start in template directory
		pause
		exit /B 0
	)
)

docker compose up -d
docker compose attach --detach-keys="ctrl-c" mc
docker compose down

pause