package com.nilesh.whatbeatwhat.model;

public class JudgeRequest {
    private String current;
    private String challenger;
//This process is called JSON → Java Object Mapping.
    public JudgeRequest() {
    }

    public String getCurrent() {
        return current;
    }

    public void setCurrent(String current) {
        this.current = current;
    }

    public String getChallenger() {
        return challenger;
    }

    public void setChallenger(String challenger) {
        this.challenger = challenger;
    }
}
