package com.algovault.repository;

import com.algovault.entity.Algorithm;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AlgorithmRepository extends JpaRepository<Algorithm, Long> {
    Optional<Algorithm> findByName(String name);
    List<Algorithm> findByCategory(String category);
    List<Algorithm> findByDifficulty(Algorithm.Difficulty difficulty);
    
    @Query("SELECT a FROM Algorithm a WHERE LOWER(a.name) LIKE LOWER(CONCAT('%', :query, '%')) OR LOWER(a.category) LIKE LOWER(CONCAT('%', :query, '%'))")
    List<Algorithm> searchAlgorithms(String query);
}
