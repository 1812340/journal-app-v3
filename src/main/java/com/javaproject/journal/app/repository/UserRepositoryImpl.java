package com.javaproject.journal.app.repository;

import com.javaproject.journal.app.entry.UserEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;

import java.util.List;

public class UserRepositoryImpl {

    @Autowired
    private MongoTemplate mongoTemplete;

    public List<UserEntity> getAllEmailforSA(){
        Query query = new Query();
        query.addCriteria(Criteria.where("email").regex("/^[a-zA-Z0–9. _%+-]+@[a-zA-Z0–9. -]+\\. [a-zA-Z]{2,}$/"));
        query.addCriteria(Criteria.where("sentimentAnalysis").is(true));
        query.addCriteria(Criteria.where("roles").in("USER","ADMIN"));
        List<UserEntity> users = mongoTemplete.find(query, UserEntity.class);
            return users;
    }



}
