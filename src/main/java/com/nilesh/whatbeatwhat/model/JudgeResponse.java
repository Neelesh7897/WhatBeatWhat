package com.nilesh.whatbeatwhat.model;

public class JudgeResponse {
    private String winner;
    private String reason;

    public JudgeResponse() {
    }

    public JudgeResponse(String winner, String reason) {
        this.winner = winner;
        this.reason = reason;
    }

    public String getWinner() {
        return winner;
    }

    public void setWinner(String winner) {
        this.winner = winner;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }
}

