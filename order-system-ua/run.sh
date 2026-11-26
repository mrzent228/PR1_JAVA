#!/bin/sh
mvn -q clean package -DskipTests && java -Dstdout.encoding=UTF-8 -p order-app/target/mods -m order.app/com.example.order.app.Main
