@echo off
setlocal
set "JAR=%~dp0.mvn\wrapper\maven-wrapper.jar"
if not exist "%JAR%" powershell -NoProfile -Command "$ErrorActionPreference='Stop'; Invoke-WebRequest -UseBasicParsing 'https://repo.maven.apache.org/maven2/org/apache/maven/wrapper/maven-wrapper/3.3.2/maven-wrapper-3.3.2.jar' -OutFile ($env:JAR+'.tmp'); Move-Item ($env:JAR+'.tmp') $env:JAR -Force"
if errorlevel 1 exit /b 1
java "-Dmaven.multiModuleProjectDirectory=%~dp0." -classpath "%JAR%" org.apache.maven.wrapper.MavenWrapperMain %*
