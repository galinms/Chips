package org.example.game.chip.connection;

import org.example.game.chip.LogicChip;
import org.example.game.field.pouch.PointPosition;

public class LogicConnection extends Connection {

    public Mode mode;

    public LogicConnection(PointPosition pointPosition) {
        super(pointPosition, PointPosition.center);
    }

    public LogicConnection(LogicConnection connection) {
        super(connection);
    }

    public LogicChip chip;

    public void setChip(LogicChip chip) {
        if (this.chip != null) return;
        this.chip = chip;
    }

    @Override
    public String toString() {
        return "LogicConnection{" +
                "pointPosition1=" + pointPosition1 +
                ", pointPosition2=" + pointPosition2 +
                ", mode=" + mode +
                '}';
    }

    public enum Mode {
        input, output
    }

}
