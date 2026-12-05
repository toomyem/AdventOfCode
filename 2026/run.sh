#!/bin/bash
set -eu

javac -d out/production/aoc $(find src -name "*.java")
java -cp out/production/aoc Main

