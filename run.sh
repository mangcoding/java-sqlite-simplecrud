#!/bin/sh
set -e
cd "$(dirname "$0")"
./compile.sh
java -cp "out:lib/sqlite-jdbc.jar" com.example.book.Main
