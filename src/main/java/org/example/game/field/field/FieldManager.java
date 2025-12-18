package org.example.game.field.field;

import com.yellog.point.point2.Point2I;
import org.example.game.Core;
import org.example.EGL;
import org.example.game.chip.Chip;
import org.lwjgl.opengl.GL11;

import java.util.ArrayList;
import java.util.List;

public class FieldManager {

    private final List<Field> fields = new ArrayList<>();

    private final Point2I position = Point2I.point0();

    private int fieldsSize = 1;
    private int currentField = 0;
    private int nextField = -1;

    public FieldManager(Field field0) {
        addField(field0);
        Core.core.mouseInfo.addFirstTickListener(0, this::mouseUpdate0);
    }

    public FieldManager(Field field, Point2I position) {
        this(field);
        this.position.set(position);
    }

    public Field getFiled(int number) {
        if (number < 0 || number >= fieldsSize) return null;
        return fields.get(number);
    }

    public void addField(Field field) {
        this.fields.add(field);
        field.setManager(this);
        updateFiledSize();
    }

    public void removeField(Field field) {
        this.fields.remove(field);
        updateFiledSize();
    }

    public void removeField(int number) {
        this.fields.remove(number);
        updateFiledSize();
    }

    private void updateFiledSize() {
        fieldsSize = fields.size();
    }

    public Field getCurrentFiled() {
        return getFiled(currentField);
    }

    public void setCurrentField(int number) {
        if (number < 0 || number >= fieldsSize) throw new IllegalArgumentException("0 < " + number + " <= " + fieldsSize);
        nextField = number;
    }

    private void checkNextFiled() {
        if (nextField == -1) return;
        currentField = nextField;
    }

    public void update() {
        checkNextFiled();
    }

    public Point2I getPosition() {
        return position;
    }

    private void mouseUpdate0() {
        getCurrentFiled().mouseUpdate();
    }

    public boolean dropChip(Chip chip) {
        return getCurrentFiled().dropChip(chip);
    }

    public void draw() {
        GL11.glPushMatrix();
        EGL.glTranslated(position);
        getCurrentFiled().draw();
        GL11.glPopMatrix();
    }

}
