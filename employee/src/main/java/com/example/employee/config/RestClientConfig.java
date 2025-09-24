//package com.example.employee.config;
//
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.web.client.RestClient;
//
//@Configuration
//public class RestClientConfig {
//
//    @Value("${department.service.url}")
//    private String departmentServiceUrl;
//
//    @Bean
//    public RestClient departmentRestClient() {
//        return RestClient.builder()
//                .baseUrl(departmentServiceUrl)
//                .defaultHeader("Content-Type", "application/json")  // For JSON bodies
//                .build();
//    }
//}