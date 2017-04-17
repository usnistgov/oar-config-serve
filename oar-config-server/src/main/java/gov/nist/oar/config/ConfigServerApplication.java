/**
 * This software was developed at the National Institute of Standards and Technology by employees of
 * the Federal Government in the course of their official duties. Pursuant to title 17 Section 105
 * of the United States Code this software is not subject to copyright protection and is in the
 * public domain. This is an experimental system. NIST assumes no responsibility whatsoever for its
 * use by other parties, and makes no guarantees, expressed or implied, about its quality,
 * reliability, or any other characteristic. We would appreciate acknowledgement if the software is
 * used. This software can be redistributed and/or modified freely provided that any derivative
 * works bear some notice that they are derived from it, and any modified versions bear some notice
 * that they have been modified.
 * 
 * @author:Harold Affo (Prometheus Computing, LLC)
 */
package gov.nist.oar.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.cloud.config.server.EnableConfigServer;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.cloud.netflix.eureka.EnableEurekaClient;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


/**
 * This is the Application Config class responsible of starting the spring-boot application
 *
 */
@Configuration
@EnableAutoConfiguration
@EnableConfigServer
@RefreshScope
@EnableEurekaClient
@RestController
public class ConfigServerApplication {

  private static Logger log = LoggerFactory.getLogger(ConfigServerApplication.class);

  public static final String CONTENT = "Welcome to the OAR config server";

  /**
   * Main runner of the spring-boot class 
   * @param args
   */
  @SuppressWarnings("squid:S2095")
  public static void main(String[] args) {
    log.info("########## Starting config server ########");
    SpringApplication.run(ConfigServerApplication.class, args);
  }
  

  @RequestMapping("/")
  public ResponseEntity<String> index() {
    log.info("Loading index page");
    return new ResponseEntity<>(CONTENT, HttpStatus.OK);
  }
  

}
