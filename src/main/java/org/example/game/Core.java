package org.example.game;

import com.yellog.Listener;
import com.yellog.point.point2.Point2I;
import org.example.EGL;
import org.example.EGLHelper;
import org.example.MouseInfo;
import org.example.game.chip.Chip;
import org.example.game.chip.LogicChip;
import org.example.game.chip.connection.Connection;
import org.example.game.field.field.Field;
import org.example.game.field.field.FieldManager;
import org.example.game.field.field.InfField;
import org.example.game.field.pouch.Pouch;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.example.game.field.pouch.PointPosition.*;

public class Core implements org.example.Core {

    public FieldManager manager;
    public FieldManager select;

    public final MouseInfo mouseInfo = EGLHelper.mouseInfo;

    private Chip uppedChip = null;

    public void setUppedChip(Chip chip, Pouch last) {
        if (chip != null) {
            uppedChip = chip;
            return;
        }

        if (!manager.dropChip(uppedChip) && !select.dropChip(uppedChip) && last.getChip() == null) {
            last.setChip(uppedChip);
            manager.getCurrentFiled().updateField();
        }

        uppedChip = null;
    }

    public void load() {
        EGL.glClearColor(EGLHelper.settings.clearColor);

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
        }, new Chip[]{
                new Chip(new Connection(lu, right)),
                new Chip(new Connection(lu, rd)),
                new Chip(new Connection(lu, down), new Connection(down, ru)),
                new Chip(new Connection(ld, up)),
                new Chip(new Connection(ld, ru)),
                new Chip(new Connection(ld, right))
        }, new Chip[]{
                new Chip(new Connection(left, ru)),
                new Chip(new Connection(ld, ru)),
                new Chip(new Connection(down, ru)),
                new Chip(new Connection(left, rd)),
                new Chip(new Connection(lu, rd)),
                new Chip(new Connection(up, rd))
        }, new Chip[]{
                new LogicChip(Arrays.asList(down, up), right, LogicChip.Mode.XOR),
                new LogicChip(List.of(left), right, LogicChip.Mode.NOT),
                new LogicChip(new ArrayList<>(), up, LogicChip.Mode.ALL),
                new LogicChip(new ArrayList<>(), down, LogicChip.Mode.ALL),
                new Chip(new Connection(lu, rd)),
                new Chip(new Connection(up, rd))
        }), new Point2I(10, 240));
        mouseInfo.addFirstTickListener(0, mouseUpdate);
        mouseInfo.addFirstTickListener(1, mouseUpdateRedact);
    }

    final Listener mouseUpdate = () -> {
        manager.mouseUpdate();
        select.mouseUpdate();
    };

    final Listener mouseUpdateRedact = () -> {
        manager.mouseUpdateRedact();
        select.mouseUpdateRedact();
    };

    @Override
    public void unload() {
        mouseInfo.removeFirstTickListener(0, mouseUpdate);
        mouseInfo.removeFirstTickListener(1, mouseUpdateRedact);
    }

    public boolean update() {

        manager.update();
        manager.draw();

        select.update();
        select.draw();

        if (uppedChip != null) uppedChip.draw();

        return true;
    }

}
