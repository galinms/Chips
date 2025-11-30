package org.example;

import com.yellog.point.point2.Point2I;
import org.example.chip.Chip;
import org.example.chip.Connection;
import org.example.chip.Side;
import org.example.field.field.Field;
import org.example.field.Pouch;
import org.example.field.field.InfField;
import org.lwjgl.LWJGLException;
import org.lwjgl.opengl.Display;
import org.lwjgl.opengl.DisplayMode;
import org.lwjgl.opengl.GL11;

public class Core {

    public static final Core core = new Core();

    public FieldManager manager;
    public FieldManager select;

    public final MouseInfo mouseInfo = new MouseInfo();

    private Chip uppedChip = null;

    private final DisplayMode mode = new DisplayMode(960, 960);

    public void setUppedChip(Chip chip, Pouch last) {
        if (chip == null) {

            if (!manager.dropChip(uppedChip) && !select.dropChip(uppedChip)) {
                if (last.getChip() == null) last.setChip(uppedChip);
            }

            uppedChip = null;
            return;
        }

        uppedChip = chip;
    }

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

        manager = new FieldManager(new Field(new Point2I(4, 4)), new Point2I(10, 10));

        manager.getCurrentFiled().setInput(new Point2I(0, 3), Side.left);

        select = new FieldManager(new InfField(
                new Chip(new Connection(Side.left, Side.up)),
                new Chip(new Connection(Side.left, Side.down)),
                new Chip(new Connection(Side.right, Side.down)),
                new Chip(new Connection(Side.right, Side.up)),
                new Chip(new Connection(Side.left, Side.right)),
                new Chip(new Connection(Side.up, Side.down))
        ), new Point2I(10, 240));
    }

    public void run() {
        while (!Display.isCloseRequested()) {
            GL11.glClear(16640);

            mouseInfo.update();

            manager.update();
            manager.draw();

            select.draw();

            if (uppedChip != null) uppedChip.draw();

            mouseInfo.last();

            Display.update();
            Display.sync(60);
        }

        Display.destroy();
    }

}
