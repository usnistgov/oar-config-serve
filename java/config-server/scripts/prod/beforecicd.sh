#!/bin/bash
sudo rm -r /opt/data/backup/oar-config-server/
if [ -f /home/ubuntu/oar-docker/configs/config-server/oar-config-server.jar ];
then
  #backup previous build
  sudo cp -r /home/ubuntu/oar-docker/configs/config-server/oar-config-server.jar /opt/data/backup/oar-config-server/
  #remove previous build
  sudo rm -r /home/ubuntu/oar-docker/configs/config-server/oar-config-server.jar
fi
