package com.example.ioc_poc.dao;

import org.springframework.stereotype.Component;

@Component
public class DaoImpl implements IDao {
    @Override
    public double getValue() {
        return 55;
    }
}
