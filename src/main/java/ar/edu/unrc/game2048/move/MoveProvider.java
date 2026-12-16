package ar.edu.unrc.game2048.move;

import ar.edu.unrc.game2048.model.Direction;
import java.util.EnumMap;
import java.util.Map;

public class MoveProvider {

    private static final boolean BY_COLUMN = true;
    private static final boolean BY_ROW = false;
    private static final boolean REVERSED = true;
    private static final boolean NORMAL = false;

    private static final Map<Direction, Move> providers = new EnumMap<>(Direction.class);

    static {
        providers.put(Direction.UP, new Move(BY_COLUMN, NORMAL));
        providers.put(Direction.DOWN, new Move(BY_COLUMN, REVERSED));
        providers.put(Direction.LEFT, new Move(BY_ROW, NORMAL));
        providers.put(Direction.RIGHT, new Move(BY_ROW, REVERSED));
    }

    public static Move provide(Direction direction) {
        return providers.get(direction);
    }
}
