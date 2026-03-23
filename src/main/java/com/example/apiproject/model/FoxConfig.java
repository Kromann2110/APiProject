package com.example.apiproject.model;

public class FoxConfig {
    private String testTime;
    private String startTime;
    private String stopTime;
    private String foxId;
    private String frequency;
    private String period;
    private String foxCall;

    public FoxConfig() {}

    public String getTestTime()          { return testTime; }
    public void setTestTime(String v)    { this.testTime = v; }

    public String getStartTime()         { return startTime; }
    public void setStartTime(String v)   { this.startTime = v; }

    public String getStopTime()          { return stopTime; }
    public void setStopTime(String v)    { this.stopTime = v; }

    public String getFoxId()             { return foxId; }
    public void setFoxId(String v)       { this.foxId = v; }

    public String getFrequency()         { return frequency; }
    public void setFrequency(String v)   { this.frequency = v; }

    public String getPeriod()            { return period; }
    public void setPeriod(String v)      { this.period = v; }

    public String getFoxCall()           { return foxCall; }
    public void setFoxCall(String v)     { this.foxCall = v; }
}