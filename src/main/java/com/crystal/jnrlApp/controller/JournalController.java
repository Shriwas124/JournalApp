package com.crystal.jnrlApp.controller;

import com.crystal.jnrlApp.Service.JournalService;
import com.crystal.jnrlApp.Service.UserService;
import com.crystal.jnrlApp.entity.JournalEntry;
import com.crystal.jnrlApp.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/journal")
public class JournalController {

    @Autowired
    private JournalService journalService;

    @Autowired
    private UserService userService;

    // -----------------------------
    // 1) GET ALL ENTRIES OF LOGGED-IN USER
    // -----------------------------
    @GetMapping
    public ResponseEntity<?> getAll() {

        String username = userService.getLoggedInUserName();   // who is logged in
        User user = userService.findByUserName(username);      // find that user

        if (user == null) {
            return ResponseEntity.status(404).body("User not found");
        }

        return ResponseEntity.ok(user.getJournalEntries());     // return all entries
    }

    // -----------------------------
    // 2) CREATE NEW ENTRY
    // -----------------------------
    @PostMapping
    public ResponseEntity<?> create(@RequestBody JournalEntry entry) {

        String username = userService.getLoggedInUserName();
        journalService.saveEntry(entry, username);              // save entry for that user

        return ResponseEntity.status(201).body(entry);          // return saved entry
    }

    // -----------------------------
    // 3) GET SINGLE ENTRY BY ID
    // -----------------------------
    @GetMapping("/{id}")
    public ResponseEntity<?> getOne(@PathVariable String id) {

        JournalEntry entry = journalService.journalEntryById(id);

        if (entry == null) {
            return ResponseEntity.status(404).body("Entry not found");
        }

        // Only owner can see
        String username = userService.getLoggedInUserName();
        if (!entry.getUser().getUserName().equals(username)) {
            return ResponseEntity.status(401).body("Unauthorized");
        }

        return ResponseEntity.ok(entry);
    }

    // -----------------------------
    // 4) UPDATE ENTRY
    // -----------------------------
    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable String id,
                                    @RequestBody JournalEntry updated) {

        JournalEntry entry = journalService.journalEntryById(id);

        if (entry == null) {
            return ResponseEntity.status(404).body("Entry not found");
        }

        // Only owner can update
        String username = userService.getLoggedInUserName();
        if (!entry.getUser().getUserName().equals(username)) {
            return ResponseEntity.status(401).body("Unauthorized");
        }

        // Update fields (simple)
        entry.setTitle(updated.getTitle());
        entry.setContent(updated.getContent());

        journalService.saveEntry(entry);
        return ResponseEntity.ok(entry);
    }

    // -----------------------------
    // 5) DELETE ENTRY
    // -----------------------------
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable String id) {

        JournalEntry entry = journalService.journalEntryById(id);

        if (entry == null) {
            return ResponseEntity.status(404).body("Entry not found");
        }

        String username = userService.getLoggedInUserName();
        if (!entry.getUser().getUserName().equals(username)) {
            return ResponseEntity.status(401).body("Unauthorized");
        }

        journalService.deleteById(id);
        return ResponseEntity.ok("Deleted");
    }
}