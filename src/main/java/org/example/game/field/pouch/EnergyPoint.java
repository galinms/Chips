package org.example.game.field.pouch;

import org.example.game.chip.connection.Connection;
import org.example.game.field.field.Link;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class EnergyPoint {

    public Link link = null;

    private final List<Connection> connections = new ArrayList<>();

    public EnergyPoint() {
        this.id = lastId;
        lastId++;
    }

    public void addConnection(Connection connection) {
        this.connections.add(connection);
    }

    public void removeConnection(Connection connection) {
        this.connections.remove(connection);
    }

    public List<Connection> getConnections() {
        return new ArrayList<>(connections);
    }

    private final int id;
    private static int lastId = 0;

    @Override
    public int hashCode() {
        return id;
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof EnergyPoint ep)) return false;
        return ep.id == id;
    }

    @Override
    public String toString() {
        return "{" + connections.stream().map(e -> "connect, ").collect(Collectors.joining()) + "; " + (link == null) + "}";
    }

}
