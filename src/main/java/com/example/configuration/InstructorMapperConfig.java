package com.example.configuration;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class InstructorMapperConfig {

    public ModelMapper modelMapper;

    @Bean(name = "instructorMapper")
    public ModelMapper getAll(){
        return new ModelMapper();
    }
}
