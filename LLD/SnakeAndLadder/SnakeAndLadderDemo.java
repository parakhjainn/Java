import java.util.*;

class Snake {
    private int head;
    private int tail;

    public Snake(int head, int tail) {
        this.head = head;
        this.tail = tail;
    }

    public int getHead() {
        return head;
    }

    public int getTail() {
        return tail;
    }
}

class Ladder {
    private int bottom;
    private int top;

    public Ladder(int bottom, int top) {
        this.bottom = bottom;
        this.top = top;
    }

    public int getBottom() {
        return bottom;
    }

    public int getTop() {
        return top;
    }
}

class Dice {
    private int size;

    public Dice(int size) {
        this.size = size;
    }

    public int roll() {
        return (int) (Math.random() * (size) + 1);
    }
}

class Player {
    private String name;
    private int position;

    public Player(String name, int position) {
        this.name = name;
        this.position = position; // default
    }

    public int getPosition() {
        return position;
    }

    public String getName() {
        return name;
    }

    public void setPosition(int position) {
        this.position = position;
    }
}

class Board {
    private int size;
    private HashMap<Integer, Integer> snakeMap;
    private HashMap<Integer, Integer> ladderMap;

    public Board(int size, List<Snake> snakeList, List<Ladder> ladderList) {
        this.size = size;
        this.snakeMap = new HashMap<>();
        this.ladderMap = new HashMap<>();

        for(Snake snake : snakeList) {
            snakeMap.put(snake.getHead(), snake.getTail());

        }
        for(Ladder ladder : ladderList) {
            ladderMap.put(ladder.getBottom(), ladder.getTop());
        }
    }

    public int getSize() {
        return size;
    }

    public int makeMove(int initialPosition, int moveBy) {
        int newPosition = initialPosition + moveBy;

        // case 1 : out of bounds
        if(newPosition > size) return initialPosition;

        // case 2 : hitting a snake
        if(snakeMap.containsKey(newPosition)) {
            return snakeMap.get(newPosition);
        }

        // case 3 : hitting a ladder
        if(ladderMap.containsKey(newPosition)) {
            return ladderMap.get(newPosition);
        }

        return newPosition;
    }
}

class Game {
    private List<Player> playerList;
    private int currentPlayerIdx;
    private Board board;
    private Dice dice;

    public Game(Board board, Dice dice, List<Player> playerList, int currentPlayerIdx) {
        this.board = board;
        this.dice = dice;
        this.playerList = playerList;
        this.currentPlayerIdx = currentPlayerIdx;
    }

    public void playGame() {
        System.out.println("Game started");

        while (true) {
            Player currentPlayer = playerList.get(currentPlayerIdx);

            int initialPosition = currentPlayer.getPosition();
            int moveBy = dice.roll();
            int newPosition = board.makeMove(initialPosition, moveBy);

            System.out.println(currentPlayer.getName() + " made a move to " + newPosition);

            currentPlayer.setPosition(newPosition);

            if(currentPlayer.getPosition() == board.getSize()) {
                System.out.println(currentPlayer.getName() + " won");
                break;
            }

            currentPlayerIdx = (currentPlayerIdx + 1) % playerList.size();
        }
    }
}

public class SnakeAndLadderDemo {
    public static void main(String[] args) {
        List<Player> playerList = new ArrayList<>();
        playerList.add(new Player("ronaldo", 0));
        playerList.add(new Player("messi", 0));

        List<Snake> snakeList = new ArrayList<>();
        snakeList.add(new Snake(55, 40));
        snakeList.add(new Snake(99, 30));
        snakeList.add(new Snake(70, 35));

        List<Ladder> ladderList = new ArrayList<>();
        ladderList.add(new Ladder(10, 60));
        ladderList.add(new Ladder(2, 85));
        ladderList.add(new Ladder(10, 80));

        Dice dice = new Dice(6);
        Board board = new Board(100, snakeList, ladderList);
        Game game = new Game(board, dice, playerList, 0);

        game.playGame();

    }
}