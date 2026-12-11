#!/usr/bin/env bash
set -e
rm -rf out
mkdir -p out
find src -name '*.java' > sources.txt
javac --release 17 -encoding UTF-8 -d out @sources.txt
java -cp out com.ridehailing.app.ChennaiRideApp | tee output.txt
rm -f sources.txt
