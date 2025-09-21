package org.example.blackjack;

public class Player extends Participant {
    private int balance;

    public Player(String name, int startingBalance) {
        super(name);
        this.balance = startingBalance;
    }

    public int getBalance() {
        return balance;
    }

    public void placeBet(int amount) {
        if (amount > balance) {
            throw new IllegalArgumentException("Mise supérieure au solde disponible.");
        }
        balance -= amount;
    }

    public void win(int bet) {
        balance += bet * 2;
    }

    public void blackjackWin(int bet) {
        balance += bet + (bet * 3) / 2;
    }

    public void push(int bet) {
        balance += bet;
    }
}
