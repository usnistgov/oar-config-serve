# OAR-CONFIG

This is the configuration project for the different modules of the oar project. Here we store the configuration information necessary to start the different applications of the oar project.

## Modules
The repository is composed of two modules: 
```
- oar-config-server 
- oar-discovery-server
```

## Installation
Each of the module is a maven based java project. To build 
`mvn clean install`

## Layout
```
oar-config/                    							--> main folder
	oar-config-server/		   							--> folder of the configuration server module
  		src/											--> application sources folder
  			/main/java/             			    	--> java classes 
    		/main/resources/							--> resources folder
    			config  								--> configuration files folder
    				oar-dist-service 					--> configuration files folder of the distribution service 
  						oar-dist-service-dev.yml		--> distribution service development environment configuration file
  						oar-dist-service-prod.yml		--> distribution service production environment configuration file
    					oar-dist-service.yml			--> distribution service default environment configuration file
      			application.yml							--> configuration file of the oar-config-server module
  			/test/java/             			    	--> unit and integration test classes 
   			/test/resources/							--> unit and integration test resources 
    	pom.xml 										--> maven pom file
	oar-discovery-server/		   						--> folder of the discovery server module
  		src/											--> application sources folder
  			/main/java/             			    	--> java classes 
    		/main/resources/							--> resources folder
      			application.yml							--> configuration file of the oar-discovery-server module
  			/test/java/             			    	--> unit and integration test classes 
   			/test/resources/							--> unit and integration test resources 
   		pom.xml 										--> maven pom file
			
```
## Contributing

1. Fork it!
2. Create your feature branch: `git checkout -b my-new-feature`
3. Commit your changes: `git commit -am 'Add some feature'`
4. Push to the branch: `git push origin my-new-feature`
5. Submit a pull request :D

## History

TODO: Write history

## Credits

TODO: Write credits

## License

TODO: Write license

## Disclaimer
```
NIST-developed software is provided by NIST as a public service. You may use, copy and distribute copies of the software in any medium, provided that you keep intact this entire notice. You may improve, modify and create derivative works of the software or any portion of the software, and you may copy and distribute such modifications or works. Modified works should carry a notice stating that you changed the software and should note the date and nature of any such change. Please explicitly acknowledge the National Institute of Standards and Technology as the source of the software.
NIST-developed software is expressly provided "AS IS." NIST MAKES NO WARRANTY OF ANY KIND, EXPRESS, IMPLIED, IN FACT OR ARISING BY OPERATION OF LAW, INCLUDING, WITHOUT LIMITATION, THE IMPLIED WARRANTY OF MERCHANTABILITY, FITNESS FOR A PARTICULAR PURPOSE, NON-INFRINGEMENT AND DATA ACCURACY. NIST NEITHER REPRESENTS NOR WARRANTS THAT THE OPERATION OF THE SOFTWARE WILL BE UNINTERRUPTED OR ERROR-FREE, OR THAT ANY DEFECTS WILL BE CORRECTED. NIST DOES NOT WARRANT OR MAKE ANY REPRESENTATIONS REGARDING THE USE OF THE SOFTWARE OR THE RESULTS THEREOF, INCLUDING BUT NOT LIMITED TO THE CORRECTNESS, ACCURACY, RELIABILITY, OR USEFULNESS OF THE SOFTWARE.
You are solely responsible for determining the appropriateness of using and distributing the software and you assume all risks associated with its use, including but not limited to the risks and costs of program errors, compliance with applicable laws, damage to or loss of data, programs or equipment, and the unavailability or interruption of operation. This software is not intended to be used in any situation where a failure could cause risk of injury or damage to property. The software developed by NIST employees is not subject to copyright protection within the United States.
```

