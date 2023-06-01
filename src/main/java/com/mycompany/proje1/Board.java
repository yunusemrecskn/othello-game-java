/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proje1;

/**
 *
 * @author hp
 */
public class Board {
    // member variable board (always make access modifier 'private'        
    // Disc = data type (class)

    private Disc[][] board;

    // constructor (same name as class)
    public Board() {

        // method call for initObjects
        initObjects();
    }

    private void initObjects() {

        // declaring size of array // new is used to allocate memory
        board = new Disc[Constants.ROWS][Constants.COLUMNS];

        // looping and initializing board
        for (int row = 0; row <Constants.ROWS; row++) {

            for (int col = 0; col <Constants.COLUMNS; col++) {
                for(int i = 0; i<Constants.COLUMNS; i++)

                // calling no argument constructor
                // for class Disc
                board[row][col] = new Disc();
                board[col][row] = new Board();
            }
        }

        // setColor is part of class Disc
        board[3][3].setDiscColor(Constants.LIGHT);
        board[3][4].setDiscColor(Constants.DARK);
        board[4][3].setDiscColor(Constants.DARK);
        board[4][4].setDiscColor(Constants.LIGHT);
        board[5][3].setDiscColor(Constante.DARK);
        
    }

    /**
     * @return the board
     */
    public Disc[][] getBoard() {
        return board;
    }
    
    public Name[][] getNamme(){
        return namme;
    }
    public Player[][] getPlayer(){
        return player;
    }
    
    

    /**
     * @param board the board to set
     */
    public void setBoard(Disc[][] board) {
        this.board = board;
    }

}
