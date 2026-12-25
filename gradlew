#!/bin/bash
# Gradle wrapper script for Windows/Unix
DIR="$( cd "$( dirname "${BASH_SOURCE[0]}" )" && pwd )"
GRADLE_VERSION=8.2

# Download gradle if not present
GRADLE_HOME="$HOME/.gradle/wrapper/dists/gradle-$GRADLE_VERSION-bin"
if [ ! -d "$GRADLE_HOME" ]; then
    echo "Downloading Gradle $GRADLE_VERSION..."
    mkdir -p "$HOME/.gradle/wrapper/dists"
    cd "$HOME/.gradle/wrapper/dists"
    curl -L -o gradle-$GRADLE_VERSION-bin.zip https://services.gradle.org/distributions/gradle-$GRADLE_VERSION-bin.zip 2>/dev/null || wget -q https://services.gradle.org/distributions/gradle-$GRADLE_VERSION-bin.zip
    unzip -q gradle-$GRADLE_VERSION-bin.zip
fi

# Execute gradle
"$GRADLE_HOME/gradle-$GRADLE_VERSION/bin/gradle" "$@"
