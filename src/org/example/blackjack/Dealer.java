package org.example.blackjack;

public class Dealer extends Participant {
    public Dealer(String name) {
        super(name);
    }

    public boolean shouldHit() {
        return getHandValue() < 17;
    }

    public String getVisibleCardDescription() {
        if (getHand().getCards().isEmpty()) {
            return "Aucune carte";
        }
        return getHand().getCards().get(0).toString();
    }
}
