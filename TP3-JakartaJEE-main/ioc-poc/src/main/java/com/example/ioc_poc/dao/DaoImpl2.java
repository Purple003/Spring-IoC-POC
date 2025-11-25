package com.example.ioc_poc.dao;

import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Primary
public class DaoImpl2 implements IDao {
    @Override
    public double getValue() {
        return 150.0;
    }
}