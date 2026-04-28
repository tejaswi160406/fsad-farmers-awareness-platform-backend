package com.farming.platform.dto;

import jakarta.validation.constraints.NotBlank;

public class AnswerRequest {
    @NotBlank
    private String answer;

    public String getAnswer() { return answer; }
    public void setAnswer(String answer) { this.answer = answer; }
}
