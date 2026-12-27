#!/bin/bash
if [ -f /home/ubuntu/oar-docker/configs/config-server/oar-config-server.jar ];
then
  #remove previous build
  sudo rm -r /home/ubuntu/oar-docker/configs/config-server/oar-config-server.jar
fi
