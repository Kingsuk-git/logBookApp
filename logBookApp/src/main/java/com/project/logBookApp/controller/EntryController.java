package com.project.logBookApp.controller;

import com.project.logBookApp.entity.LogEntry;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@RestController
@RequestMapping("/basiclogs")
public class EntryController {
    private HashMap<Long, LogEntry> Entries = new HashMap<>();

    @GetMapping
    public List<LogEntry> getAll(){
        return new ArrayList<>(Entries.values());
    }

//    @PostMapping
//    public boolean createEntry(@RequestBody LogEntry Entry){
//        Entries.put(Entry.getId(),Entry);
//        return  true;
//    }

    @GetMapping("id/{myId}")
    public LogEntry getLogEntryById(@PathVariable Long myId){
        return Entries.get(myId);
    }

    @DeleteMapping("id/{myId}")
    public LogEntry deleteLogEntryById(@PathVariable Long myId){
        return Entries.remove(myId);
    }

    @PutMapping
    public LogEntry updateLogEntryById(@PathVariable Long myId,@RequestBody LogEntry Entry){
        return Entries.put(myId,Entry);
    }
}
