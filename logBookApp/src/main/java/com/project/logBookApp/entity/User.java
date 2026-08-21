package com.project.logBookApp.entity;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.List;

@Document
@Data
@NoArgsConstructor
public class User {

    @Id
    @Indexed(unique = true)
    private ObjectId id;

    @NonNull
    private String userName;

    @NonNull
    private String password;

    @DBRef
    private List<LogEntry> logEntries = new ArrayList<>();
    private List<String> roles;
}
