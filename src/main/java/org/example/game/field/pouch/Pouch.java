package org.example.game.field.pouch;

import com.yellog.point.point2.Point2I;
import org.example.EGL;
import org.example.Texture;
import org.example.game.chip.Chip;
import org.example.game.chip.connection.Connection;
import org.lwjgl.opengl.GL11;

public class Pouch {

    public static final int width = 50, height = 50, offset = 0;

    public final Point2I id = new Point2I(0, 0);
    public final Point2I position = new Point2I(0, 0);

    public final EnergyPoint[][] points = new EnergyPoint[3][3];

    private Chip chip = null;

    public boolean canUp = true;

    public Pouch(Point2I id, Point2I position) {
        this.id.set(id);
        this.position.set(position);
    }

    public Pouch(Point2I id, Point2I position, Chip chip) {
        this.id.set(id);
        this.position.set(position);
        this.setChip(chip);
    }

    public void setPoints(Pouch leftPouch, Pouch upPouch) {
        for (int y = 0; y < 3; y++) for (int x = 0; x < 3; x++) {
            if (id.getX() != 0 && x == 0) points[y][0] = leftPouch.points[y][2];
            else if (id.getY() != 0 && y == 0) points[0][x] = upPouch.points[2][x];
            else {
                points[y][x] = new EnergyPoint(PointPosition.getPosition(new Point2I(x, y)));
            }
        }
    }

    public void resetPoints() {
        for (int x = 0; x < 3; x++) for (int y = 0; y < 3; y++) {
            EnergyPoint point = points[x][y];
            point.link = null;
            if (point.getMode() == EnergyPoint.Mode.enable) {
                point.setMode(EnergyPoint.Mode.disable);
            }
        }
    }

    public Chip getChip() {
        return chip;
    }

    public void setChip(Chip chip) {
        if (chip == null) {
            if (points[0][0] != null) for (Connection connection : this.chip.getConnections()) {
                connection.point1.removeConnection(connection);
                connection.point2.removeConnection(connection);
                connection.point1 = null;
                connection.point2 = null;
            }
            this.chip = null;
            return;
        }
        this.chip = chip;
        chip.setLast(this);

        if (points[0][0] == null) return;

        for (Connection connection : chip.getConnections()) {
            EnergyPoint point1 = getPoint(connection.pointPosition1);
            EnergyPoint point2 = getPoint(connection.pointPosition2);
            point1.addConnection(connection);
            point2.addConnection(connection);
            connection.point1 = point1;
            connection.point2 = point2;
        }
    }

    public EnergyPoint getPoint(PointPosition position) {
        return points[position.point.getY() + 1][position.point.getX() + 1];
    }

    public void draw() {
        GL11.glPushMatrix();
        EGL.glTranslated(position);

        EGL.drawTexture(Point2I.point0(), Point2I.point0(), new Point2I(50, 50), new Point2I(50, 50), texture);

        if (points[0][0] != null) for (int i = 0; i < 9; i++) {
            EnergyPoint.Mode mode = points[i/3][i%3].getMode();
            if (mode == EnergyPoint.Mode.alwaysEnable || mode == EnergyPoint.Mode.enable) drawConnector(PointPosition.values()[i]);
        }

        if (chip != null) chip.draw();

        GL11.glPopMatrix();
    }

    private void drawConnector(PointPosition point) {
        switch (point) {
            case left -> texture.draw(left);
            case right -> texture.draw(right);
            case up -> texture.draw(up);
            case down -> texture.draw(down);
            case lu -> texture.draw(lu);
            case rd -> texture.draw(rd);
            case ld -> texture.draw(ld);
            case ru -> texture.draw(ru);
        }
    }

    private static final Texture.Region
            lu = new Texture.Region(new Point2I(0, 0), new Point2I(50, 0), new Point2I(4, 4)),
            rd = new Texture.Region(new Point2I(46, 46), new Point2I(50, 0), new Point2I(4, 4)),
            up = new Texture.Region(new Point2I(24, 0), new Point2I(54, 0), new Point2I(2, 4)),
            down = new Texture.Region(new Point2I(24, 46), new Point2I(54, 0), new Point2I(2, 4)),
            ru = new Texture.Region(new Point2I(46, 0), new Point2I(56, 0), new Point2I(4, 4)),
            ld = new Texture.Region(new Point2I(0, 46), new Point2I(56, 0), new Point2I(4, 4)),
            left = new Texture.Region(new Point2I(0, 24), new Point2I(50, 4), new Point2I(4, 2)),
            right = new Texture.Region(new Point2I(46, 24), new Point2I(50, 4), new Point2I(4, 2));

    private static final Texture texture = new Texture("textures/pouch", "pouch.png");

    static {
        texture.baseRegion.size().set(50, 50);
    }

    public enum Mode {

        input, output, wire

    }

    @Override
    public String toString() {
        return "Pouch{" +
                "id=" + id +
                ", position=" + position +
                ", chip=" + chip +
                '}';
    }
}
