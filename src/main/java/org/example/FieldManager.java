package org.example;

import org.example.field.Field;

import java.util.ArrayList;
import java.util.List;

public class FieldManager {

    private final List<Field> fields = new ArrayList<>();

    private int fieldsSize = 1;
    private int currentField = 0;
    private int nextField = -1;

    public FieldManager(Field field0) {
        this.fields.add(field0);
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

    public void draw() {
        getCurrentFiled().draw();
    }

}
