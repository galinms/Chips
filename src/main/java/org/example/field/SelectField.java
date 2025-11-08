package org.example.field;

import com.yellog.vector.vector2.Vector2I;
import org.example.Core;
import org.example.chip.Chip;
import org.example.chip.Side;
import org.lwjgl.opengl.GL11;

import java.util.List;

public class SelectField extends Field {

    private final Vector2I position = new Vector2I(0, 0);

    private int selectedChip = 0;

    public SelectField(List<Chip> chips, Vector2I position) {
        super(new Vector2I(chips.size(), 1));

        setInput(new Vector2I(0, 0), Side.left);
        setOutput(new Vector2I(0, 0), Side.right);

        getPouch(new Vector2I(0, 0)).mode = Pouch.Mode.wire;

        this.position.set(position);

        for (int i = 0; i < chips.size(); i++) setChip(new Vector2I(i, 0), chips.get(i));

        setSelectedChip(0);

        Core.core.mouseInfo.addFirstTickListener(0, this::update);

    }

    public boolean setChip(Vector2I position, Chip chip) {
        Pouch p = getPouch(position);
        if (p.chip != null && chip != null) return false;
        p.chip = chip;
        return true;
    }

    private void setSelectedChip(int id) {
        if (id < 0 || id >= pouch.get(0).size()) throw new IllegalArgumentException("id < 0 || id >= " + pouch.get(0).size() + ": " + id );

        getPouch(new Vector2I(selectedChip, 0)).chip.getConnections().get(0).isActive = false;
        selectedChip = id;
        getPouch(new Vector2I(selectedChip, 0)).chip.getConnections().get(0).isActive = true;

    }

    public Chip getSelectedChip() {
        return new Chip(getPouch(new Vector2I(this.selectedChip, 0)).chip);
    }

    public void update() {
        Vector2I pos = Core.core.mouseInfo.position;
        Vector2I p1 = new Vector2I(getPouch(new Vector2I(0, 0)).position).add(position);
        Vector2I p2 = new Vector2I(getPouch(new Vector2I(size(0) - 1, 0)).position).add(position).add(Pouch.width, Pouch.height);

        if (pos.moreX(p1) || pos.moreY(p1) || pos.lessX(p2) || pos.lessY(p2)) return;

        setSelectedChip((pos.getX() - p1.getX()) / (Pouch.width + Pouch.offset));

    }

    @Override
    public void draw() {
        GL11.glPushMatrix();
        GL11.glTranslated(position.getX(), position.getY(), 0);

        for (Pouch pouch : this) pouch.draw();

        GL11.glPopMatrix();
    }


}
