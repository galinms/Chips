package org.example.game.field.pouch;

import org.example.game.chip.Chip;
import org.example.game.chip.connection.Connection;
import org.example.game.field.field.Link;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class EnergyPoint {

    public Link link = null;

    private Mode mode = Mode.disable;

    public Mode getMode() {
        return mode;
    }

    public void setMode(Mode mode) {
        this.mode = mode;
    }

    private final List<Connection> connections = new ArrayList<>();

    public final PointPosition position;

    public EnergyPoint(PointPosition position) {
        this.position = position;
    }

    public void addConnection(Connection connection) {
        this.connections.add(connection);
    }

    public void removeConnection(Connection connection) {
        this.connections.remove(connection);
    }

    public boolean isConnect(Connection connection) {
        return this.connections.contains(connection);
    }

    public List<Connection> getConnections() {
        return new ArrayList<>(connections);
    }

    @Override
    public String toString() {
        return "{" + connections.stream().map(e -> "connect, ").collect(Collectors.joining()) + "; " + (link == null) + "}";
    }

    public Set<Chip> update() {
        if (mode == Mode.enable) return new HashSet<>();
        if (mode == Mode.disable) mode = Mode.enable;
        Set<Chip> list = new HashSet<>();
        for (Connection c : connections) list.addAll(c.update(this));
        return list;
    }


    public enum Mode {
        enable, disable, alwaysEnable;

        public static Mode getMode(boolean enable) {
            if (enable) return Mode.enable;
            return disable;
        }

    }

}
