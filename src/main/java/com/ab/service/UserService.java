package com.ab.service;
import com.ab.entity.JournalEntry;
import com.ab.entity.User;
import com.ab.repository.JournalEntryRepository;
import com.ab.repository.UserRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository repository;

//    Save
    public User saveEntry(User user) {
        return repository.save(user);
    }
//  get

    public List<User> getAll() {

        return repository.findAll();
    }
//    getby id
    public Optional<User> getById(ObjectId id) {

        return repository.findById(id);
    }

//  Delete by id
    public void deleteById(ObjectId id) {

        repository.deleteById(id);
    }

    public User findByUserName(String userName) {
        return repository.findByUserName(userName);
    }
}