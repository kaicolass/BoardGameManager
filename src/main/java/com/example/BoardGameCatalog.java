package com.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import com.example.BoardGame;

public class BoardGameCatalog {
    private final List<BoardGame> games = new ArrayList<>();

    public void addGame(BoardGame game) {
        if (game == null) {
            throw new IllegalArgumentException("Game cannot be null.");
        }
        games.add(game);
    }

    public Optional<BoardGame> findGameByName(String name) {
        return games.stream()
                .filter(game -> game.getName().equalsIgnoreCase(name))
                .findFirst();
    }

    public int getTotalGames() {
        return games.size();
    }
}