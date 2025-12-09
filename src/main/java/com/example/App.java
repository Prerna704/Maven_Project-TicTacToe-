package com.example;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        char[][] board = new char[3][3];
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                board[i][j] = ' ';

        Scanner sc = new Scanner(System.in);
        char player = 'X';

        while (true) {
            printBoard(board);
            System.out.println("Player " + player + " turn. Enter row and column (0-2):");
            int row = sc.nextInt();
            int col = sc.nextInt();

            if (board[row][col] != ' ') {
                System.out.println("Cell already occupied! Try again.");
                continue;
            }

            board[row][col] = player;

            if (checkWin(board, player)) {
                printBoard(board);
                System.out.println("Player " + player + " wins!");
                break;
            }

            if (isFull(board)) {
                printBoard(board);
                System.out.println("It's a draw!");
                break;
            }

            player = (player == 'X') ? 'O' : 'X';
        }
        sc.close();
    }

    static void printBoard(char[][] board) {
        System.out.println("  0   1   2");
        for (int i = 0; i < 3; i++) {
            System.out.println(" ------------");
            System.out.print(i + "|");
            for (int j = 0; j < 3; j++) {
                System.out.print(" " + board[i][j] + " |");
            }
            System.out.println();
        }
        System.out.println(" ------------");
    }

    static boolean checkWin(char[][] board, char player) {
        for (int i = 0; i < 3; i++)
            if ((board[i][0]==player && board[i][1]==player && board[i][2]==player) ||
                (board[0][i]==player && board[1][i]==player && board[2][i]==player))
                return true;

        if ((board[0][0]==player && board[1][1]==player && board[2][2]==player) ||
            (board[0][2]==player && board[1][1]==player && board[2][0]==player))
            return true;

        return false;
    }

    static boolean isFull(char[][] board) {
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                if (board[i][j] == ' ')
                    return false;
        return true;
    }
}
