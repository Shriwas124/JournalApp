package com.crystal.jnrlApp.repository;

import com.crystal.jnrlApp.entity.JournalEntry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JournalRepository extends JpaRepository<JournalEntry,String> {

}