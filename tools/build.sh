#!/bin/bash
# Usage: tools/build.sh <mc-version>...   Builds each version (compile + jar) and logs to build-logs/<mc>.log. Needs JDK 25 to run Gradle.
cd "$(dirname "$0")/.."
export JAVA_HOME=${JAVA_HOME:-/Library/Java/JavaVirtualMachines/temurin-25.jdk/Contents/Home}
mkdir -p build-logs
for v in "$@"; do
  if ./gradlew build -Pmc="$v" --console=plain > "build-logs/$v.log" 2>&1; then echo "OK   $v"; else echo "FAIL $v"; fi
done
