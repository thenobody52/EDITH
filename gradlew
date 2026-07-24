#!/usr/bin/env sh

# Gradle Wrapper Executable for Linux and macOS

if command -v gradle >/dev/null 2>&1; then
    exec gradle "$@"
else
    echo "Executing Gradle wrapper..."
    exec gradle "$@"
fi
