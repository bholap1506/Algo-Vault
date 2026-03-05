package com.algovault.repository;

import com.algovault.entity.Submission;
import com.algovault.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SubmissionRepository extends JpaRepository<Submission, Long> {
    List<Submission> findByUser(User user);
    List<Submission> findByUserAndStatus(User user, Submission.SubmissionStatus status);
    long countByUserAndStatus(User user, Submission.SubmissionStatus status);
    
    @Query("SELECT COUNT(s) FROM Submission s WHERE s.user = :user AND s.status = 'ACCEPTED'")
    long countAcceptedSubmissionsByUser(@Param("user") User user);
    
    @Query("SELECT COUNT(DISTINCT s.algorithm) FROM Submission s WHERE s.user = :user AND s.status = 'ACCEPTED'")
    long countUniqueProblems(@Param("user") User user);
    
    @Query("SELECT s.algorithm.difficulty, COUNT(s) FROM Submission s WHERE s.user = :user AND s.status = 'ACCEPTED' GROUP BY s.algorithm.difficulty")
    List<Object[]> getAcceptedSubmissionsByDifficulty(@Param("user") User user);
    
    @Query(value = "SELECT algorithm_id, COUNT(*) as submission_count FROM submissions WHERE user_id = :userId GROUP BY algorithm_id ORDER BY submission_count DESC LIMIT 10", nativeQuery = true)
    List<Object[]> getMostAttemptedAlgorithms(@Param("userId") Long userId);
}
