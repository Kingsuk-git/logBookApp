package com.project.logBookApp.controller;

import com.project.logBookApp.entity.LogEntry;
import com.project.logBookApp.service.EntryService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/logs")
public class EntryControllerAdvanced {

    @Autowired
    private EntryService entryService;

    @GetMapping
    public ResponseEntity<?> getAll(){
        List<LogEntry> all = entryService.getAllEntries();
        if(all !=null && !all.isEmpty()){
            return new ResponseEntity<>(all,HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);

    }

    @PostMapping
    public ResponseEntity<LogEntry> createEntry(@RequestBody LogEntry Entry){
        try {
            Entry.setDate(LocalDateTime.now());
            entryService.saveEntry(Entry);
            return new ResponseEntity<>(Entry, HttpStatus.CREATED);
        }
        catch (Exception e){
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("id/{myId}")
    public ResponseEntity<LogEntry> getLogEntryById(@PathVariable ObjectId myId){
         Optional<LogEntry> logEntry = entryService.findById(myId);
         if(logEntry.isPresent()){
             return new ResponseEntity<>(logEntry.get(), HttpStatus.OK);
         }
         return new ResponseEntity<>(HttpStatus.NOT_FOUND);

    }

    @DeleteMapping("/id/{myId}")
    public ResponseEntity<?> deleteLogEntryById(@PathVariable ObjectId myId){
        entryService.deleteByid(myId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PutMapping("/id/{myId}")
    public ResponseEntity<?> updateLogEntryById(@PathVariable ObjectId myId,@RequestBody LogEntry newEntry){
        LogEntry old = entryService.findById(myId).orElse(null);

        if(old!=null){
            old.setTitle(newEntry.getTitle() != null && !newEntry.getTitle().isEmpty() ? newEntry.getTitle() : old.getTitle());
            old.setContent(newEntry.getContent()!=null && !newEntry.getContent().isEmpty() ? newEntry.getContent() : old.getContent());
            entryService.saveEntry(old);
            return new ResponseEntity<>(old,HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}
