package org.example.game.field.field;

import com.yellog.point.point2.Point2I;
import org.example.game.Core;
import org.example.game.chip.Chip;
import org.example.game.chip.LogicChip;
import org.example.game.chip.connection.Connection;
import org.example.game.field.pouch.EnergyPoint;
import org.example.game.field.pouch.PointPosition;
import org.example.game.field.pouch.Pouch;

import java.util.*;

public class Field implements Iterable<Pouch> {

    protected final Point2I size;

    protected final List<List<Pouch>> pouch;

    private EnergyPoint input;
    private EnergyPoint output;

    private final List<LogicChip> forcedUpdateChips = new ArrayList<>();

    private FieldManager manager = null;

    public Field(Point2I size) {
        this.size = size;

        pouch = new ArrayList<>();

        setPouch();

        setInput0(new Point2I(0, size.getY()/2), PointPosition.left);
        setOutput0(new Point2I(size.getX()/2, 0), PointPosition.up);
    }

    public Field(Chip[]... chips) {
        this.size = new Point2I(chips[0].length, chips.length);

        pouch = new ArrayList<>();

        for (int y = 0; y < size.getY(); y++) {
            List<Pouch> p = new ArrayList<>();
            for (int x = 0; x < size.getX(); x++) p.add(new Pouch(new Point2I(x, y), new Point2I(x * (Pouch.width + Pouch.offset), y * (Pouch.height + Pouch.offset)), chips[y][x]));
            pouch.add(p);
        }

    }

    protected void setPouch() {
        for (int y = 0; y < size.getY(); y++) {
            List<Pouch> subList = new ArrayList<>();
            for (int x = 0; x < size.getX(); x++) {
                Pouch p = new Pouch(new Point2I(x, y), new Point2I(x * (Pouch.width + Pouch.offset), y * (Pouch.height + Pouch.offset)));
                subList.add(p);
                if (x != 0 && y != 0) p.setPoints(subList.get(x-1), pouch.get(y-1).get(x));
                else if (x != 0) p.setPoints(subList.get(x-1), null);
                else if (y != 0) p.setPoints(null, pouch.get(y-1).get(x));
                else p.setPoints(null, null);
            }
            pouch.add(subList);
        }
    }

    protected void setManager(FieldManager manager) {
        if (this.manager != null) return;
        this.manager = manager;
    }

    protected Point2I getPosition() {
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

        Point2I position = getPouchMouseId();
        Pouch pouch = getPouch(position);
        if (!pouch.canUp) return;
        Chip chip = pouch.getChip();
        if (chip == null) return;

        chip.up();
        setChip(position, null);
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

    private final List<Link> links = new ArrayList<>();

    public void updateField() {
        resetActive();
        links.clear();
        links.add(new Link(input, links));

        System.out.println("----------------------");
        System.out.println(links);
        System.out.println("----------------------");

        for (LogicChip chip : forcedUpdateChips) {
            EnergyPoint ep = chip.output.point1;
            if (ep.link != null) continue;
            Link l = new Link(ep, links);
//            if (!chip.isMore1())
                links.add(l);

            System.out.println("----------------------");
            System.out.println(links);
            System.out.println("----------------------");
        }

//        System.out.println(links);

        for (Link link : links) link.update();

    }

    private void resetActive() {
        input.link = null;
        for (Pouch pouch : this) {
            pouch.resetPoints();
            Chip chip = pouch.getChip();
            if (chip == null) continue;
            for (Connection connection : chip.getConnections()) {
                connection.isActive = false;
                connection.link = null;
            }
        }
    }

    public void updateField2() {
        resetActive2();

        updateChips(input.update());
        Set<Chip> chips = new HashSet<>();
        for (Chip chip : forcedUpdateChips) chips.addAll(chip.continueUpdate());
        updateChips(chips);
    }

    private void updateChips(Set<Chip> list) {
        if (list == null || list.isEmpty()) return;
        for (Chip chip : list) updateChips(chip.continueUpdate());
    }

    private void updateOutput() {
        if (output.getMode() == EnergyPoint.Mode.enable) System.out.println("win");
    }

    private void resetActive2() {
        for (Pouch pouch : this) {
            pouch.resetPoints();
            Chip chip = pouch.getChip();
            if (chip == null) continue;
            for (Connection connection : chip.getConnections()) connection.isActive = false;
        }
    }

    public boolean setChip(Point2I position, Chip chip) {
        checkPosition(position);
        Pouch p = getPouch(position);
        if (p.getChip() != null && chip != null) return false;

        if (chip == null && p.getChip() instanceof LogicChip lc) forcedUpdateChips.remove(lc);
        else if (chip instanceof LogicChip lc) forcedUpdateChips.add(lc);

        p.setChip(chip);
        if (input == null) return true;

        updateField();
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

    private void setInput0(Point2I position, PointPosition pointPosition) {
        Pouch pouch = getPouch(position);
        input = pouch.getPoint(pointPosition);
        input.setMode(EnergyPoint.Mode.alwaysEnable);
    }

    private void setOutput0(Point2I position, PointPosition pointPosition) {
        Pouch pouch = getPouch(position);
        output = pouch.getPoint(pointPosition);
    }

    public void setInput(Point2I position, PointPosition pointPosition) {
        checkPosition(position);
        input.setMode(EnergyPoint.Mode.disable);
        setInput0(position, pointPosition);
    }

    public void setOutput(Point2I position, PointPosition pointPosition) {
        checkPosition(position);
        setOutput0(position, pointPosition);
    }

    protected void checkPosition(Point2I position) {
        if (!isPositionLegal(position)) throw new IllegalArgumentException(position + " >= " + size);
    }

    protected boolean isPositionLegal(Point2I position) {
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
