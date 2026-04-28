package com.farming.platform.repository;

import com.farming.platform.entity.Question;
import com.farming.platform.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface QuestionRepository extends JpaRepository<Question, Long> {
    List<Question> findByFarmerOrderByCreatedAtDesc(User farmer);
    List<Question> findAllByOrderByCreatedAtDesc();
    long countByAnswerIsNotNull();
}
