package org.example.field;

import com.yellog.point.point2.Point2I;
import org.example.chip.Chip;
import org.lwjgl.opengl.GL11;

public class Pouch {

    public static final int width = 50, height = 50, offset = 0;

    public final Point2I id = new Point2I(0, 0);
    public final Point2I position = new Point2I(0, 0);

    private Chip chip = null;

    public Mode mode = Mode.wire;

    public Pouch(Point2I id, Point2I position) {
        this.id.set(id);
        this.position.set(position);
    }

    public Pouch(Point2I id, Point2I position, Chip chip) {
        this.id.set(id);
        this.position.set(position);
        this.setChip(chip);
    }

    public Chip getChip() {
        return chip;
    }

    public void setChip(Chip chip) {
        this.chip = chip;
        if (chip != null) chip.setLast(this);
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
