package com.project.logBookApp.repository;

import com.project.logBookApp.entity.User;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserRepository extends MongoRepository<User, ObjectId> {

    /**
     * Spring automatically creates this query based on the method name.
     * "findByUsername" tells Spring to find a User whose "username" field
     * matches the given username. No implementation is required.
     */
    User findByUsername(String username);

    void deleteByUserName(String username);
}
