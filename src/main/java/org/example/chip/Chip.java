package org.example.chip;


import com.yellog.vector.vector2.Vector2I;
import org.example.field.Pouch;
import org.lwjgl.opengl.GL11;

import java.util.ArrayList;
import java.util.List;

public class Chip {

    public final int id;

    private final List<Connection> connections = new ArrayList<>();

    public Chip(int id, Connection... connections) {
        this.id = id;

        for (Connection connection : connections) addConnection(connection);
    }

    public Chip(Chip chip) {
        this.id = chip.id;
        for (Connection connection : chip.connections) this.connections.add(new Connection(connection));
    }

    public void addConnection(Connection connection) {
        this.connections.add(connection);
    }

    public List<Connection> getConnections() {
        return connections;
    }

    public void draw() {
        GL11.glBegin(1);

        for (Connection connection : connections) {

            if (connection.isActive) GL11.glColor3d(0.7, 0.2, 0.4);

            int w = Pouch.width/2, h = Pouch.height/2;

            Vector2I s1 = connection.side1.d, s2 = connection.side2.d;

            GL11.glVertex2i(w + s1.getX() * w, h + s1.getY() * h);
            GL11.glVertex2i(w + s2.getX() * w, h + s2.getY() * h);


            if (connection.isActive) GL11.glColor3d(1, 1, 1);

        }

        GL11.glEnd();
    }

    @Override
    public String toString() {
        return "Chip{" +
                "id=" + id +
                ", connections=" + connections +
                '}';
    }
}
