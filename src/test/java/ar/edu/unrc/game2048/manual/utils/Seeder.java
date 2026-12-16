package ar.edu.unrc.game2048.manual.utils;

import ar.edu.unrc.game2048.model.Board;
import ar.edu.unrc.game2048.model.Cell;
import ar.edu.unrc.game2048.model.Position;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;
import java.util.Set;

public class Seeder {

    private static final List<Position> NEIGHBOR_OFFSETS =
        Arrays.asList(new Position(0, 1), new Position(1, 0), new Position(-1, 0), new Position(0, -1));
    private static final List<Integer> POSSIBLE_VALUES =
        Arrays.asList(2, 4, 8, 16, 32, 64, 128, 256, 512, 1024);

    private final Random random = new Random(42L);

    public void fillAsLosingBoard(Board board) {
        int size = board.getSize();
        for (int row = 0; row < size; row++) {
            for (int column = 0; column < size; column++) {
                Position position = new Position(row, column);
                List<Integer> neighborValues = neighborValues(position, board);
                board.setCell(row, column, new Cell(valueNotUsedByNeighbors(neighborValues)));
            }
        }
    }

    public void fillWithRandomTiles(Board board, int tileCount) {
        Set<Position> positionsToFill = new LinkedHashSet<>();
        while (positionsToFill.size() < tileCount) {
            int row = random.nextInt(board.getSize());
            int column = random.nextInt(board.getSize());
            positionsToFill.add(new Position(row, column));
        }
        for (Position position : positionsToFill) {
            board.setCell(position.row, position.col, new Cell(randomPossibleValue()));
        }
    }

    private int randomPossibleValue() {
        return POSSIBLE_VALUES.get(random.nextInt(POSSIBLE_VALUES.size()));
    }

    private List<Integer> neighborValues(Position position, Board board) {
        List<Integer> values = new LinkedList<>();
        for (Position offset : NEIGHBOR_OFFSETS) {
            int row = position.row + offset.row;
            int column = position.col + offset.col;
            if (isInsideBoard(row, column, board.getSize())) {
                values.add(board.getCell(row, column).getValue());
            }
        }
        return values;
    }

    private boolean isInsideBoard(int row, int column, int size) {
        return row >= 0 && row < size && column >= 0 && column < size;
    }

    private int valueNotUsedByNeighbors(List<Integer> neighborValues) {
        List<Integer> availableValues = new LinkedList<>(POSSIBLE_VALUES);
        for (Integer value : neighborValues) {
            availableValues.remove(value);
        }
        return availableValues.get(random.nextInt(availableValues.size()));
    }
}
