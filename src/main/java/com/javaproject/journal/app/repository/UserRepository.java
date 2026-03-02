package com.javaproject.journal.app.repository;

import com.javaproject.journal.app.entry.UserEntity;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserRepository extends MongoRepository<UserEntity, String> {
    UserEntity findByUsername (String username);

    UserEntity deleteByUsername (String username);
}
