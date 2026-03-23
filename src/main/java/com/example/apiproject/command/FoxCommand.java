package com.example.apiproject.command;

import com.example.apiproject.repository.FoxRepository;

public class FoxCommand implements Command {

    private final String command;
    private final String value;
    private final FoxRepository repository;
    private final int groupNumber;

    public FoxCommand(String command, String value, FoxRepository repository, int groupNumber) {
        this.command = command;
        this.value = value;
        this.repository = repository;
        this.groupNumber = groupNumber;
    }

    @Override
    public void execute() {
        repository.sendCommand(groupNumber, command, value);
    }

    @Override
    public String getDescription() {
        return command + " " + value;
    }
}