#!/bin/sh
set -eu
root=$(CDPATH='' cd -- "$(dirname -- "$0")" && pwd)
jar="$root/.mvn/wrapper/maven-wrapper.jar"
if [ ! -s "$jar" ]; then
  tmp=$(mktemp "$jar.XXXXXX")
  trap 'rm -f "$tmp"' EXIT
  curl -fsSL https://repo.maven.apache.org/maven2/org/apache/maven/wrapper/maven-wrapper/3.3.2/maven-wrapper-3.3.2.jar -o "$tmp"
  mv "$tmp" "$jar"
fi
exec java "-Dmaven.multiModuleProjectDirectory=$root" -classpath "$jar" org.apache.maven.wrapper.MavenWrapperMain "$@"
