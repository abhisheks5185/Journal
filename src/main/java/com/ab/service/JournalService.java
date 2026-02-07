package com.ab.service;

import com.ab.entity.JournalEntry;
import com.ab.repository.JournalEntryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Component
public class JournalService {

    @Autowired
    private JournalEntryRepository repository;

    // CREATE / UPDATE
    public JournalEntry saveEntry(JournalEntry entry) {
        entry.setDate(LocalDate.now());
        return repository.save(entry);
    }

    // READ ALL
    public List<JournalEntry> getAll() {
        return repository.findAll();
    }

    // READ BY ID
    public Optional<JournalEntry> getById(String id) {
        return repository.findById(id);
    }

    // DELETE
    public void deleteById(String id) {
        repository.deleteById(id);
    }
}
