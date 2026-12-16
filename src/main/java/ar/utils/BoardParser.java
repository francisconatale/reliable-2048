package ar.utils;

import java.util.Arrays;

import ar.edu.unrc.game2048.model.Board;
import ar.edu.unrc.game2048.model.Cell;

public class BoardParser {
    public static Board parse(String[] boardToParse) {
        if (boardToParse == null || boardToParse.length == 0) {
            throw new IllegalArgumentException("Board elements cannot be null or empty");
        }
        String[] cleaned = Arrays.stream(boardToParse)
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .toArray(String[]::new);
        if (cleaned.length == 0) {
            throw new IllegalArgumentException("Board elements cannot be empty");
        }
        int totalCells = cleaned.length;
        int size = (int) Math.round(Math.sqrt(totalCells));
        if (size * size != totalCells || size <= 0) {
            throw new IllegalArgumentException(
                "Board elements count must be a positive perfect square. Got " + totalCells + " cells."
            );
        }
        Board board = new Board(size);

        for (int i = 0; i < cleaned.length; i++) {
            int row = i / size;
            int col = i % size;

            int value = Integer.parseInt(cleaned[i]);
            Cell cell = (value == 0) ? Cell.EMPTY : new Cell(value);

            board.setCell(row, col, cell);
        }

        return board;
    }
}
