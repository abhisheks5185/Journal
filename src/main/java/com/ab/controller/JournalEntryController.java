package com.ab.controller;

import com.ab.entity.JournalEntry;
import com.ab.entity.User;
import com.ab.service.JournalService;
import com.ab.service.UserService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/entry")
public class JournalEntryController {

    @Autowired
    private JournalService service;

    @Autowired
    private UserService userService;

    @PostMapping("/userName/{userName}")
    public ResponseEntity<JournalEntry> createEntry(@RequestBody JournalEntry entry, @PathVariable String userName) {
        try {
            JournalEntry saved = service.saveEntry(entry, userName);
            return new ResponseEntity<>(saved, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/userName/{userName}")
    public ResponseEntity<?> getAllJournalEntrieofUser(@PathVariable String userName) {
        User user = userService.findByUserName(userName);
        List<JournalEntry> all = user.getJournalEntryList();
        if (all != null && !all.isEmpty()) {
            return new ResponseEntity<>(all, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @GetMapping("/id/{id}")
    public ResponseEntity<?> getEntryById(@PathVariable ObjectId id) {
        Optional<JournalEntry> entry = service.getById(id);

        if (entry.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Entry not found");
        } else {
            return ResponseEntity.ok(entry.get());
        }
    }

    @DeleteMapping("/userName/{userName}/{id}")
    public ResponseEntity<?> deleteEntry(@PathVariable ObjectId id, @PathVariable String userName) {
        service.deleteById(id, userName);
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    @PutMapping("/userName/{userName}/{id}")
    public ResponseEntity<?> updateEntry(@PathVariable ObjectId id,
            @RequestBody JournalEntry newEntry) {

        Optional<JournalEntry> oldEntry = service.getById(id);

        if (oldEntry.isPresent()) {
            JournalEntry entry = oldEntry.get();
            entry.setTitle(newEntry.getTitle());
            entry.setContent(newEntry.getContent());

            JournalEntry updated = service.saveEntry(entry);
            return ResponseEntity.ok(updated);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Entry not found");
        }
    }
}
