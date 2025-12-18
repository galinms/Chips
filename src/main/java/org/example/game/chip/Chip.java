package org.example.game.chip;

import com.yellog.point.point2.Point2I;
import org.example.game.Core;
import org.example.EGL;
import org.example.Texture;
import org.example.game.chip.connection.Connection;
import org.example.game.field.pouch.Pouch;
import org.lwjgl.opengl.GL11;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Chip {

    protected final List<Connection> connections = new ArrayList<>();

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

    protected boolean isUp = false;

    public static final int w = Pouch.width / 2, h = Pouch.height / 2;

    public void draw() {
        if (isUp && !Core.core.mouseInfo.isButtonPress(0)) {
            down();
            return;
        }

        Point2I mouse = new Point2I(Core.core.mouseInfo.position);

        GL11.glPushMatrix();
        if (isUp) EGL.glTranslated(mouse.sub(w, h));

        textures.draw();

        for (Connection connection : connections) connection.draw();

        GL11.glPopMatrix();
    }

    public Set<Chip> continueUpdate() {
        return new HashSet<>();
    }

    @Override
    public int hashCode() {
        return connections.hashCode();
    }

    public static final Texture textures = new Texture("textures/chips", "chip.png");

    static {
        textures.baseRegion.size().set(50, 50);
    }

    @Override
    public String toString() {
        return "Chip{connections=" + connections + '}';
    }
}
