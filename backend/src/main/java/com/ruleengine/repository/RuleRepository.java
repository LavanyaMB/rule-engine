package com.ruleengine.repository;

import com.ruleengine.entity.Rule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface RuleRepository extends JpaRepository<Rule, Long> {

    List<Rule> findByStatus(Rule.RuleStatus status);

    Optional<Rule> findByName(String name);

    @Query("SELECT r FROM Rule r WHERE r.status = 'ACTIVE' ORDER BY r.priority DESC")
    List<Rule> findActiveRulesOrderByPriority();

    @Query("SELECT r FROM Rule r WHERE LOWER(r.name) LIKE LOWER(CONCAT('%', ?1, '%')) " +
           "OR LOWER(r.description) LIKE LOWER(CONCAT('%', ?1, '%'))")
    List<Rule> searchByKeyword(String keyword);
}
