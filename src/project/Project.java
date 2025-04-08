/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package project;

import java.util.*;
/**
 *
 * @author haspinderkaur - Feb 08, 2025
 * @modifier: Haspinder Kaur
 */
public class Project {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GoFishGame goFishGame = new GoFishGame("Go Fish Game", scanner);

        ArrayList<Player> players = new ArrayList<>();

        System.out.println("\nPlayer 1");
        String username1 = Authentication.loginOrRegister(scanner);
        players.add(new GoFishPlayer(username1));

        System.out.print("Do you want to add another player? (yes/no): ");
        String response = scanner.nextLine().trim().toLowerCase();

        if (response.equals("yes")) {
            System.out.println("\nPlayer 2");
            String username2 = Authentication.loginOrRegister(scanner);
            players.add(new GoFishPlayer(username2));
        } else {
            players.add(new GoFishPlayer("System"));
            System.out.println("A system player has been added to play against you.");
        }

        goFishGame.setPlayers(players);
        goFishGame.play();
    }
}