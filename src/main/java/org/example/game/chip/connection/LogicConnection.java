package org.example.game.chip.connection;

import org.example.game.chip.Chip;
import org.example.game.chip.LogicChip;
import org.example.game.field.pouch.EnergyPoint;
import org.example.game.field.pouch.PointPosition;

import java.util.*;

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
    public Set<Chip> update(EnergyPoint point) {
        if (isActive) return new HashSet<>();
        isActive = true;
        Chip chip = this.chip.update2();
        if (chip == null || ((LogicChip) chip).isForcedUpdate()) return new HashSet<>();
        return Set.of(chip);
    }

    public Set<Chip> update() {
        this.isActive = true;
        return point1.update();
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
