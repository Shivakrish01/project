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
public class GroupOfCards {
    private ArrayList<Card> cards;
    
    public GroupOfCards(int size) {
        cards = new ArrayList<>(size);
    }

    public ArrayList<Card> getCards() {
        return cards;
    }

    public void setCards(ArrayList<Card> newCards) {
        this.cards = newCards;
    }

    public void shuffle() {
        // To be implemented
    }
    
}
