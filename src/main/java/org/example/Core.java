package org.example;

import com.yellog.point.point2.Point2I;
import org.example.chip.Chip;
import org.example.chip.Connection;
import org.example.field.field.Field;
import org.example.field.field.FieldManager;
import org.example.field.pouch.Pouch;
import org.example.field.field.InfField;
import org.lwjgl.LWJGLException;
import org.lwjgl.opengl.Display;
import org.lwjgl.opengl.DisplayMode;
import org.lwjgl.opengl.GL11;

import static org.example.field.pouch.PointPosition.*;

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

        manager.getCurrentFiled().setInput(new Point2I(0, 3), left);
        manager.getCurrentFiled().setOutput(new Point2I(3, 0), up);

        select = new FieldManager(new InfField(new Chip[]{
                new Chip(new Connection(left, up)),
                new Chip(new Connection(left, down)),
                new Chip(new Connection(right, down)),
                new Chip(new Connection(right, up)),
                new Chip(new Connection(left, right)),
                new Chip(new Connection(up, down))
        }, new Chip[] {
                new Chip(new Connection(lu, right)),
                new Chip(new Connection(lu, rd)),
                new Chip(new Connection(lu, down), new Connection(down, ru)),
                new Chip(new Connection(ld, up)),
                new Chip(new Connection(ld, ru)),
                new Chip(new Connection(ld, right))
        }, new Chip[] {
                new Chip(new Connection(ru, left)),
                new Chip(new Connection(ru, ld)),
                new Chip(new Connection(ru, down)),
                new Chip(new Connection(rd, left)),
                new Chip(new Connection(rd, lu)),
                new Chip(new Connection(rd, up))
        }), new Point2I(10, 240));

        select.getCurrentFiled().getPouch(new Point2I(0, 0)).canUp = false;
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
