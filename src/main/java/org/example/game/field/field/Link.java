package org.example.game.field.field;

import org.example.game.chip.LogicChip;
import org.example.game.chip.connection.Connection;
import org.example.game.chip.connection.LogicConnection;
import org.example.game.field.pouch.EnergyPoint;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Link {

    private final List<Connection> connections = new ArrayList<>();
    private final List<EnergyPoint> inputs = new ArrayList<>();
    private final List<EnergyPoint> outputs = new ArrayList<>();

    public Link(EnergyPoint point, List<Link> links) {
        add(point);
        System.out.println(chips);
        for (LogicChip lc : chips) if (lc.output.link == null) links.add(new Link(lc.output.point1, links));
    }

    private final Set<LogicChip> chips = new HashSet<>();

    private void add(EnergyPoint point) {
        if (point.link != null) {
            System.out.println(1245425346);
            return;
        }
        if (point.getMode() == EnergyPoint.Mode.alwaysEnable) addInput(point);
        else addOutput(point);

        for (Connection connection : point.getConnections()) {
            if (connection.link != null) continue;
            connection.link = this;
            connections.add(connection);
            if (connection instanceof LogicConnection lc) {
                if (lc.mode == LogicConnection.Mode.output) {
//                    outputs.remove(lc.point1);
                    addInput(lc.point1);
                }
                else {
                    addOutput(lc.point1);
                    chips.add(lc.chip);
                }
                continue;
            }
            add(connection.getOtherPoint(point));
        }

    }

    private boolean isUpdated = false;

    public void update() {
        if (isUpdated) return;
        isUpdated = true;
        System.out.println(this);
        boolean isActive = inputs.stream().anyMatch(e -> {
            for (Connection c : e.getConnections()) if (c instanceof LogicConnection lc && lc.mode == LogicConnection.Mode.output) {
                System.out.println("LUL(1): " + lc);
                lc.chip.updatee();
                break;
            }
            return e.getMode() == EnergyPoint.Mode.enable || e.getMode() == EnergyPoint.Mode.alwaysEnable;
        });
        System.out.println("UP(0): " + isActive);
        for (EnergyPoint point : outputs) if (point.getMode() != EnergyPoint.Mode.alwaysEnable) point.setMode(EnergyPoint.Mode.getMode(isActive));
        for (Connection connection : connections) connection.isActive = isActive;

        for (EnergyPoint point : outputs) for (Connection connection : point.getConnections()) if (connection instanceof LogicConnection lc) {
            lc.chip.update();
            break;
        }

    }

    private void addInput(EnergyPoint point) {
        inputs.add(point);
        point.link = this;
    }

    private void addOutput(EnergyPoint point) {
        outputs.add(point);
        point.link = this;
    }

    @Override
    public String toString() {
        return "\ni: " + inputs + "\no: " + outputs + "\nc: " + connections + "\n";
    }
}
