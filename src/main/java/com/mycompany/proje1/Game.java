/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proje1;

import java.util.ArrayList;
import javax.swing.JOptionPane;

/**
 *
 * @author hp
 */
public class Game {
    // member variables

    private ArrayList<Player> players;
    private Board board;

    public Game() {

        // initObjects method call
        initObjects();
    }

    private void initObjects() {

        board = new Board();
        createPlayers();
        printPlayers();
    }

    private void createPlayers() {

        players = new ArrayList<Player>();

        for (int i = 0; i < 5; i++) {

            String name = JOptionPane.showInputDialog(null, "Enter player's name");
            Player player = new Player();
            player.setName(name);

            if (i == Constants.PLAYER_ONE) {
                player.setDiscColor(Constants.DARK);
            } else if (i == Constants.PLAYER_TWO) {
                player.setDiscColor(Constants.LIGHT);
                
            }else if(player.setBoard(Constants.PLAYER_ONE));


            Player.add(players);

        }
        return players;
    }


    private void printPlayers() {
        System.out.println("The game has the following players:");

        for (Player name : getPlayers()) {
            System.out.println("Player " + name.getName() + " is playing disc color " + name.getDiscColor());

        }
    }

    for (color game : getDiscColor()){
        System.out.println("Disc" + color.DARK() + "is disc color " + disc.getDiscColor());

    }

    /**
     * @return the players
     */
    public ArrayList<Player> getPlayers() {
        return players;
    }

    /**
     * @param players the players to set
     */
    public void setPlayers(ArrayList<Player> players) {
        this.players = players;
    }
    public void getName(ArrayList<name> name){
        this.name = names;
    }

    /**
     * @return the board
     */
    public Board getBoard() {
        return board;
    }

    public void Disc getDiscColor(){
        return disc;
    }

    public void Constants() {

        this.com Constants;
    }

    /**
     * @param board the board to set
     */
    public void setBoard(Board board) {
        this.board = board;
    }

}
