package de.jbernhardt.omnilog.hub;

import javax.sql.DataSource;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import liquibase.integration.spring.SpringLiquibase;

@Configuration
public class AppConfig {

  //Write own Configurationfile for Contexts etc.
  @Bean
  public SpringLiquibase liquibase(DataSource dataSource) {
    SpringLiquibase lb = new SpringLiquibase();
    lb.setDataSource(dataSource);
    lb.setChangeLog("classpath:db/changelog/db.changelog-master.yaml");
    lb.setDefaultSchema("OMNILOG_SERVICE");
    return lb;
  }
    
}
