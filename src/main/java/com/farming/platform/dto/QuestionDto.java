package com.farming.platform.dto;

public class QuestionDto {
    private Long id;
    private String question;
    private String answer;
    private String farmerName;
    private String farmerEmail;

    public QuestionDto(Long id, String question, String answer, String farmerName, String farmerEmail) {
        this.id = id;
        this.question = question;
        this.answer = answer;
        this.farmerName = farmerName;
        this.farmerEmail = farmerEmail;
    }

    public Long getId() { return id; }
    public String getQuestion() { return question; }
    public String getAnswer() { return answer; }
    public String getFarmerName() { return farmerName; }
    public String getFarmerEmail() { return farmerEmail; }
}
