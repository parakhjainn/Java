import java.util.*;

enum Symbol {
    X,
    O,
    E
}

class Player {
    private String name;
    private Symbol symbol;

    public Player(String name, Symbol symbol) {
        this.name = name;
        this.symbol = symbol;
    }

    public String getName() {
        return name;
    }

    public Symbol getSymbol() {
        return symbol;
    }
}

class Board {
    private int size;
    private Symbol grid[][];
    private int moves;
    private int maxMoves;

    public Board(int size) {
        this.size = size;
        maxMoves = size * size;
        moves = 0;
        grid = new Symbol[size][size];

        for(Symbol[] s : grid) {
            Arrays.fill(s, Symbol.E);
        }
    }

    public synchronized void playMove(int row, int col, Symbol symbol) {
        if(row < 0 || col < 0 || row >= size || col >= size || grid[row][col] != Symbol.E) {
            throw new IllegalArgumentException("Invalid move");
        }
        grid[row][col] = symbol;
        moves++;
    }

    public synchronized boolean isWinner() {
        System.out.println("Checking for winner...");

        // row check
        for(int row = 0; row < size; row++) {
            boolean match = true;
            for(int col = 1; col < size; col++) {
                if(grid[row][col] == Symbol.E || grid[row][col - 1] != grid[row][col]) {
                    match = false;
                    break;
                }
            }
            if(match) return true;
        }

        // col check
        for(int col = 0; col < size; col++) {
            boolean match = true;
            for(int row = 1; row < size; row++) {
                if(grid[row][col] == Symbol.E || grid[row - 1][col] != grid[row][col]) {
                    match = false;
                    break;
                }
            }
            if(match) return true;
        }

        // left diagonal check
        int row = 1, col = 1;
        boolean match = true;
        while(row < size && col < size) {
            if(grid[row][col] == Symbol.E || grid[row - 1][col - 1] != grid[row][col]) {
                match = false;
                break;
            }
            row++;
            col++;
        }
        if(match) return true;


        // right diagonal check
        row = 1;
        col = size - 2;
        match = true;
        while(row < size && col >= 0) {
            if(grid[row][col] == Symbol.E || grid[row - 1][col + 1] != grid[row][col]) {
                match = false;
                break;
            }
            row++;
            col--;
        }

        return match;
    }

    public boolean isGameOver() {
        return moves == maxMoves;
    }

    public void printBoard() {
        for(int row = 0; row < size; row++) {
            for(int col = 0; col < size; col++) {
                if(grid[row][col] == Symbol.E) {
                    System.out.print("_ ");
                } else {
                    System.out.print(grid[row][col] + " ");
                }
            }
            System.out.println(" ");
        }
    }

}

class Game {
    private Board board;
    private List<Player> playerList;
    private int currentPlayerIdx;

    public Game(int size, List<Player> playerList) {
        board = new Board(size);
        this.playerList = playerList;
        currentPlayerIdx = 0;
    }

    public void playGame() {
        System.out.println("Game started");
        Scanner scanner = new Scanner(System.in);

        while (true && !board.isGameOver()) {
            Player currentPlayer = playerList.get(currentPlayerIdx);
            System.out.println(currentPlayer.getName() + "'s turn (" + currentPlayer.getSymbol() + ")");

            int row, col;
            System.out.print("Enter row (0-based): ");
            row = scanner.nextInt();
            System.out.print("Enter col (0-based): ");
            col = scanner.nextInt();

            try {
                board.playMove(row, col, currentPlayer.getSymbol());
            } catch (Exception e) {
                System.out.println("Invalid move, try again.");
                continue; // don't change player
            }

            board.printBoard();

            if(board.isWinner()) {
                System.out.println(currentPlayer.getName() + " won");
                return;
            }

            currentPlayerIdx = (currentPlayerIdx + 1) % playerList.size();
        }

        System.out.println("Game over! It's a draw.");
    }
}


public class TicTacToeDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter board size: ");
        int size = scanner.nextInt();
        scanner.nextLine(); // consume newline

        System.out.print("Enter player 1 name: ");
        String player1Name = scanner.nextLine();
        Player player1 = new Player(player1Name, Symbol.X);

        System.out.print("Enter player 2 name: ");
        String player2Name = scanner.nextLine();
        Player player2 = new Player(player2Name, Symbol.O);

        List<Player> players = new ArrayList<>();
        players.add(player1);
        players.add(player2);

        Game game = new Game(size, players);
        game.playGame();
    }
}