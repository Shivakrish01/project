/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project;
/**
 *
 * @author haspinderkaur
 * @modifier: Haspinder Kaur - 08/04/2025
 */
import java.util.*;

public class GoFishGame extends Game {
    private GroupOfCards deck;
    private Scanner scanner;

    public GoFishGame(String name, Scanner scanner) {
        super(name);
        this.scanner = scanner;
        deck = new GroupOfCards(52);
        initializeDeck();
    }

    private void initializeDeck() {
        for (Suit suit : Suit.values()) {
            for (Rank rank : Rank.values()) {
                deck.getCards().add(new GoFishCard(rank, suit));
            }
        }
        deck.shuffle();
    }

    @Override
    public void play() {
        System.out.println("Starting " + getName());
        List<Player> players = getPlayers();

        // Deal 5 cards each
        for (Player player : players) {
            GoFishPlayer p = (GoFishPlayer) player;
            for (int i = 0; i < 5; i++) {
                p.addCard(deck.drawCard());
            }
        }

        int turn = 0;
        while (!deck.getCards().isEmpty()) {
            GoFishPlayer currentPlayer = (GoFishPlayer) players.get(turn % players.size());
            GoFishPlayer opponent = (GoFishPlayer) players.get((turn + 1) % players.size());

            System.out.println("\n" + currentPlayer.getName() + "'s turn:");

            if (currentPlayer.getHand().isEmpty()) {
                currentPlayer.addCard(deck.drawCard());
            }

            // System or Human's turn to ask for cards
            Rank askedRank;
            if (currentPlayer.getName().equals("System")) {
                // System automatically asks for a random rank from its hand
                askedRank = pickRandomRank(currentPlayer);
                System.out.println(currentPlayer.getName() + " (AI) asks: Do you have any " + askedRank + "s?");
            } else {
                // Human player asks for a rank (user input)
                askedRank = askPlayerForRank();
                System.out.println(currentPlayer.getName() + " asks: Do you have any " + askedRank + "s?");
            }

            // Check if the opponent has the requested rank
            if (opponent.hasRank(askedRank)) {
                List<Card> taken = currentPlayer.askForCards(askedRank, opponent);
                for (Card c : taken) {
                    currentPlayer.addCard(c);
                }
                System.out.println(opponent.getName() + " gave " + taken.size() + " card(s).");
            } else {
                System.out.println(opponent.getName() + " says: Go Fish!");
                Card drawn = deck.drawCard();
                if (drawn != null) {
                    System.out.println(currentPlayer.getName() + " drew a card.");
                    currentPlayer.addCard(drawn);
                }
            }

            currentPlayer.checkForPair();
            turn++;

            // Display scores after each round
            displayScores(players);
        }

        declareWinner();
    }

    @Override
    public void declareWinner() {
        System.out.println("\nGame Over!");
        GoFishPlayer winner = null;
        int highestScore = -1;

        // Find the player with the highest score
        for (Player player : getPlayers()) {
            GoFishPlayer p = (GoFishPlayer) player;
            System.out.println(p.getName() + " has " + p.getScore() + " pair(s).");
            if (p.getScore() > highestScore) {
                winner = p;
                highestScore = p.getScore();
            }
        }

        System.out.println("\nWinner is: " + winner.getName() + " with " + winner.getScore() + " pair(s)!");
    }

    private Rank pickRandomRank(GoFishPlayer player) {
        Random rand = new Random();
        GoFishCard randomCard = (GoFishCard) player.getHand().get(rand.nextInt(player.getHand().size()));
        return randomCard.getRank();
    }

    private Rank askPlayerForRank() {
        System.out.println("Choose a rank to ask for (ACE, KING, QUEEN, JACK, TEN, NINE, EIGHT, SEVEN, SIX, FIVE, FOUR, THREE, TWO):");
        String input = scanner.nextLine().toUpperCase().trim();

        try {
            return Rank.valueOf(input);
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid rank. Please choose again.");
            return askPlayerForRank();
        }
    }

    private void displayScores(List<Player> players) {
        System.out.println("\nCurrent Scores:");
        for (Player player : players) {
            GoFishPlayer p = (GoFishPlayer) player;
            System.out.println(p.getName() + ": " + p.getScore() + " pair(s)");
        }
    }
}