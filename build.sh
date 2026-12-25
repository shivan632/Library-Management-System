#!/usr/bin/env bash
set -euo pipefail

mkdir -p out
javac -d out -sourcepath src src/Main.java
echo "Compilation successful. Run with: java -cp out Main"
