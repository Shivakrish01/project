/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package project;

import java.util.ArrayList;
/**
 *
 * @author haspinderkaur - Feb 08, 2025
 */
public class Project {

    public static void main(String[] args) {
        //Create a Go Fish game
        
       GoFishGame goFishGame = new GoFishGame("Go Fish Game");
       
       // Create players
        GoFishPlayer player1 = new GoFishPlayer("Player 1");
        GoFishPlayer player2 = new GoFishPlayer("Player 2");

        // Add players to the game
        ArrayList<Player> players = new ArrayList<>();
        players.add(player1);
        players.add(player2);
        goFishGame.setPlayers(players);

        // Start the game
        goFishGame.play();
    }
    
}
