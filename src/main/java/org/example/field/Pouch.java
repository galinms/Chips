package org.example.field;

import com.yellog.vector.vector2.Vector2I;
import org.example.chip.Chip;
import org.lwjgl.opengl.GL11;

import java.awt.*;

public class Pouch {

    public static final int width = 50, height = 50, offset = 5;

    public final Vector2I id = new Vector2I(0, 0);
    public final Vector2I position = new Vector2I(0, 0);

    public Chip chip = null;

    public Mode mode = Mode.wire;

    public Pouch(Vector2I id, Vector2I position) {
        this.id.set(id);
        this.position.set(position);
    }

    public void draw() {
        GL11.glPushMatrix();

        GL11.glTranslated(position.getX(), position.getY(), 0);
        if (chip != null) chip.draw();

        if (mode == Mode.input) GL11.glColor3d(25/255d, 22/255d, 210/255d);
        if (mode == Mode.output) GL11.glColor3d(202/255d, 22/255d, 25/255d);

        GL11.glBegin(GL11.GL_LINES);
        GL11.glVertex2i(0, 0);
        GL11.glVertex2i(0, height);
        GL11.glVertex2i(0, height);
        GL11.glVertex2i(width, height);
        GL11.glEnd();

        if (mode != Mode.wire) GL11.glColor3d(1, 1, 1);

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
