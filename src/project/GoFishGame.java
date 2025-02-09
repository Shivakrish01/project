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
