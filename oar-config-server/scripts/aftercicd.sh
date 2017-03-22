#!/bin/bash
cd /home/ubuntu/oar-docker/config-server
sudo docker rm -f $(sudo docker ps -a | grep "configserver")
sudo docker rmi -f $(sudo docker images -a | grep "configserver")
sudo docker-compose up -d --build
