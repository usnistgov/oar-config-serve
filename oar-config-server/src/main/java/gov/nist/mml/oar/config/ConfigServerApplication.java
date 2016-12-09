package gov.nist.mml.oar.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.cloud.config.server.EnableConfigServer;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.cloud.netflix.eureka.EnableEurekaClient;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;


@EnableAutoConfiguration
@EnableConfigServer
@RefreshScope
@EnableEurekaClient
public class ConfigServerApplication {

  private static Logger log = LoggerFactory.getLogger(ConfigServerApplication.class);

  public static void main(String[] args) {
    log.info("########## Starting config server ########");
    SpringApplication.run(ConfigServerApplication.class, args);
  }

}
