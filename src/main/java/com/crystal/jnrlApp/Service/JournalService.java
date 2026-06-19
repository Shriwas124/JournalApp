package com.crystal.jnrlApp.Service;

import com.crystal.jnrlApp.entity.JournalEntry;
import com.crystal.jnrlApp.entity.User;
import com.crystal.jnrlApp.repository.JournalRepository;
import com.crystal.jnrlApp.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class JournalService {

    @Autowired
    private JournalRepository journalRepository;

    @Autowired
    private UserService userService;

    // -------------------------------------------------------
    // 🔥 GET ALL JOURNAL ENTRIES (from repository)
    // -------------------------------------------------------
    public List<JournalEntry> getAll() {
        return journalRepository.findAll();
    }

    // -------------------------------------------------------
    // 🔥 CREATE ENTRY FOR A SPECIFIC USER
    // -------------------------------------------------------
    @Transactional
    public void saveEntry(JournalEntry journalEntry, String userName) {

        User user = userService.findByUserName(userName);

        if (user != null) {
            journalEntry.setUser(user);     // IMPORTANT: sets user_id in MySQL
        }

        journalEntry.setDate(LocalDateTime.now()); // set today's date
        journalRepository.save(journalEntry);
    }

    // -------------------------------------------------------
    // 🔥 SAVE / UPDATE ENTRY
    // -------------------------------------------------------
    public void saveEntry(JournalEntry journalEntry) {
        journalRepository.save(journalEntry);
    }

    // -------------------------------------------------------
    // 🔥 GET A JOURNAL ENTRY BY ID
    // -------------------------------------------------------
    public JournalEntry journalEntryById(String id) {
        return journalRepository.findById(id).orElse(null);
    }

    // -------------------------------------------------------
    // 🔥 DELETE JOURNAL ENTRY
    // -------------------------------------------------------
    public void deleteById(String id) {
        journalRepository.deleteById(id);
    }


}