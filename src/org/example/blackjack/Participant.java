package org.example.blackjack;

public abstract class Participant {
    private final String name;
    private final Hand hand = new Hand();

    protected Participant(String name) {
        this.name = name;
    }

    public void resetHand() {
        hand.clear();
    }

    public void addCard(Card card) {
        hand.addCard(card);
    }

    public int getHandValue() {
        return hand.getValue();
    }

    public boolean hasBlackjack() {
        return hand.hasBlackjack();
    }

    public Hand getHand() {
        return hand;
    }

    public String getName() {
        return name;
    }

    public String getHandDescription() {
        return hand.toString();
    }
}
