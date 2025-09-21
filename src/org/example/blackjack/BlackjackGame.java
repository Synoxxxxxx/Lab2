package org.example.blackjack;

import java.util.Locale;
import java.util.Scanner;

public class BlackjackGame {
    private final Scanner scanner;
    private Deck deck;
    private final Player player;
    private final Dealer dealer;

    public BlackjackGame(String playerName, int startingBalance) {
        this.scanner = new Scanner(System.in);
        this.deck = new Deck();
        this.player = new Player(playerName, startingBalance);
        this.dealer = new Dealer("Croupier IA");
    }

    public void play() {
        System.out.println("Bienvenue à la table de Blackjack !");
        while (player.getBalance() > 0) {
            System.out.println("\nSolde actuel : " + player.getBalance() + " crédits");
            int bet = askForBet();
            if (bet == 0) {
                System.out.println("Merci d'avoir joué ! À bientôt.");
                return;
            }

            if (deck.remainingCards() < 15) {
                System.out.println("Le sabot est reshuffle pour continuer la partie.");
                deck = new Deck();
            }

            playRound(bet);
        }
        System.out.println("Vous n'avez plus de crédits. La session est terminée.");
    }

    private int askForBet() {
        while (true) {
            System.out.print("Entrez votre mise (0 pour quitter) : ");
            String input = scanner.nextLine().trim();
            try {
                int bet = Integer.parseInt(input);
                if (bet < 0) {
                    System.out.println("La mise doit être positive.");
                } else if (bet > player.getBalance()) {
                    System.out.println("Vous ne pouvez pas miser plus que votre solde.");
                } else {
                    return bet;
                }
            } catch (NumberFormatException e) {
                System.out.println("Veuillez entrer un nombre valide.");
            }
        }
    }

    private void playRound(int bet) {
        player.resetHand();
        dealer.resetHand();

        player.placeBet(bet);

        player.addCard(deck.drawCard());
        dealer.addCard(deck.drawCard());
        player.addCard(deck.drawCard());
        dealer.addCard(deck.drawCard());

        System.out.println("\nVos cartes : " + player.getHandDescription() +
                " (" + player.getHandValue() + ")");
        System.out.println("Carte visible du croupier : " + dealer.getVisibleCardDescription());

        if (player.hasBlackjack()) {
            if (dealer.hasBlackjack()) {
                System.out.println("Blackjack pour tout le monde ! La manche est nulle.");
                player.push(bet);
            } else {
                System.out.println("Blackjack ! Vous gagnez 1,5x votre mise.");
                player.blackjackWin(bet);
            }
            return;
        }

        if (playerTurn()) {
            if (dealerTurn()) {
                settleRound(bet);
            } else {
                System.out.println("Le croupier a dépassé 21. Vous remportez la manche !");
                player.win(bet);
            }
        } else {
            System.out.println("Vous avez dépassé 21. Le croupier gagne la manche.");
        }
    }

    private boolean playerTurn() {
        while (player.getHandValue() < 21) {
            System.out.print("Souhaitez-vous tirer une carte (T) ou rester (R) ? ");
            String choice = scanner.nextLine().trim().toLowerCase(Locale.ROOT);
            if (choice.startsWith("t")) {
                Card drawn = deck.drawCard();
                player.addCard(drawn);
                System.out.println("Vous tirez : " + drawn + ". Votre main : " +
                        player.getHandDescription() + " (" + player.getHandValue() + ")");
            } else if (choice.startsWith("r")) {
                return true;
            } else {
                System.out.println("Réponse non reconnue. Tapez 'T' pour tirer ou 'R' pour rester.");
            }
        }
        return player.getHandValue() <= 21;
    }

    private boolean dealerTurn() {
        System.out.println("Main du croupier : " + dealer.getHandDescription() +
                " (" + dealer.getHandValue() + ")");
        while (dealer.shouldHit()) {
            Card drawn = deck.drawCard();
            dealer.addCard(drawn);
            System.out.println("Le croupier tire : " + drawn +
                    ". Total : " + dealer.getHandValue());
        }
        return dealer.getHandValue() <= 21;
    }

    private void settleRound(int bet) {
        int playerValue = player.getHandValue();
        int dealerValue = dealer.getHandValue();
        System.out.println("\nRésultat : Joueur " + playerValue + " vs Croupier " + dealerValue);
        if (playerValue > dealerValue) {
            System.out.println("Vous gagnez la manche !");
            player.win(bet);
        } else if (playerValue < dealerValue) {
            System.out.println("Le croupier gagne la manche.");
        } else {
            System.out.println("Égalité, votre mise est restituée.");
            player.push(bet);
        }
    }
}
