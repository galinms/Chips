package org.example.field;

import com.yellog.vector.vector2.Vector2I;
import org.example.chip.Chip;
import org.example.chip.Connection;
import org.example.chip.Side;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Field implements Iterable<Pouch> {

    protected final Vector2I size;

    protected final List<List<Pouch>> pouch;

    private final Vector2I input = new Vector2I(0, 0);
    private Side inputSide;
    private final Vector2I output = new Vector2I(0, 0);
    private Side outputSide;

    public Field(Vector2I size) {
        this.size = size;

        pouch = new ArrayList<>();

        for (int y = 0; y < size.getY(); y++) {
            List<Pouch> p = new ArrayList<>();
            for (int x = 0; x < size.getX(); x++) p.add(new Pouch(new Vector2I(x, y), new Vector2I(x * (Pouch.width + Pouch.offset) + 10, y * (Pouch.height + Pouch.offset) + 10)));
            pouch.add(p);
        }

        setInput0(new Vector2I(0, size.getY()/2), Side.right);
        setOutput0(new Vector2I(size.getX()/2, 0), Side.down);
    }

    private void updateFiled(Vector2I position, Side side) {
        if (position.moreX(0) || position.moreY(0) || position.lessX(size.getX() - 1) || position.lessY(size.getY() - 1)) return;
        Pouch pouch = getPouch(position);
        Chip chip = pouch.chip;
        if (chip == null) return;

        for (Connection connection : chip.getConnections()) {
            if (connection.isContains(side)) {
                connection.isActive = true;
                updateFiled(new Vector2I(position).add(connection.getOther(side).d), connection.getOther(side).reverse());
            }
        }
    }

    private void updateOutput() {
        Pouch pouch = getPouch(output);
        Chip chip = pouch.chip;
        if (chip == null) return;

        for (Connection connection : chip.getConnections()) if (connection.isContains(outputSide.reverse()) && connection.isActive) {
            System.out.println(1);
            break;
        }
    }

    private void resetActive() {
        for (Pouch pouch : this) {
            Chip chip = pouch.chip;
            if (chip == null) continue;
            for (Connection connection : chip.getConnections()) connection.isActive = false;
        }
    }

    public boolean setChip(Vector2I position, Chip chip) {
        checkPosition(position);
        Pouch p = getPouch(position);
        if (p.chip != null && chip != null) return false;
        p.chip = chip;

        if (chip == null) resetActive();

        updateFiled(input, inputSide.reverse());
        updateOutput();
        return true;
    }

    public Pouch getPouch(Vector2I position) {
        checkPosition(position);
        return pouch.get(position.getY()).get(position.getX());
    }

    public void draw() {
        for (Pouch pouch : this) pouch.draw();
    }

    private void setInput0(Vector2I position, Side side) {
        input.set(position);
        getPouch(input).mode = Pouch.Mode.input;
        inputSide = side;
    }

    private void setOutput0(Vector2I position, Side side) {
        output.set(position);
        getPouch(output).mode = Pouch.Mode.output;
        outputSide = side;
    }

    public void setInput(Vector2I position, Side side) {
        if (input.equals(position)) return;
        checkPosition(position);
        getPouch(input).mode = Pouch.Mode.wire;
        setInput0(position, side);
    }

    public void setOutput(Vector2I position, Side side) {
        if (output.equals(position)) return;
        checkPosition(position);
        getPouch(output).mode = Pouch.Mode.wire;
        setOutput0(position, side);
    }

    private void checkPosition(Vector2I position) {
        if (size.moreX(position.getX() + 1) || size.moreY(position.getY() + 1) || position.moreX(0) || position.moreY(0)) throw new IllegalArgumentException(position + " >= " + size);
    }

    public int size(int id) {
        return pouch.get(id).size();
    }

    public int size() {
        return pouch.size();
    }

    @Override
    public Iterator<Pouch> iterator() {
        return new PouchIterator(pouch);
    }

    public static class PouchIterator implements Iterator<Pouch> {

        private final List<List<Pouch>> list;

        private int posX = 0, posY = 0;
        private int maxX, maxY;

        public PouchIterator(List<List<Pouch>> list) {
            this.list = list;
            maxY = list.size();
            if (maxY != 0) maxX = list.get(0).size();
        }

        @Override
        public boolean hasNext() {
            return posX < maxX && posY < maxY;
        }

        @Override
        public Pouch next() {
            Pouch pouch = list.get(posY).get(posX);

            posX++;

            if (posX >= maxX) {
                posX = 0;
                posY++;
            }

            return pouch;
        }
    }

}
