package org.example;

import com.yellog.vector.vector2.Vector2I;
import org.example.chip.Chip;
import org.example.chip.Connection;
import org.example.chip.Side;
import org.example.field.Field;
import org.example.field.Pouch;
import org.example.field.SelectField;
import org.lwjgl.LWJGLException;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.Display;
import org.lwjgl.opengl.DisplayMode;
import org.lwjgl.opengl.GL11;

import java.util.Arrays;

public class Core {

    public final FieldManager manager = new FieldManager(new Field(new Vector2I(2, 1)));
    public SelectField select;

    private final DisplayMode mode = new DisplayMode(960, 960);

    public void load() throws LWJGLException {
        Display.setDisplayMode(mode);
        Display.create();
        GL11.glMatrixMode(5889);
        GL11.glLoadIdentity();
        GL11.glEnable(3553);
        GL11.glEnable(3042);
        GL11.glBlendFunc(770, 771);
        GL11.glOrtho(0D, mode.getWidth(), mode.getHeight(), 0D, -1D, 1D);
        GL11.glMatrixMode(5888);

        select = new SelectField(Arrays.asList(
                new Chip(0, new Connection(Side.left, Side.up)),
                new Chip(0, new Connection(Side.left, Side.down)),
                new Chip(0, new Connection(Side.right, Side.down)),
                new Chip(0, new Connection(Side.right, Side.up)),
                new Chip(0, new Connection(Side.left, Side.right)),
                new Chip(0, new Connection(Side.up, Side.down))
        ), new Vector2I(10, 100));

    }

    int x = 0, y = 0;

    public void start() {
        while (!Display.isCloseRequested()) {
            GL11.glClear(16640);

            x += Mouse.getDX();
            y -= Mouse.getDY();

            manager.update();
            manager.draw();

            select.draw();

            if (Mouse.next() && Mouse.getEventButtonState()) {
                Field field = manager.getCurrentFiled();
                for (Pouch pouch : field) {
                    if (pouch.position.more(x, y) && new Vector2I(pouch.position).add(Pouch.width, Pouch.height).less(x, y)) {
                        a(field, pouch, pouch.id.getX(), pouch.id.getY());
                        break;
                    }
                }
            }

            Display.update();
            Display.sync(60);
        }

        Display.destroy();
    }

    private void a(Field field, Pouch pouch, int i, int i2) {
        Chip chip = new Chip(0);

        if (Mouse.getEventButton() == 0) chip.addConnection(new Connection(Side.left, Side.right));
        else chip.addConnection(new Connection(Side.left, Side.up));

        if (pouch.chip == null) field.setChip(new Vector2I(i, i2), chip);
        else field.setChip(new Vector2I(i, i2), null);
    }

}
