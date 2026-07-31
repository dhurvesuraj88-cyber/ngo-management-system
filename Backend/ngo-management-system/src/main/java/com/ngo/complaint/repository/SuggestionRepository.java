package com.ngo.complaint.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ngo.complaint.entity.Suggestion;
import com.ngo.complaint.enums.SuggestionCategory;
import com.ngo.complaint.enums.SuggestionStatus;

@Repository
public interface SuggestionRepository extends JpaRepository<Suggestion, Long> {

    List<Suggestion> findByStatus(SuggestionStatus status);

    List<Suggestion> findByCategory(SuggestionCategory category);

    long countByStatus(SuggestionStatus status);

    @Query("SELECT s.category, COUNT(s) FROM Suggestion s GROUP BY s.category")
    List<Object[]> countSuggestionsByCategory();

    List<Suggestion> findAllByOrderByUpvotesDesc();
}
