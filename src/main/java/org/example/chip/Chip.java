package org.example.chip;

import com.yellog.point.point2.Point2I;
import org.example.Core;
import org.example.field.pouch.Pouch;
import org.lwjgl.opengl.GL11;

import java.util.ArrayList;
import java.util.List;

public class Chip {

    private final List<Connection> connections = new ArrayList<>();

    private Pouch last = null;

    public Chip(Connection... connections) {
        for (Connection connection : connections) addConnection(connection);
    }

    public Chip(Chip chip) {
        for (Connection connection : chip.connections) this.connections.add(new Connection(connection));
    }

    public void addConnection(Connection connection) {
        this.connections.add(connection);
    }

    public List<Connection> getConnections() {
        return connections;
    }

    public void up() {
        isUp = true;
        Core.core.setUppedChip(this, last);
        for (Connection connection : connections) connection.isActive = false;
    }

    public void down() {
        isUp = false;
        Core.core.setUppedChip(null, last);
    }

    public void setLast(Pouch last) {
        this.last = last;
    }

    private boolean isUp = false;

    private static final int w = Pouch.width/2, h = Pouch.height/2;
    private static final Point2I mouse = Core.core.mouseInfo.position;

    public void draw() {
        if (isUp && !Core.core.mouseInfo.isButtonPress(0)) {
            down();
            return;
        }

        GL11.glPushMatrix();
        if (isUp) GL11.glTranslated(mouse.getX() - Pouch.width/2d, mouse.getY() - Pouch.height/2d, 0);

        GL11.glBegin(1);

        for (Connection connection : connections) {

            if (connection.isActive) GL11.glColor3d(0.7, 0.2, 0.4);

            Point2I s1 = connection.pointPosition1.point, s2 = connection.pointPosition2.point;

            GL11.glVertex2i(w + s1.getX() * w, h + s1.getY() * h);
            GL11.glVertex2i(w + s2.getX() * w, h + s2.getY() * h);

            if (connection.isActive) GL11.glColor3d(1, 1, 1);
        }

        GL11.glEnd();
        GL11.glPopMatrix();
    }

    @Override
    public String toString() {
        return "Chip{" +
                ", connections=" + connections +
                '}';
    }
}
