package com.scotiabank.pet_service.infrastructure.petstore;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.client.JdkClientHttpRequestFactory;
import org.springframework.web.client.RestClient;

import java.net.http.HttpClient;
import java.time.Clock;

@Configuration(proxyBeanMethods = false)
public class PetStoreClientConfig {

    @Bean
    @Qualifier("petStoreRestClient")
    RestClient petStoreRestClient(RestClient.Builder builder, PetStorePropierties propierties){

        var httpClient = HttpClient.newBuilder()
                .connectTimeout(propierties.connectionTimeout())
                .build();

        var requestFactory = new JdkClientHttpRequestFactory(httpClient);
        requestFactory.setReadTimeout(propierties.readTimeout());

        return builder
                .baseUrl(propierties.baseUrl().toString())
                .requestFactory(requestFactory)
                .defaultHeader(
                        HttpHeaders.ACCEPT,
                        MediaType.APPLICATION_JSON_VALUE
                )
                .build();
    }

    @Bean
    Clock systemClock(){
        return Clock.systemUTC();
    }
}
