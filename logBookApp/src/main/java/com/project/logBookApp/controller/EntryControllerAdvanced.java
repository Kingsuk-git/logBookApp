package com.project.logBookApp.controller;

import com.project.logBookApp.entity.LogEntry;
import com.project.logBookApp.entity.User;
import com.project.logBookApp.service.EntryService;
import com.project.logBookApp.service.UserService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/logs")
public class EntryControllerAdvanced {

    @Autowired
    private EntryService entryService;

    @Autowired
    private UserService userService;

    @GetMapping
    public ResponseEntity<?> getAllLogEntriesOfUser(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userName = authentication.getName();
        User user = userService.findByUsername(userName);
        List<LogEntry> all = user.getLogEntries();
        if(all !=null && !all.isEmpty()){
            return new ResponseEntity<>(all,HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);

    }

    @PostMapping
    public ResponseEntity<LogEntry> createEntry(@RequestBody LogEntry Entry){
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String userName = authentication.getName();
            Entry.setDate(LocalDateTime.now());
            //User user = userService.findByUsername(userName);
            entryService.saveEntry(Entry, userName);
            return new ResponseEntity<>(Entry, HttpStatus.CREATED);
        }
        catch (Exception e){
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("id/{myId}")
    public ResponseEntity<LogEntry> getLogEntryById(@PathVariable ObjectId myId){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userName = authentication.getName();
        User user = userService.findByUsername(userName);

        List<LogEntry> collect = user.getLogEntries().stream().filter(x->x.getId().equals(myId)).toList();

        if(!collect.isEmpty()) {
            Optional<LogEntry> logEntry = entryService.findById(myId);
            if (logEntry.isPresent()) {
                return new ResponseEntity<>(logEntry.get(), HttpStatus.OK);
            }
        }
         return new ResponseEntity<>(HttpStatus.NOT_FOUND);

    }

    @DeleteMapping("/id/{myId}")
    public ResponseEntity<?> deleteLogEntryById(@PathVariable ObjectId myId){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userName = authentication.getName();
        boolean removed = entryService.deleteById(myId,userName);
        if(removed) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        }

    @PutMapping("/id/{myId}")
    public ResponseEntity<?> updateLogEntryById(@PathVariable ObjectId myId,@RequestBody LogEntry newEntry){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userName = authentication.getName();
        User user = userService.findByUsername(userName);

        LogEntry old = entryService.findById(myId).orElse(null);
        List<LogEntry> collect = user.getLogEntries().stream().filter(x->x.getId().equals(myId)).toList();

        if(!collect.isEmpty()) {
            Optional<LogEntry> logEntry = entryService.findById(myId);
            if (logEntry.isPresent()) {
                old = logEntry.get();
                old.setTitle(newEntry.getTitle() != null && !newEntry.getTitle().isEmpty() ? newEntry.getTitle() : old.getTitle());
                old.setContent(newEntry.getContent()!=null && !newEntry.getContent().isEmpty() ? newEntry.getContent() : old.getContent());
                entryService.saveEntry(old);
                return new ResponseEntity<>(old,HttpStatus.OK);
            }
        }

        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}
