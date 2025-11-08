package org.example.field;

import com.yellog.vector.vector2.Vector2I;
import org.example.chip.Chip;
import org.example.chip.Side;
import org.lwjgl.opengl.GL11;

import java.util.List;

public class SelectField extends Field {

    private final Vector2I position = new Vector2I(0, 0);

    public SelectField(List<Chip> chips, Vector2I position) {
        super(new Vector2I(chips.size(), 1));

        setInput(new Vector2I(0, 0), Side.left);
        setOutput(new Vector2I(0, 0), Side.right);

        getPouch(new Vector2I(0, 0)).mode = Pouch.Mode.wire;

        this.position.set(position);

        for (int i = 0; i < chips.size(); i++) setChip(new Vector2I(i, 0), chips.get(i));

    }

    public boolean setChip(Vector2I position, Chip chip) {
        Pouch p = getPouch(position);
        if (p.chip != null && chip != null) return false;
        p.chip = chip;
        return true;
    }

    @Override
    public void draw() {
        GL11.glPushMatrix();
        GL11.glTranslated(position.getX(), position.getY(), 0);

        for (Pouch pouch : this) pouch.draw();

        GL11.glPopMatrix();
    }


}
