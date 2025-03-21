/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project;

/**
 *
 * @author haspinderkaur - Feb 08, 2025
 */
public class GoFishCard extends Card {
    private Rank rank;  // Use Rank enum
    private Suit suit;  // Use Suit enum


    public GoFishCard(Rank rank, Suit suit) {
        this.rank = rank;
        this.suit = suit;
    }

    public Rank getRank() {
        return rank;
    }

    public Suit getSuit() {
        return suit;
    }

    @Override
    public String toString() {
        return rank + " of " + suit;  // Automatically calls toString() of enums
    }

    
}
