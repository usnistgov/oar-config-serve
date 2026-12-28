# OAR Configuration Service Support (oar-config-serve)

This repo provides software services and tools that deliver configuration data
to components in an OAR (Open Access to Research) systems.  Most notably, it
includes a configuration server (`oar-config-server`) that can serve as a
centralized source of configuration data for the microservices that constitute
a distributed OAR system application.

## Contents

### Software Components and Tools

  * `oar-config-server` -- a web service for serving configuration data.  Note that
    unlike this repository's predecessor, no actual configuration data is stored
    with the software.

### Repository Organization

```
java/              --> sofware components written in Java
   config-server/  --> The oar-config-server source directory
scripts/           --> tools for building and testing software and running services
oar-build/         --> general oar build system support (do not customize)
docker/            --> Docker containers for building this package and running tests
README.md          --> this file
```

## Prerequisites and Building Overview

See the individual software component `README.md` files for details on prerequisites
and building in the respective source directories.

The java components require Java 8 and Maven 3 to build; all other dependencies are downloaded
automatically via the Maven build configuration.  Alternatively, one can build components using
docker which does not require Java and Maven to be preinstalled.  

To build all components using docker, run the `makedist.docker` script without arguments:

```bash
   scripts/makedist.docker
```

This will place all built artifacts into the `dist` directory.  You can build just the 
`oar-config-server` component (as a jar file) via:

```bash
   scripts/makedist.docker oar-config-server
```

## Responsibility and Credits 

`oar-config-serve` is developed and maintained by the OAR development team, principally:

- Gretchen Greene (gretchen.greene@nist.gov)
- Ray Plante (raymond.plante@nist.gov)
- Deoyani Nandrekar-Heinis (deoyani.nandrekarheinis@nist.gov)
- Omar Ilias El Mimouni (omarilias.elmimouni@nist.gov)

Please reach out with questions and comments.

