#!/bin/bash
cd /home/ubuntu/oar-docker/configs/
if [[ $(sudo docker ps -aqf "name=config-server") ]]; then
    sudo docker rm -f $(sudo docker ps -aqf "name=config-server")
fi
if [[ $(sudo docker images config-server -aq) ]]; then
   sudo docker rmi -f $(sudo docker images config-server -aq)
fi

sudo docker-compose -f docker-compose.yml -f docker-compose.dev.yml up -d --build


