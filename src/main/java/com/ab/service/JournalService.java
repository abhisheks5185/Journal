package com.ab.service;
import com.ab.entity.JournalEntry;
import com.ab.entity.User;
import com.ab.repository.JournalEntryRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class JournalService {

    @Autowired
    private JournalEntryRepository repository;

    @Autowired
    private UserService userService;

    // CREATE / UPDATE
    public JournalEntry saveEntry(JournalEntry entry,String userName) {
        User user =userService.findByUserName (userName);
        entry.setDate(LocalDate.now());
        JournalEntry saved = repository.save(entry);
        user.getJournalEntryList().add(saved);
        userService.saveEntry (user);
//        if (entry.getDate() == null) {
//            entry.setDate(LocalDate.now());
//        }
        return repository.save(entry);
    }

    public JournalEntry saveEntry(JournalEntry entry) {
        return repository.save(entry);
    }


//    getall data
    public List<JournalEntry> getAll() {

        return repository.findAll();
    }

//  getby id
    public Optional<JournalEntry> getById(ObjectId id) {

        return repository.findById(id);
    }

//  deletebyid
    public void deleteById(ObjectId id, String userName) {

        User user =userService.findByUserName(userName);
        user.getJournalEntryList().removeIf(x -> x.getId().equals(id));
        userService.saveEntry(user);
        repository.deleteById(id);
    }
}