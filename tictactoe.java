/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package javaapplication21;
import java.util.*;
/**
 *
 * @author RAJA KANNAN
 */
public class tictactoe {
    private static char[][] board;
    private static int n;
    private static char currentPlayer;
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n:");
        n = sc.nextInt();
        board = new char[n][n];
        initializeBoard();
        
        currentPlayer = 'X';
        int moves = 0;
        boolean gamewon = false;
        
        while(moves < n*n && !gamewon){
            printboard();
            System.out.print("Enter row col: ");
            int row = sc.nextInt();
            int col = sc.nextInt();
            
            if(isValidMove(row, col)){
                board[row][col] = currentPlayer;
                moves++;
                if(checkWin(row, col)){
                 gamewon = true;
                 printboard();
                 System.out.println("winner "+currentPlayer);
                }
                else{
                currentPlayer = (currentPlayer == 'X')? '0': 'X';
                }
            }else{
                System.out.println("Invalid move, try again");
            }
        }
        
        if(!gamewon){
            printboard();
            System.out.println("game is draw");
        }
        sc.close();
        
    }
    private static boolean isValidMove(int row, int col){
        return row >=0 && row < n && col >=0 && col < n;
    }
    private static void printboard(){
        for(int i = 0; i<n; i++){
            for(int j = 0; j<n ; j++){
                System.out.print(board[i][j]);
            }
            System.out.println("");
        }
    }
    
    private static void initializeBoard(){
            for(int i=0; i<n; i++){
                for(int j=0; j<n; j++){
                    board[i][j] = '-';
                }
            }
        } 
    
    private static boolean checkWin(int row, int col){
        return checkRow(row) || checkCol(col) || checkDiag();
    }
    
    private boolean checkRow(int row){
        for(int col = 0; col < n; col++){
            if(board[row][col] != currentPlayer) return false;
        }
        return true;
    }
    
    private boolean checkCol(int col){
        for(int row = 0; row < n; row++){
            if(board[row][col] != currentPlayer) return false;
        }
        return true;
    }
    
    private boolean checkDiag(){
        boolean diag1 = true, diag2 = true;
        
        for(int i=0; i<n; i++){
            if(board[i][j] != currentPlayer) diag1 = false;
        }
        
        for(int i=0; i<n; i++){
            if(board[i][n-i-1] != currentPlayer) diag2 = false;
        }
        return diag1 || diag2;
        
    }
    
}
