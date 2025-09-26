package com.example;

public class BoardGame {
    private String name;
    private int minPlayers;
    private int maxPlayers;
    private String editora; 

    public BoardGame(String name, int minPlayers, int maxPlayers, String editora) {
        this.name = name;
        this.minPlayers = minPlayers;
        this.maxPlayers = maxPlayers;
        this.editora = editora; 
    }

    public String getName() {
        return name;
    }
    
    public String getEditora() {
        return editora;
    }
}