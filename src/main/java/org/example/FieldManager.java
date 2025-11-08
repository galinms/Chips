package org.example;

import com.yellog.vector.vector2.Vector2I;
import org.example.field.Field;
import org.example.field.Pouch;

import java.util.ArrayList;
import java.util.List;

public class FieldManager {

    private final List<Field> fields = new ArrayList<>();

    private int fieldsSize = 1;
    private int currentField = 0;
    private int nextField = -1;

    public FieldManager(Field field0) {
        this.fields.add(field0);
        Core.core.mouseInfo.addFirstTickListener(0, this::mouseUpdate0);
        Core.core.mouseInfo.addFirstTickListener(1, this::mouseUpdate1);
    }

    public Field getFiled(int number) {
        if (number < 0 || number >= fieldsSize) return null;
        return fields.get(number);
    }

    public void addField(Field field) {
        this.fields.add(field);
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

    private boolean checkMousePosition() {
        Field field = getCurrentFiled();

        Vector2I pos = Core.core.mouseInfo.position;
        Vector2I p1 = new Vector2I(field.getPouch(new Vector2I(0, 0)).position);
        Vector2I p2 = new Vector2I(field.getPouch(new Vector2I(field.size(0) - 1, field.size()-1)).position).add(Pouch.width, Pouch.height);

        return pos.moreX(p1) || pos.moreY(p1) || pos.lessX(p2) || pos.lessY(p2);
    }

    private Vector2I getPouchClickedId() {
        Field field = getCurrentFiled();

        Vector2I pos = Core.core.mouseInfo.position;
        Vector2I p1 = new Vector2I(field.getPouch(new Vector2I(0, 0)).position);

        return new Vector2I((pos.getX() - p1.getX()) / (Pouch.width + Pouch.offset), (pos.getY() - p1.getY()) / (Pouch.height + Pouch.offset));
    }

    private void mouseUpdate0() {
        if (checkMousePosition()) return;
        getCurrentFiled().setChip(getPouchClickedId(), Core.core.select.getSelectedChip());
    }

    private void mouseUpdate1() {
        if (checkMousePosition()) return;
        getCurrentFiled().setChip(getPouchClickedId(), null);

    }

    public void draw() {
        getCurrentFiled().draw();
    }

}
