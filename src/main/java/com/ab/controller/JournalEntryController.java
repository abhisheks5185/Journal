package com.ab.controller;

import com.ab.entity.JournalEntry;
import com.ab.service.JournalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/entry")
public class JournalEntryController {

    @Autowired
    private JournalService service;

    // CREATE
    @PostMapping
    public JournalEntry createEntry(@RequestBody JournalEntry entry) {
        return service.saveEntry(entry);
    }

    // READ ALL
    @GetMapping
    public List<JournalEntry> getAllEntries() {
        return service.getAll();
    }

    // READ BY ID
    @GetMapping("/{id}")
    public Optional<JournalEntry> getEntryById(@PathVariable String id) {
        return service.getById(id);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deleteEntry(@PathVariable String id) {
        service.deleteById(id);
        return "Deleted Successfully";
    }
}
