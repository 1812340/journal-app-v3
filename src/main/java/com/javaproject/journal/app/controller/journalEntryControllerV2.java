package com.javaproject.journal.app.controller;

import com.javaproject.journal.app.entry.JournalEntry;
import com.javaproject.journal.app.entry.UserEntity;
import com.javaproject.journal.app.service.UserService;
import com.javaproject.journal.app.service.journalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/journal")
public class journalEntryControllerV2 {

    @Autowired
    private journalService journalService;
    
    @Autowired
    private UserService userService;
    
    @GetMapping
    public ResponseEntity<?> getAllJournalentriesByUser(){
        Authentication authentication= SecurityContextHolder.getContext().getAuthentication();
        String username= authentication.getName();
        UserEntity user = userService.findByUsername(username);
        List<JournalEntry> all = user.getJournalEntry();
        if(all != null && !all.isEmpty()){

        return new ResponseEntity<>(all, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);

    }

    @PostMapping
    public ResponseEntity<JournalEntry> create(@RequestBody JournalEntry myEntry ){
        try {
         Authentication authentication=   SecurityContextHolder.getContext().getAuthentication();
         String username= authentication.getName();
        journalService.saveEntries(myEntry, username);
        return new ResponseEntity<>(myEntry, HttpStatus.CREATED);

        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

    }

    @GetMapping("/id/{myId}")
    public ResponseEntity<JournalEntry> getEntryById (@PathVariable String myId){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username= authentication.getName();
   UserEntity user = userService.findByUsername(username);
        List<JournalEntry> collect = user.getJournalEntry().stream().filter(x -> x.getId().equals(myId)).collect(Collectors.toList());

        if(!collect.isEmpty()){

        Optional<JournalEntry> journalEntry = journalService.findbyId(myId);
        if(journalEntry.isPresent()){
            return new ResponseEntity<>(journalEntry.get(), HttpStatus.OK);
        }
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/id/{myId}")
    public ResponseEntity<?>  DeletebyId (@PathVariable String myId){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username= authentication.getName();

         boolean removed = journalService.deleteById(myId,username);
         if(removed){

         return new ResponseEntity<>(HttpStatus.OK);
         }
         return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

        @PutMapping("/id/{myid}")
        public ResponseEntity<?>  updateEntry (@PathVariable String myid ,
                                               @RequestBody JournalEntry newEntry
                                            ){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username= authentication.getName();
        UserEntity user= userService.findByUsername(username);
            List<JournalEntry> collect = user.getJournalEntry().stream().filter(x -> x.getId().equals(myid)).collect(Collectors.toList());
            if(!collect.isEmpty()){
               Optional<JournalEntry> journalEntry= journalService.findbyId(myid);
               if(journalEntry.isPresent()){
                   JournalEntry old = journalEntry.get();
                   old.setTitle(newEntry.getTitle() != null && !newEntry.getTitle().equals("") ? newEntry.getTitle() : old.getTitle());
                   old.setContent(newEntry.getContent() != null && !newEntry.getContent().equals("") ? newEntry.getContent() : old.getContent());
                   journalService.saveEntries(old);
                   return new ResponseEntity<>(old, HttpStatus.OK);
               }
            }

            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
}
