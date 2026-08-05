package com.project.logBookApp.service;

import com.project.logBookApp.entity.LogEntry;
import com.project.logBookApp.repository.EntryRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class EntryService {

    @Autowired
    EntryRepository entryRepository;

    public void saveEntry(LogEntry logEntry){
        entryRepository.save(logEntry);

    }

    public List<LogEntry> getAllEntries(){
        return entryRepository.findAll();
    }

    public Optional<LogEntry> findById(ObjectId id){
        return entryRepository.findById(id);
    }

    public void deleteById(ObjectId id){
        entryRepository.deleteById(id);
    }


}
