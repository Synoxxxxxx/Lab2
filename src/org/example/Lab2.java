package org.example;

import org.example.blackjack.BlackjackGame;

public class Lab2 {
    public static void main(String[] args) {
        BlackjackGame game = new BlackjackGame("Joueur", 500);
        game.play();
    }
}
