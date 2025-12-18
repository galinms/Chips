package org.example.game.chip;

import org.example.game.chip.connection.Connection;
import org.example.game.chip.connection.LogicConnection;

public final class Factory {

    private Factory() {}

    public static Connection copyConnection(Connection connection) {
        if (connection instanceof LogicConnection lc) return new LogicConnection(lc);
        return new Connection(connection);
    }

    public static Chip copyChip(Chip chip) {
        if (chip instanceof LogicChip lc) return new LogicChip(lc);
        return new Chip(chip);
    }

}
