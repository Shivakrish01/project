/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project;

import java.util.ArrayList;
/**
 *
 * @author haspinderkaur - Feb 08, 2025
 */
public class GoFishPlayer extends Player {
    private ArrayList<Card> hand; // Player's current hand of cards

    public GoFishPlayer(String name) {
        super(name);
        hand = new ArrayList<>();
    }

    public ArrayList<Card> getHand() {
        return hand;
    }

    public void addCard(Card card) {
        hand.add(card);
    }

    public void removeCard(Card card) {
        hand.remove(card);
    }


    @Override
    public void play() {
        // Logic for playing a turn (for example, asking another player for a rank)
        // This will be implemented in GoFishGame, but can be extended here as needed.
    }
    
}
