package com.example.apiproject.controller;

import com.example.apiproject.command.CommandManager;
import com.example.apiproject.command.FoxCommand;
import com.example.apiproject.repository.ApiFoxRepository;
import com.example.apiproject.repository.FoxRepository;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class FoxController {

    @FXML private TextField testTimeField;
    @FXML private TextField startTimeField;
    @FXML private TextField stopTimeField;
    @FXML private TextField foxIdField;
    @FXML private TextField frequencyField;
    @FXML private TextField periodField;
    @FXML private TextField foxCallField;
    @FXML private TextField groupNumberField;
    @FXML private Label statusLabel;
    @FXML private ListView<String> commandListView;

    private final FoxRepository repository = new ApiFoxRepository();
    private final CommandManager commandManager = new CommandManager();

    @FXML
    private void handleQueueCommands() {
        commandManager.clearCommands();
        commandListView.getItems().clear();

        int groupNumber;
        try {
            groupNumber = Integer.parseInt(groupNumberField.getText().trim());
        } catch (NumberFormatException e) {
            statusLabel.setText("Please enter a valid group number.");
            return;
        }

        queueIfNotEmpty("wr test",   testTimeField.getText(),   groupNumber);
        queueIfNotEmpty("wr start",  startTimeField.getText(),  groupNumber);
        queueIfNotEmpty("wr stop",   stopTimeField.getText(),   groupNumber);
        queueIfNotEmpty("wr id",     foxIdField.getText(),      groupNumber);
        queueIfNotEmpty("wr freq",   frequencyField.getText(),  groupNumber);
        queueIfNotEmpty("wr period", periodField.getText(),     groupNumber);
        queueIfNotEmpty("wr call",   foxCallField.getText(),    groupNumber);

        statusLabel.setText(commandManager.getQueueSize() + " command(s) queued. Press Execute to send.");
    }

    @FXML
    private void handleExecuteAll() {
        if (commandManager.getQueueSize() == 0) {
            statusLabel.setText("No commands queued. Fill in fields and press Queue first.");
            return;
        }
        commandManager.executeAll();
        commandListView.getItems().clear();
        statusLabel.setText("All commands sent successfully!");
    }

    private void queueIfNotEmpty(String command, String value, int groupNumber) {
        if (value != null && !value.trim().isEmpty()) {
            FoxCommand cmd = new FoxCommand(command, value.trim(), repository, groupNumber);
            commandManager.addCommand(cmd);
            commandListView.getItems().add(cmd.getDescription());
        }
    }
}