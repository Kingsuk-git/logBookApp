package com.project.logBookApp.controller;

import com.project.logBookApp.entity.LogEntry;
import com.project.logBookApp.service.EntryService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@RestController
@RequestMapping("/logs")
public class EntryControllerAdvanced {

    @Autowired
    private EntryService entryService;

    @GetMapping
    public List<LogEntry> getAll(){
        return entryService.getAllEntries();

    }

    @PostMapping
    public LogEntry createEntry(@RequestBody LogEntry Entry){
        Entry.setDate(LocalDateTime.now());
        entryService.saveEntry(Entry);
        return Entry;
    }

    @GetMapping("id/{myId}")
    public LogEntry getLogEntryById(@PathVariable ObjectId myId){
        return entryService.findById(myId).orElse(null);

    }

    @DeleteMapping("/id/{myId}")
    public boolean deleteLogEntryById(@PathVariable ObjectId myId){
        entryService.deleteByid(myId);
        return true;
    }

    @PutMapping("/id/{myId}")
    public LogEntry updateLogEntryById(@PathVariable ObjectId myId,@RequestBody LogEntry newEntry){
        LogEntry old = entryService.findById(myId).orElse(null);

        if(old!=null){
            old.setTitle(newEntry.getTitle() != null && !newEntry.getTitle().isEmpty() ? newEntry.getTitle() : old.getTitle());
            old.setContent(newEntry.getContent()!=null && !newEntry.getContent().isEmpty() ? newEntry.getContent() : old.getContent());
        }
        entryService.saveEntry(old);
        return old;
    }
}
