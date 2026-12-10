#!/bin/bash
mvn clean package
war_file="/home/rachid-aarag/Downloads/tp4-jdbc/target/boutique.war"
tomcat_webapps="/opt/tomcat/webapps/"
sudo rm -rf "$tomcat_webapps/boutique"
sudo cp "$war_file" "$tomcat_webapps"
echo "deployeed  sucess"
