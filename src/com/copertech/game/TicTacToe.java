package com.copertech.game;

import com.copertech.exceptions.TicTacToeInvalidInputException;

import java.util.Arrays;

import static com.copertech.game.StringConstants.LINE_SEPARATOR;
import static com.copertech.game.StringConstants.SPACE;

public class TicTacToe {

    private char[][] grid = new char[][]{
            {'.','.','.'},
            {'.','.','.'},
            {'.','.','.'},
    };

    // cette méthode va nous permettre de transformer l'input de l'utilisateur (1-9) en coordonnées de la grille (ligne, colonne)
    public void processInput(Player player, int inputUser) throws TicTacToeInvalidInputException {
        var row = (inputUser-1)/3; // 1-3 => 0, 4-6 => 1, 7-9 => 2, nous permet de trouver la ligne
        var column = (inputUser-1)%3; // 1 => 0, 2 => 1, 3 => 2, 4 => 0, 5 => 1, 6 => 2, 7 => 0, 8 => 1, 9 => 2, nous permet de trouver la colonne

        if (grid[row][column] == '.'){
            if (player.equals(Player.FIRST)){
                grid[row][column]= 'X';
            } else if (player.equals(Player.SECOND)) {
                grid[row][column]='O';
            }
        } else {
            throw new TicTacToeInvalidInputException("La case est déjà occupée, veuillez saisir dans une autre");
        }
    }

    public boolean checkWin() {

        for (int i = 0; i < 3; i++) {
            var checkLine = grid[i][0] == grid[i][1] && grid[i][1] == grid[i][2] && grid[i][1] != '.';
            var checkColumn = grid[0][i] == grid[1][i] && grid[1][i] == grid[2][i] && grid[1][i] != '.';
            if (checkLine || checkColumn){
                return true;
            }
        }
        var checkDiagonal1 = grid[0][0] == grid[1][1] && grid[1][1] == grid[2][2] && grid[1][1] != '.';
        var ckeckDiagonal2 = grid[0][2] == grid[1][1] && grid[1][1] == grid[2][0] && grid[1][1] != '.';
        if (checkDiagonal1 || ckeckDiagonal2) {
            return true;
        }
        return false;
    }

    // cette méthode va nous permettre de vérifier si la partie est nulle, c'est à dire que toutes les cases sont remplies et qu'il n'y a pas de gagnant
    public boolean checkDraw(){
        for (char[] lines: grid){
            for (char cell: lines){
                if (cell=='.'){
                    return false;
                }
            }
        }
        return true;
    }

    @Override
    public String toString() {
        final var builder = new StringBuilder();
        builder.append("Grille du Morpion : ").append(LINE_SEPARATOR);
        for (char[] lines: grid){
            for (char cell: lines){
                builder.append(SPACE).append(cell).append(SPACE);
            }
            builder.append(LINE_SEPARATOR);
        }
        return builder.toString();
    }



}
