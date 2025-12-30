package org.example.game.chip;

import com.yellog.point.point2.Point2I;
import org.example.Main;
import org.example.EGL;
import org.example.Texture;
import org.example.game.chip.connection.Connection;
import org.example.game.field.pouch.Pouch;
import org.lwjgl.opengl.GL11;

import java.util.*;

public class Chip {

    protected final List<Connection> connections = new ArrayList<>();

    private Pouch last = null;
    
    private final int id;
    private static int lastID = 0;

    public Chip(Connection... connections) {
        for (Connection connection : connections) addConnection(connection);
        this.id = lastID;
        lastID++;
    }

    public Chip(Chip chip) {
        for (Connection connection : chip.connections) this.connections.add(new Connection(connection));
        this.id = lastID;
        lastID++;
    }

    public void addConnection(Connection connection) {
        this.connections.add(connection);
    }

    public List<Connection> getConnections() {
        return connections;
    }

    public void up() {
        isUp = true;
        Main.game.setUppedChip(this, last);
        for (Connection connection : connections) connection.link = null;
    }

    public void down() {
        isUp = false;
        Main.game.setUppedChip(null, last);
    }

    public void setLast(Pouch last) {
        this.last = last;
    }

    protected boolean isUp = false;

    public void draw() {
        if (isUp && !Main.game.mouseInfo.isButtonPress(0)) {
            down();
            return;
        }

        Point2I mouse = new Point2I(Main.game.mouseInfo.position);

        GL11.glPushMatrix();
        if (isUp) EGL.glTranslated(mouse.sub(Pouch.width / 2, Pouch.height / 2));

        textures.draw();

        for (Connection connection : connections) connection.draw();

        GL11.glPopMatrix();
    }

    public Set<Chip> continueUpdate() {
        return new HashSet<>();
    }

    @Override
    public int hashCode() {
        return id;
    }

    public static final Texture textures = new Texture("textures/chips", "chip.png");

    static {
        textures.baseRegion.size().set(50, 50);
    }

    @Override
    public String toString() {
        return "Chip{connections=" + connections + ", id=" + id + '}';
    }
}
