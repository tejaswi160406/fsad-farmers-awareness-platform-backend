package com.farming.platform.controller;

import com.farming.platform.dto.AnswerRequest;
import com.farming.platform.dto.QuestionRequest;
import com.farming.platform.service.QuestionService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/questions")
public class QuestionController {
    private final QuestionService questionService;

    public QuestionController(QuestionService questionService) {
        this.questionService = questionService;
    }

    @GetMapping
    public ResponseEntity<?> getQuestions(Authentication authentication) {
        return ResponseEntity.ok(Map.of("questions", questionService.getQuestions(authentication.getName())));
    }

    @PostMapping
    public ResponseEntity<?> postQuestion(@Valid @RequestBody QuestionRequest request, Authentication authentication) {
        questionService.postQuestion(authentication.getName(), request);
        return ResponseEntity.ok(Map.of("message", "Question posted successfully"));
    }

    @PutMapping("/{id}/answer")
    public ResponseEntity<?> answerQuestion(@PathVariable Long id,
                                            @Valid @RequestBody AnswerRequest request,
                                            Authentication authentication) {
        questionService.answerQuestion(id, authentication.getName(), request);
        return ResponseEntity.ok(Map.of("message", "Answer submitted successfully"));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteQuestion(@PathVariable Long id, Authentication authentication) {
        questionService.deleteQuestion(id, authentication.getName());
        return ResponseEntity.ok(Map.of("message", "Question deleted successfully"));
    }

    @GetMapping("/stats")
    public ResponseEntity<?> getStats() {
        return ResponseEntity.ok(Map.of("stats", questionService.getStats()));
    }
}
