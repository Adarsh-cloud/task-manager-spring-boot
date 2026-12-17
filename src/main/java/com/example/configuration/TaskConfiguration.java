package com.example.configuration;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class TaskConfiguration {

    @Bean(name = "modelMapper")
    public ModelMapper getModelMapper(){
        return new ModelMapper();
    }
}
