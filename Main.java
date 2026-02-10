package tictactoe;

import java.util.*;

public class Main {
    static final char EMPTY = ' ';
    static char[][] board = new char[3][3];
    static Scanner scanner = new Scanner(System.in);
    static Random random = new Random();


    static final int[][][] WIN_LINES = {
            {{0, 0}, {0, 1}, {0, 2}},
            {{1, 0}, {1, 1}, {1, 2}},
            {{2, 0}, {2, 1}, {2, 2}},
            {{0, 0}, {1, 0}, {2, 0}},
            {{0, 1}, {1, 1}, {2, 1}},
            {{0, 2}, {1, 2}, {2, 2}},
            {{0, 0}, {1, 1}, {2, 2}},
            {{0, 2}, {1, 1}, {2, 0}}
    };

    public static void main(String[] args) {

        while (true) {
            System.out.print("Input command: ");
            String[] command = scanner.nextLine().split(" ");

            if (command[0].equals("exit")) {
                break;
            }

            if (!validParameters(command)) {
                System.out.println("Bad parameters!");
                continue;
            }

            initBoard();
            printBoard();

            String player1 = command[1];
            String player2 = command[2];
            char currentSymbol = 'X';

            while (true) {
                makeMove(player1, currentSymbol);
                printBoard();

                if (gameOver()) break;

                currentSymbol = 'O';

                makeMove(player2, currentSymbol);
                printBoard();

                if (gameOver()) break;

                currentSymbol = 'X';
            }
        }
    }

    // to check the parameters

    static boolean validParameters(String[] command) {
        if (command.length != 3 || !command[0].equals("start")) {
            return false;
        }
        return isPlayer(command[1]) && isPlayer(command[2]);
    }

    static boolean isPlayer(String s) {
        return s.equals("user") || s.equals("easy") || s.equals("medium");
    }

    static void initBoard() {
        for (int i = 0; i < 3; i++) {
            Arrays.fill(board[i], EMPTY);
        }
    }

    static void makeMove(String player, char symbol) {
        switch (player) {
            case "user":
                userMove(symbol);
                break;
            case "easy":
                System.out.println("Making move level \"easy\"");
                randomMove(symbol);
                break;
            case "medium":
                mediumMove(symbol);
                break;
        }
    }

    // user move

    static void userMove(char symbol) {
        while (true) {
            System.out.print("Enter the coordinates: ");
            String input = scanner.nextLine();
            String[] parts = input.split(" ");

            if (parts.length != 2) {
                System.out.println("You should enter numbers!");
                continue;
            }

            try {
                int x = Integer.parseInt(parts[0]) - 1;
                int y = Integer.parseInt(parts[1]) - 1;

                if (x < 0 || x > 2 || y < 0 || y > 2) {
                    System.out.println("Coordinates should be from 1 to 3!");
                    continue;
                }

                if (board[x][y] != EMPTY) {
                    System.out.println("This cell is occupied! Choose another one!");
                    continue;
                }

                board[x][y] = symbol;
                break;

            } catch (NumberFormatException e) {
                System.out.println("You should enter numbers!");
            }
        }
    }

    // medium move

    static void mediumMove(char symbol) {
        System.out.println("Making move level \"medium\"");
        char opponent = symbol == 'X' ? 'O' : 'X';

        int[] win = findWinningMove(symbol);
        if (win != null) {
            board[win[0]][win[1]] = symbol;
            return;
        }

        int[] block = findWinningMove(opponent);
        if (block != null) {
            board[block[0]][block[1]] = symbol;
            return;
        }

        randomMove(symbol);
    }

    static int[] findWinningMove(char symbol) {
        for (int[][] line : WIN_LINES) {
            int countSymbol = 0;
            int countEmpty = 0;
            int[] emptyCell = null;

            for (int[] cell : line) {
                char value = board[cell[0]][cell[1]];
                if (value == symbol) countSymbol++;
                if (value == EMPTY) {
                    countEmpty++;
                    emptyCell = cell;
                }
            }

            if (countSymbol == 2 && countEmpty == 1) {
                return emptyCell;
            }
        }
        return null;
    }

    // to move random

    static void randomMove(char symbol) {
        List<int[]> emptyCells = new ArrayList<>();

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == EMPTY) {
                    emptyCells.add(new int[]{i, j});
                }
            }
        }

        int[] move = emptyCells.get(random.nextInt(emptyCells.size()));
        board[move[0]][move[1]] = symbol;
    }

    // state of the game

    static boolean gameOver() {
        if (checkWin('X')) {
            System.out.println("X wins");
            return true;
        }
        if (checkWin('O')) {
            System.out.println("O wins");
            return true;
        }
        if (isDraw()) {
            System.out.println("Draw");
            return true;
        }
        return false;
    }

    static boolean checkWin(char symbol) {
        for (int[][] line : WIN_LINES) {
            if (board[line[0][0]][line[0][1]] == symbol &&
                    board[line[1][0]][line[1][1]] == symbol &&
                    board[line[2][0]][line[2][1]] == symbol) {
                return true;
            }
        }
        return false;
    }

    static boolean isDraw() {
        for (char[] row : board) {
            for (char c : row) {
                if (c == EMPTY) return false;
            }
        }
        return true;
    }

    // to print the board

    static void printBoard() {
        System.out.println("---------");
        for (char[] row : board) {
            System.out.print("| ");
            for (char c : row) {
                System.out.print(c + " ");
            }
            System.out.println("|");
        }
        System.out.println("---------");
    }

}