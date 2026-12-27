#!/usr/bin/env bash
set -euo pipefail
[ $# -eq 2 ] || { echo 'Usage: ./add.sh FileName "approach"'; exit 1; }
f="java/$1.java"
[ -s "$f" ] || { echo "$f is missing or empty"; exit 1; }
git add "$f"
git commit -m "Add $1: $2"
git push
