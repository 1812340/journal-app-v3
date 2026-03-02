package com.javaproject.journal.app.service;

import com.javaproject.journal.app.entry.UserEntity;
import com.javaproject.journal.app.repository.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class UserService {

    private  static  final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @Autowired
    private UserRepository userRespository;

    public boolean saveNewUser(UserEntity userEntity){
        try {
            userEntity.setPassword(passwordEncoder.encode(userEntity.getPassword()));
            userEntity.setRole(Arrays.asList("USER"));
             userRespository.save(userEntity);
             return true;
        } catch (Exception e) {
            log.error("Error occured for {}",userEntity.getUsername(),e);
            return false;
        }
    }
    public UserEntity  saveUser(UserEntity userEntity){
        return userRespository.save(userEntity);
    }

    public void createAdmin(UserEntity user){
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRole(Arrays.asList("USER","ADMIN"));
        userRespository.save(user);
    }

    public List<UserEntity> findAllUser(){
        return userRespository.findAll();
    }

    public Optional<UserEntity> findbyIdUser(String id){
        return userRespository.findById(id);
    }

    public void  deleteByIdUser(String id){
        userRespository.deleteById(id);
    }


    public UserEntity findByUsername(String username){
        return userRespository.findByUsername(username);
    }
}
