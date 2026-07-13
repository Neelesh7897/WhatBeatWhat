package com.nilesh.whatbeatwhat.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class RestClientConfig {

    @Bean   //------>SB Khud Object Banayega jaha bhi hame restclint chahiye hoga
    public RestClient restClient() {
        return RestClient.create();
    }

}
