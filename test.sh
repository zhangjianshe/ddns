#!/bin/bash
mvn clean compile package && java -jar ./target/ddns.jar  $@