# OAR-CONFIG

This is the configuration project for the different modules of the oar project. Here we store the configuration information necessary to start the different applications of the oar project.

## Modules
The repository is composed of two modules: 
```
- oar-config-server 
- oar-discovery-server
```

Currently, the discovery service is not being used by the OAR system.  

## Installation
Each of the module is a maven based java project. To build 
`mvn clean install`

## Layout
```
oar-config/                 --> main folder
  README.md                 --> this file
  oar-config-server/        --> folder of the configuration server module
    README.md               --> Info on using the configuration service
    src/                    --> application sources folder
      main/java/            --> java classes 
      main/resources/       --> resources folder
        config              --> configuration files folder
          oar-dist-service  --> configuration files for the distribution service
          oar-rmm           --> configuration files for the RMM service
	  oar-uri           --> configuration files for sdp/pdr or any other applications 
      test/java/            --> unit and integration test classes 
      test/resources/       --> unit and integration test resources
    scripts                 --> deployment scripts 
    pom.xml                 --> maven pom file
  oar-discovery-server/       --> folder of the discovery server module
    src/                    --> application sources folder
      main/java/            --> java classes 
      main/resources/       --> resources folder
      test/java/            --> unit and integration test classes 
      test/resources/       --> unit and integration test resources 
    pom.xml                 --> maven pom file
			
```

## About the Services

### The Configuration Service (oar-config-server)

This application is a trivial implementation of the Java Spring
Configuration Web Service.  Its purpose is to deliver configuration data
to a variety of applications:  an application upon start up can
contact the service, providing its name and the desired
version/profile of the configuration data, and the service will return
the corresponding name-value configuration data.  The named profiles
supported for each application include:

* **prod** -- intended for the _production_ platform
* **test** -- intended for the _test_ version of the service
* **dev**  -- intended for the _development_ platform

See [oar-config-server/README.md](oar-config-server/README.md) for a 
description of the service API and how to load additional configuration data.
The currently available configuration data is found under
[oar-config-server/src/main/resources/config](oar-config-server/src/main/resources/config).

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

