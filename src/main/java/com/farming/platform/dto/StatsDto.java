package com.farming.platform.dto;

public class StatsDto {
    private long totalUsers;
    private long farmers;
    private long experts;
    private long totalQuestions;
    private String answerRate;

    public StatsDto(long totalUsers, long farmers, long experts, long totalQuestions, String answerRate) {
        this.totalUsers = totalUsers;
        this.farmers = farmers;
        this.experts = experts;
        this.totalQuestions = totalQuestions;
        this.answerRate = answerRate;
    }

    public long getTotalUsers() { return totalUsers; }
    public long getFarmers() { return farmers; }
    public long getExperts() { return experts; }
    public long getTotalQuestions() { return totalQuestions; }
    public String getAnswerRate() { return answerRate; }
}
