/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project;

import java.util.*;
/**
 *
 * @author haspinderkaur - Feb 08, 2025
 * modifiedBy Haspinder Kaur - Feb 09, 2025
 */
public class GoFishPlayer extends Player {
    protected ArrayList<Card> hand;
    private int score;  // Track the number of pairs collected

    public GoFishPlayer(String name) {
        super(name);
        hand = new ArrayList<>();
        score = 0;  // Initialize score to 0
    }

    public ArrayList<Card> getHand() {
        return hand;
    }

    public int getScore() {
        return score;
    }

    public void addCard(Card card) {
        hand.add(card);
    }

    public void removeCard(Card card) {
        hand.remove(card);
    }

    public List<Card> askForCards(Rank rank, GoFishPlayer opponent) {
        List<Card> takenCards = new ArrayList<>();
        for (Card card : new ArrayList<>(opponent.getHand())) {
            if (((GoFishCard) card).getRank() == rank) {
                takenCards.add(card);
                opponent.removeCard(card);
            }
        }
        return takenCards;
    }

    public boolean hasRank(Rank rank) {
        for (Card card : hand) {
            if (((GoFishCard) card).getRank() == rank) {
                return true;
            }
        }
        return false;
    }

    public boolean checkForPair() {
        Map<Rank, Integer> countMap = new HashMap<>();
        for (Card card : hand) {
            Rank rank = ((GoFishCard) card).getRank();
            countMap.put(rank, countMap.getOrDefault(rank, 0) + 1);
        }

        boolean found = false;
        for (Rank rank : countMap.keySet()) {
            if (countMap.get(rank) >= 2) {
                hand.removeIf(card -> ((GoFishCard) card).getRank() == rank);
                System.out.println(getName() + " collected a pair of " + rank);
                score++;  // Increase score when a pair is collected
                found = true;
                break;
            }
        }
        return found;
    }

    @Override
    public void play() {
        // Handled in Game
    }
}

    