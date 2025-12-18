package org.example.game.chip.connection;

import org.example.game.chip.Chip;
import org.example.game.chip.LogicChip;
import org.example.game.field.pouch.EnergyPoint;
import org.example.game.field.pouch.PointPosition;

import java.util.*;

public class LogicConnection extends Connection {

    public LogicConnection(PointPosition pointPosition) {
        super(pointPosition, PointPosition.center);
    }

    public LogicConnection(LogicConnection connection) {
        super(connection);
    }

    private LogicChip chip;

    public void setChip(LogicChip chip) {
        if (this.chip != null) return;
        this.chip = chip;
    }

    @Override
    public Set<Chip> update(EnergyPoint point) {
        if (isActive) return new HashSet<>();
        isActive = true;
        Chip chip = this.chip.update();
        if (chip == null) return new HashSet<>();
        return Set.of(chip);
    }

    public Set<Chip> update() {
        return point1.update();
    }

    @Override
    public String toString() {
        return "LogicConnection{" +
                "pointPosition1=" + pointPosition1 +
                ", pointPosition2=" + pointPosition2 +
                ", hash=" + hashCode() +
                '}';
    }
}
