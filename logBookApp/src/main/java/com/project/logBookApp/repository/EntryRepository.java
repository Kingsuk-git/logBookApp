package com.project.logBookApp.repository;


import com.project.logBookApp.entity.LogEntry;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface EntryRepository extends MongoRepository<LogEntry, ObjectId> {
}
