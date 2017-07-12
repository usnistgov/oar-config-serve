# Configuration Service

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

## Service API

The web server accepts simple GET URLs that identify the configuration
that is desired.  In particular, the application submits a URL with
the following pattern:

```
   http://{server}/{application}/{profile}
```

where _{server}_ is host where the service is running, _{application}_
is the name of the application, and _{profile}_ is the specific
profile or version desired (e.g. one of `prod`, `test`, of `dev`).
For example, the URL,

```
   http://configserver/oar-rmm/dev
```

will return the configuration data for the **oar-rmm** application
running on the development server.

The response is returned in JSON format, and looks like this:
```
{
    "name": "oar-rmm",
    "profiles": [
        "dev"
    ],
    "label": null,
    "version": null,
    "propertySources": [
        {
            "name": "classpath:config/oar-rmm/oar-rmm-dev.yml",
            "source": {
                "oar.mongodb.port": "2345",
            }
        },
        {
            "name": "classpath:config/oar-rmm/oar-rmm.yml",
            "source": {
                "oar.mongodb.read.user": "ro",
                "oar.mongodb.readwrite.user": "rw",
                "oar.mongodb.port": "4568",
            }
        }
    ]
}
```

The configuration data needed by the application is contained in the
`propertySources` property, which is an array with one or two
configuration objects.  The first object contains the data specific to
the requested profile, and the second object (when present) represents
default values.  (Usually, when only one object is returned, it
represents the default data because no specialized values are
available for the requested profile.)

Each configuration object contains a `source` property; this contains
the actual name-value pairs that make up the configuration data.

## Adding Configuration Data

Configuration data are loaded as resources from the application jar
file; thus, they are set at build time and stored under the
[src/main/resources/config](src/main/resources/config directory).  The
subdirectories under there represent the different applications for
which data is available.  Each application directory contains a files
containing (in YAML format) the configuration data for the different
profiles.  The default data is stored in a file of the form
`{app-name}.yml` (where _{app-name}_ is the name of the application).
Files containing profile-specific data have the filename form,
`{app-name}-{profile}.yml` (where _{profile}_ is the profile
name--e.g. `dev`, `test`, or `prod`).

Thus, to add configuration data for a new application called **myapp**:

1. Create a directory named after the application (`myapp`, i.e. the name
that the application will refer to itself as) under the
[src/main/resources/config directory](src/main/resources/config).
2. In that new app directory, create a default config file called
`myapp.yml`.
3. In the same directory, create profile config files called
`myapp-dev.yml`, `myapp-test.yml`, and `myapp-prod.yml`, as needed.
If the values for a particular platform are the same as the default
values, such a file is not needed.
4. Build the app to create the app jar file.




