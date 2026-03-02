package com.javaproject.journal.app.service;

import com.javaproject.journal.app.entry.JournalEntry;
import com.javaproject.journal.app.entry.UserEntity;
import com.javaproject.journal.app.repository.journalRespository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class journalService {

    @Autowired
    private journalRespository journalRespository;

    @Autowired
    private UserService userService;

private static final Logger logger = LoggerFactory.getLogger(JournalEntry.class);

    @Transactional
    public void saveEntries(JournalEntry journalEntry, String username){
        try {
        UserEntity user= userService.findByUsername(username);
        journalEntry.setDate(LocalDateTime.now());
       JournalEntry saved= journalRespository.save(journalEntry);
       user.getJournalEntry().add(saved);
       userService.saveUser(user);

        }catch (Exception e){
            System.out.println(e);
            throw  new RuntimeException("an error received due to saving the entry",e);
        }
    }
    public void saveEntries(JournalEntry journalEntry){

        journalRespository.save(journalEntry);
    }

    public List<JournalEntry> findAll(){
        return journalRespository.findAll();
    }

    public Optional<JournalEntry> findbyId(String id){
        return journalRespository.findById(id);
    }

    @Transactional
    public Boolean  deleteById(String id, String username){
        Boolean removed = false;
        try {
            UserEntity user= userService.findByUsername(username);
             removed= user.getJournalEntry().removeIf(x -> x.getId().equals(id));
            if(removed){

             userService.saveUser(user);
              journalRespository.deleteById(id);
            }
        } catch (Exception e) {
            throw new RuntimeException("error is coming in deleteing"+e);
        }
        return removed;
    }

//    public  List<JournalEntry> findByUserName(String username){
//
//    }
}
