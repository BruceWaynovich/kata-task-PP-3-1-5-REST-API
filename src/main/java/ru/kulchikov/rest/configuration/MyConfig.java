package ru.kulchikov.rest.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
@ComponentScan("ru.kulchikov.rest")
public class MyConfig {

    @Bean
    public RestTemplate restTemplate() {
        // данный бин используется, для осуществления http request
        return new RestTemplate();
    }
}
