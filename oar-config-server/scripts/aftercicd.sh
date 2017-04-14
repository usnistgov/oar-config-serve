#!/bin/bash
cd /home/ubuntu/oar-docker/configs/config-server
if [[ $(sudo docker ps -a | grep "config-server") ]]; then
    sudo docker rm -f $(sudo docker ps -a | grep "config-server")
fi
if [[ $(sudo docker images -a | grep "config-server") ]]; then
   sudo docker rmi -f $(sudo docker images -a | grep "config-server")
fi

sudo docker-compose up -d --build
