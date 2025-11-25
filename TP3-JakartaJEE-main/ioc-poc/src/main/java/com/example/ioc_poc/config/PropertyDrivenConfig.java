package com.example.ioc_poc.config;

import com.example.ioc_poc.dao.DaoApi;
import com.example.ioc_poc.dao.DaoFile;
import com.example.ioc_poc.dao.DaoImpl;
import com.example.ioc_poc.dao.DaoImpl2;
import com.example.ioc_poc.dao.IDao;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
public class PropertyDrivenConfig {

    @Value("${dao.target}")
    private String daoTarget;

    @Bean
    @Primary
    public IDao daoSelector(DaoImpl dao, DaoImpl2 dao2, DaoFile daoFile, DaoApi daoApi) {

        switch (daoTarget) {
            case "dao": return dao;
            case "dao2": return dao2;
            case "daoFile": return daoFile;
            case "daoApi": return daoApi;
            default:
                throw new RuntimeException("DAO inconnu : " + daoTarget);
        }
    }
}
