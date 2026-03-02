package com.javaproject.journal.app.repository;

import com.javaproject.journal.app.entry.JournalEntry;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface journalRespository extends MongoRepository<JournalEntry, String>{
}
