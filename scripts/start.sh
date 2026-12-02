#!/bin/sh
set -eu
if [ -z "${JWT_SECRET:-}" ]; then
    JWT_SECRET=$(head -c 32 /dev/urandom | base64)
    export JWT_SECRET
fi
exec java -jar /app/app.jar
