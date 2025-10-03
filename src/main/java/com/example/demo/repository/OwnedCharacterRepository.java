// OwnedCharacterRepository.java
package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.OwnedCharacter;

@Repository
public interface OwnedCharacterRepository extends JpaRepository<OwnedCharacter, Integer> {
    List<OwnedCharacter> findByUsername(String username);
}
