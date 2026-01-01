package com.springproject.ai_system_design_interviewer.ai;

public class StructuredAIResponse {

    private int scalability;
    private int availability;
    private int latency;
    private int dataModeling;
    private int tradeOffs;

    private String feedback;

    public int getScalability() {
        return scalability;
    }

    public void setScalability(int scalability) {
        this.scalability = scalability;
    }

    public int getAvailability() {
        return availability;
    }

    public void setAvailability(int availability) {
        this.availability = availability;
    }

    public int getLatency() {
        return latency;
    }

    public void setLatency(int latency) {
        this.latency = latency;
    }

    public int getDataModeling() {
        return dataModeling;
    }

    public void setDataModeling(int dataModeling) {
        this.dataModeling = dataModeling;
    }

    public int getTradeOffs() {
        return tradeOffs;
    }

    public void setTradeOffs(int tradeOffs) {
        this.tradeOffs = tradeOffs;
    }

    public String getFeedback() {
        return feedback;
    }

    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }

    public double overallScore() {
        return (scalability + availability + latency + dataModeling + tradeOffs) / 5.0;
    }
}
