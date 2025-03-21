/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project;
/**
 *
 * @author haspinderkaur 
 */
public class GoFishGame extends Game {
    private GroupOfCards deck; // The deck of cards for the game

    public GoFishGame(String name) {
        super(name);
        deck = new GroupOfCards(52);

        // creating cards using enums
        GoFishCard card1 = new GoFishCard(Rank.ACE, Suit.HEARTS);
        GoFishCard card2 = new GoFishCard(Rank.KING, Suit.CLUBS);

        // Add cards to the deck
        deck.getCards().add(card1);
        deck.getCards().add(card2);
    }

    @Override
    public void play() {
        // To be implemented
    }

    @Override
    public void declareWinner() {
        // To be implemented
    }
}
