package com.example.apiproject.command;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class CommandManager {

    private final List<Command> commandQueue = new ArrayList<>();

    public void addCommand(Command command) {
        commandQueue.add(command);
    }

    public void executeAll() {
        Iterator<Command> iterator = commandQueue.iterator();
        while (iterator.hasNext()) {
            Command cmd = iterator.next();
            cmd.execute();
            iterator.remove();
        }
    }

    public List<Command> getQueuedCommands() {
        return new ArrayList<>(commandQueue);
    }

    public void clearCommands() {
        commandQueue.clear();
    }

    public int getQueueSize() {
        return commandQueue.size();
    }
}