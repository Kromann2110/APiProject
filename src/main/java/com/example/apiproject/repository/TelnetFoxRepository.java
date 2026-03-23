package com.example.apiproject.repository;

public class TelnetFoxRepository implements FoxRepository {

    private final String host;
    private final int port;

    public TelnetFoxRepository(String host, int port) {
        this.host = host;
        this.port = port;
    }

    @Override
    public void sendCommand(int groupNumber, String command, String value) {
        // Stub - telnet connection to be implemented later
        System.out.println("Telnet stub [" + host + ":" + port + "] -> " + command + " " + value);
    }
}