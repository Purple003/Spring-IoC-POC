package com.example.ioc_poc.presentation;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration
@ComponentScan(basePackages = "com.example.ioc_poc")
@PropertySource("classpath:application.properties")
public class Presentation2 {
}