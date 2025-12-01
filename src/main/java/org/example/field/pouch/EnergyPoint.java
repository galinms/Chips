package org.example.field.pouch;

import org.example.chip.Connection;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class EnergyPoint {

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
        return "{" + connections.stream().map(e -> "connect, ").collect(Collectors.joining()) + "}";
    }
}
