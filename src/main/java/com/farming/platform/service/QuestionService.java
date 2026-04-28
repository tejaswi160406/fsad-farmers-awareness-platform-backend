package com.farming.platform.service;

import com.farming.platform.dto.*;
import com.farming.platform.entity.Question;
import com.farming.platform.entity.Role;
import com.farming.platform.entity.User;
import com.farming.platform.repository.QuestionRepository;
import com.farming.platform.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class QuestionService {
    private final QuestionRepository questionRepository;
    private final UserRepository userRepository;

    public QuestionService(QuestionRepository questionRepository, UserRepository userRepository) {
        this.questionRepository = questionRepository;
        this.userRepository = userRepository;
    }

    public List<QuestionDto> getQuestions(String email) {
        User currentUser = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<Question> questions = currentUser.getRole() == Role.FARMER
                ? questionRepository.findByFarmerOrderByCreatedAtDesc(currentUser)
                : questionRepository.findAllByOrderByCreatedAtDesc();

        return questions.stream()
                .map(q -> new QuestionDto(
                        q.getId(),
                        q.getQuestion(),
                        q.getAnswer(),
                        q.getFarmer().getName(),
                        q.getFarmer().getEmail()
                ))
                .toList();
    }

    public void postQuestion(String email, QuestionRequest request) {
        User farmer = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (farmer.getRole() != Role.FARMER) {
            throw new RuntimeException("Only farmers can post questions");
        }

        Question question = new Question();
        question.setQuestion(request.getQuestion());
        question.setFarmer(farmer);
        questionRepository.save(question);
    }

    public void answerQuestion(Long id, String email, AnswerRequest request) {
        User currentUser = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (currentUser.getRole() != Role.EXPERT && currentUser.getRole() != Role.ADMIN) {
            throw new RuntimeException("Only expert or admin can answer questions");
        }

        Question question = questionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Question not found"));

        question.setAnswer(request.getAnswer());
        question.setAnsweredAt(LocalDateTime.now());
        questionRepository.save(question);
    }

    public void deleteQuestion(Long id, String email) {
        User currentUser = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (currentUser.getRole() != Role.ADMIN) {
            throw new RuntimeException("Only admin can delete questions");
        }

        Question question = questionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Question not found"));
        questionRepository.delete(question);
    }

    public StatsDto getStats() {
        long totalUsers = userRepository.count();
        long farmers = userRepository.findAll().stream().filter(user -> user.getRole() == Role.FARMER).count();
        long experts = userRepository.findAll().stream().filter(user -> user.getRole() == Role.EXPERT).count();
        long totalQuestions = questionRepository.count();
        long answeredQuestions = questionRepository.countByAnswerIsNotNull();
        String answerRate = totalQuestions == 0 ? "0%" : Math.round((answeredQuestions * 100.0) / totalQuestions) + "%";

        return new StatsDto(totalUsers, farmers, experts, totalQuestions, answerRate);
    }
}
