package game;

import webserver.GameServer;

public class Main {
    public static void main(String[] args) {
        GameServer server = new GameServer();
        server.start();
    }
}