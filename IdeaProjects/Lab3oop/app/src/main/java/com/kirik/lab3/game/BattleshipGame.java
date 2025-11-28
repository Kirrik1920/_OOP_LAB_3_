package com.kirik.lab3.game;

import com.kirik.lab3.logging.GameLogger;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.logging.Logger;

public class BattleshipGame {

    public static final int BOARD_SIZE = 5;
    private static final int[] SHIP_SIZES = {3, 2, 2};

    private final Random random = new Random();
    private final Deque<Coordinate> computerTargets = new ArrayDeque<>();
    private final Logger logger = GameLogger.getLogger(BattleshipGame.class);

    private CellState[][] playerBoard;
    private CellState[][] computerBoard;
    private int playerShipCells;
    private int computerShipCells;
    private boolean gameOver;

    public BattleshipGame() {
        resetGame();
    }

    public void resetGame() {
        playerBoard = createEmptyBoard();
        computerBoard = createEmptyBoard();
        playerShipCells = placeShips(playerBoard);
        computerShipCells = placeShips(computerBoard);
        gameOver = false;
        rebuildComputerTargets();
        logger.info("Game reset with fresh boards.");
    }

    public ShotResult playerShoot(int row, int column) {
        if (!isInBounds(row, column)) {
            return new ShotResult(row, column, ShotResult.Type.DUPLICATE);
        }
        if (gameOver) {
            return new ShotResult(row, column, ShotResult.Type.DUPLICATE);
        }

        ShotResult result = handleShot(computerBoard, row, column, true);
        logShot("Player", row, column, result);

        if (!result.isDuplicate() && computerShipCells == 0) {
            gameOver = true;
        }
        return result;
    }

    public ShotResult computerShoot() {
        if (gameOver || computerTargets.isEmpty()) {
            return new ShotResult(-1, -1, ShotResult.Type.DUPLICATE);
        }

        Coordinate target = computerTargets.removeFirst();
        ShotResult result = handleShot(playerBoard, target.row, target.column, false);
        logShot("Computer", target.row, target.column, result);

        if (!result.isDuplicate() && playerShipCells == 0) {
            gameOver = true;
        }
        return result;
    }

    public boolean isPlayerWinner() {
        return computerShipCells == 0 && gameOver;
    }

    public boolean isComputerWinner() {
        return playerShipCells == 0 && gameOver;
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public CellState getPlayerCell(int row, int column) {
        return playerBoard[row][column];
    }

    public CellState getComputerCell(int row, int column) {
        return computerBoard[row][column];
    }

    private ShotResult handleShot(CellState[][] board, int row, int column, boolean playerAttacks) {
        CellState current = board[row][column];
        if (current == CellState.HIT || current == CellState.MISS) {
            return new ShotResult(row, column, ShotResult.Type.DUPLICATE);
        }

        if (current == CellState.SHIP) {
            board[row][column] = CellState.HIT;
            if (playerAttacks) {
                computerShipCells--;
            } else {
                playerShipCells--;
            }
            return new ShotResult(row, column, ShotResult.Type.HIT);
        }

        board[row][column] = CellState.MISS;
        return new ShotResult(row, column, ShotResult.Type.MISS);
    }

    private CellState[][] createEmptyBoard() {
        CellState[][] board = new CellState[BOARD_SIZE][BOARD_SIZE];
        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int column = 0; column < BOARD_SIZE; column++) {
                board[row][column] = CellState.WATER;
            }
        }
        return board;
    }

    private int placeShips(CellState[][] board) {
        int cells = 0;
        for (int size : SHIP_SIZES) {
            boolean placed = false;
            while (!placed) {
                boolean horizontal = random.nextBoolean();
                int row = random.nextInt(BOARD_SIZE - (horizontal ? 0 : size - 1));
                int column = random.nextInt(BOARD_SIZE - (horizontal ? size - 1 : 0));
                if (canPlace(board, row, column, size, horizontal)) {
                    for (int i = 0; i < size; i++) {
                        int r = row + (horizontal ? 0 : i);
                        int c = column + (horizontal ? i : 0);
                        board[r][c] = CellState.SHIP;
                    }
                    cells += size;
                    placed = true;
                }
            }
        }
        return cells;
    }

    private boolean canPlace(CellState[][] board, int row, int column, int size, boolean horizontal) {
        for (int i = 0; i < size; i++) {
            int r = row + (horizontal ? 0 : i);
            int c = column + (horizontal ? i : 0);
            if (!isInBounds(r, c) || board[r][c] != CellState.WATER) {
                return false;
            }
        }
        return true;
    }

    private boolean isInBounds(int row, int column) {
        return row >= 0 && row < BOARD_SIZE && column >= 0 && column < BOARD_SIZE;
    }

    private void rebuildComputerTargets() {
        List<Coordinate> coordinates = new ArrayList<>();
        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int column = 0; column < BOARD_SIZE; column++) {
                coordinates.add(new Coordinate(row, column));
            }
        }
        Collections.shuffle(coordinates, random);
        computerTargets.clear();
        computerTargets.addAll(coordinates);
    }

    private void logShot(String player, int row, int column, ShotResult result) {
        logger.info(String.format(Locale.US, "%s shot (%d,%d) -> %s",
                player, row, column, result.getType()));
    }

    private static final class Coordinate {
        private final int row;
        private final int column;

        Coordinate(int row, int column) {
            this.row = row;
            this.column = column;
        }
    }
}


