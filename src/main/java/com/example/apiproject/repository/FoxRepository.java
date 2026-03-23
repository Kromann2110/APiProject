package com.example.apiproject.repository;

public interface FoxRepository {
    void sendCommand(int groupNumber, String command, String value);
}