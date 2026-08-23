package com.project.logBookApp.service;

import com.project.logBookApp.entity.LogEntry;
import com.project.logBookApp.entity.User;
import com.project.logBookApp.repository.EntryRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Component
public class EntryService {

    @Autowired
    private EntryRepository entryRepository;

    @Autowired
    private UserService userService;

    @Transactional
    public void saveEntry(LogEntry logEntry, String userName){
        User user = userService.findByUsername(userName);
        LogEntry saved = entryRepository.save(logEntry);
        user.getLogEntries().add(saved);
        userService.save(user);

    }

    public void saveEntry(LogEntry logEntry){
        entryRepository.save(logEntry);
    }

    public List<LogEntry> getAllEntries(){
        return entryRepository.findAll();
    }

    public Optional<LogEntry> findById(ObjectId id){
        return entryRepository.findById(id);
    }

    @Transactional
    public boolean deleteById(ObjectId id, String userName) {
        boolean removed = false;
        try {
            User user = userService.findByUsername(userName);
            removed = user.getLogEntries().removeIf(x -> x.getId().equals(id));
            if (removed) {
                userService.save(user);
                entryRepository.deleteById(id);
            }
        } catch (Exception e) {
            System.out.println(e);
            throw new RuntimeException("Something went Wrong", e);
        }
        return removed;
    }
}
