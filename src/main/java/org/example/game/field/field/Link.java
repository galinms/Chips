package org.example.game.field.field;

import org.example.Main;
import org.example.game.chip.LogicChip;
import org.example.game.chip.connection.Connection;
import org.example.game.chip.connection.LogicConnection;
import org.example.game.field.pouch.EnergyPoint;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Link {

    private final Set<EnergyPoint> inputs = new HashSet<>();
    private final Set<EnergyPoint> outputs = new HashSet<>();

    public Link(EnergyPoint point, List<Link> links) {
        add(point);
        for (LogicChip lc : chips) if (lc.output.link == null) links.add(new Link(lc.output.point1, links));
    }

    private final Set<LogicChip> chips = new HashSet<>();

    private void add(EnergyPoint point) {
        if (point.link != null) return;
        if (point == Main.game.manager.getCurrentFiled().input) addInput(point);
        else addOutput(point);

        for (Connection connection : point.getConnections()) {
            if (connection.link != null) continue;
            connection.link = this;
            if (connection instanceof LogicConnection lc) {
                if (lc.mode == LogicConnection.Mode.output) addInput(lc.point1);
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

    public boolean isActive = false;

    public void update() {
        if (isUpdated) return;
        isUpdated = true;
        isActive = inputs.stream().anyMatch(e -> {
            if (e == Main.game.manager.getCurrentFiled().input) return true;
            for (Connection c : e.getConnections()) if (c instanceof LogicConnection lc && lc.mode == LogicConnection.Mode.output) {
                lc.chip.updateR();
                return lc.chip.condition();
            }
            return false;
        });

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
        return "\ni: " + inputs + "\no: " + outputs + "\n";
    }
}
