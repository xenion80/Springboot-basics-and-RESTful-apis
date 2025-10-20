package com.codingshuttle.karan.week1.introductionToSpringboot;

import com.codingshuttle.karan.week1.introductionToSpringboot.springbasics.DB;
import org.springframework.stereotype.Service;

@Service
public class DBservice  {

    final private DB db;

    public DBservice(DB db){
        this.db=db;
    }

    String getdata(){
        return db.getdata();

    }
}
