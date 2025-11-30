package org.example.field.field;

import com.yellog.point.point2.Point2I;
import org.example.Core;
import org.example.FieldManager;
import org.example.chip.Chip;
import org.example.chip.Connection;
import org.example.chip.Side;
import org.example.field.Pouch;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Field implements Iterable<Pouch> {

    protected final Point2I size;

    protected final List<List<Pouch>> pouch;

    private final Point2I input = new Point2I(0, 0);
    private Side inputSide;
    private final Point2I output = new Point2I(0, 0);
    private Side outputSide;

    private FieldManager manager = null;

    public Field(Point2I size) {
        this.size = size;

        pouch = new ArrayList<>();

        for (int y = 0; y < size.getY(); y++) {
            List<Pouch> p = new ArrayList<>();
            for (int x = 0; x < size.getX(); x++) p.add(new Pouch(new Point2I(x, y), new Point2I(x * (Pouch.width + Pouch.offset), y * (Pouch.height + Pouch.offset))));
            pouch.add(p);
        }

        setInput0(new Point2I(0, size.getY()/2), Side.left);
        setOutput0(new Point2I(size.getX()/2, 0), Side.up);
    }

    public Field(Chip... chips) {
        this.size = new Point2I(chips.length, 1);

        pouch = new ArrayList<>();

        List<Pouch> p = new ArrayList<>();
        for (int x = 0; x < size.getX(); x++) p.add(new Pouch(new Point2I(x, 0), new Point2I(x * (Pouch.width + Pouch.offset), 0), chips[x]));
        pouch.add(p);

    }

    public void setManager(FieldManager manager) {
        if (this.manager != null) return;
        this.manager = manager;
    }

    private Point2I getPosition() {
        if (manager == null) return Point2I.point0();
        return manager.getPosition();
    }

    protected Point2I getPouchMouseId() {

        Point2I pos = Core.core.mouseInfo.position;
        Point2I p1 = new Point2I(getPouch(new Point2I(0, 0)).position).add(getPosition());

        return new Point2I((pos.getX() - p1.getX()) / (Pouch.width + Pouch.offset), (pos.getY() - p1.getY()) / (Pouch.height + Pouch.offset));
    }

    public void mouseUpdate() {
        if (!isMousePositionIn()) return;

        Pouch pouch = getPouch(getPouchMouseId());
        Chip chip = pouch.getChip();
        if (chip == null) return;

        chip.up();
        pouch.setChip(null);

        if (inputSide == null) return;

        resetActive();
        updateFiled(input, inputSide);

    }

    public boolean dropChip(Chip chip) {
        if (!isMousePositionIn()) return false;
        Point2I position = getPouchMouseId();
        if (isPositionLegal(position)) return setChip(position, chip);
        return false;
    }

    protected boolean isMousePositionIn() {
        Point2I pos = Core.core.mouseInfo.position;
        Point2I p1 = new Point2I(getPouch(new Point2I(0, 0)).position).add(getPosition());
        Point2I p2 = new Point2I(getPouch(new Point2I(size(0) - 1, size()-1)).position).add(getPosition()).add(Pouch.width, Pouch.height);

        return pos.lessA(p1) && pos.moreA(p2);
    }

    private void updateFiled(Point2I position, Side side) {
        if (position.moreX(0) || position.moreY(0) || position.lessX(size.getX() - 1) || position.lessY(size.getY() - 1)) return;
        Pouch pouch = getPouch(position);
        Chip chip = pouch.getChip();
        if (chip == null) return;

        for (Connection connection : chip.getConnections()) {
            if (connection.isContains(side)) {
                connection.isActive = true;
                updateFiled(new Point2I(position).add(connection.getOther(side).d), connection.getOther(side).reverse());
            }
        }
    }

    private void updateOutput() {
        Pouch pouch = getPouch(output);
        Chip chip = pouch.getChip();
        if (chip == null) return;

        for (Connection connection : chip.getConnections()) if (connection.isContains(outputSide) && connection.isActive) {
            System.out.println(1);
            break;
        }
    }

    private void resetActive() {
        for (Pouch pouch : this) {
            Chip chip = pouch.getChip();
            if (chip == null) continue;
            for (Connection connection : chip.getConnections()) connection.isActive = false;
        }
    }

    public boolean setChip(Point2I position, Chip chip) {
        checkPosition(position);
        Pouch p = getPouch(position);
        if (p.getChip() != null && chip != null) return false;
        p.setChip(chip);

        resetActive();

        if (inputSide == null) return true;

        updateFiled(input, inputSide);
        updateOutput();
        return true;
    }

    public Pouch getPouch(Point2I position) {
        checkPosition(position);
        return pouch.get(position.getY()).get(position.getX());
    }

    public void draw() {
        for (Pouch pouch : this) pouch.draw();
    }

    private void setInput0(Point2I position, Side side) {
        input.set(position);
        getPouch(input).mode = Pouch.Mode.input;
        inputSide = side;
    }

    private void setOutput0(Point2I position, Side side) {
        output.set(position);
        getPouch(output).mode = Pouch.Mode.output;
        outputSide = side;
    }

    public void setInput(Point2I position, Side side) {
        if (input.equals(position)) return;
        checkPosition(position);
        getPouch(input).mode = Pouch.Mode.wire;
        setInput0(position, side);
    }

    public void setOutput(Point2I position, Side side) {
        if (output.equals(position)) return;
        checkPosition(position);
        getPouch(output).mode = Pouch.Mode.wire;
        setOutput0(position, side);
    }

    private void checkPosition(Point2I position) {
        if (!isPositionLegal(position)) throw new IllegalArgumentException(position + " >= " + size);
    }

    public boolean isPositionLegal(Point2I position) {
        return size.lessX(position.getX()) && size.lessY(position.getY()) && position.lessX(-1) && position.lessY(-1);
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
        private int maxX;
        private final int maxY;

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
