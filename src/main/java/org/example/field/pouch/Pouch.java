package org.example.field.pouch;

import com.yellog.point.point2.Point2I;
import org.example.chip.Chip;
import org.example.chip.Connection;
import org.lwjgl.opengl.GL11;

public class Pouch {

    public static final int width = 50, height = 50, offset = 0;

    public final Point2I id = new Point2I(0, 0);
    public final Point2I position = new Point2I(0, 0);

    private final EnergyPoint[][] points = new EnergyPoint[3][3];

    private Chip chip = null;

    public Mode mode = Mode.wire;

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
        GL11.glTranslated(this.position.getX(), this.position.getY(), 0);

        if (mode == Mode.input) GL11.glColor3d(25/255d, 22/255d, 210/255d);
        if (mode == Mode.output) GL11.glColor3d(202/255d, 22/255d, 25/255d);

        GL11.glBegin(GL11.GL_LINES);
        GL11.glVertex2i(0, 0);
        GL11.glVertex2i(0, height);
        GL11.glVertex2i(0, height);
        GL11.glVertex2i(width, height);
        GL11.glEnd();

        if (mode != Mode.wire) GL11.glColor3d(1, 1, 1);

        if (chip != null) chip.draw();

        GL11.glPopMatrix();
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
                ", mode=" + mode +
                '}';
    }
}
