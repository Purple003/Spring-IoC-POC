package com.example.ioc_poc.metier;

import com.example.ioc_poc.dao.IDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class MetierImpl implements IMetier {

    private IDao dao;

    @Autowired
    public void setDao(@Qualifier("daoSelector") IDao dao) {
        this.dao = dao;
    }

    public void process() {
        System.out.println("Valeur DAO : " + dao.getValue());
    }
}