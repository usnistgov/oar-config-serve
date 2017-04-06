#!/bin/bash
cd /home/ubuntu/oar-docker/config-server
if [[ $(sudo docker ps -a | grep "configserver") ]]; then
    sudo docker rm -f $(sudo docker ps -a | grep "configserver")
fi
if [[ $(sudo docker images -a | grep "configserver") ]]; then
   sudo docker rmi -f $(sudo docker images -a | grep "configserver")
fi

sudo docker-compose up -d --build
