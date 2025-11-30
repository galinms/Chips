package org.example.field.field;

import org.example.chip.Chip;
import org.example.field.Pouch;

public class InfField extends Field {

    public InfField(Chip... chips) {
        super(chips);
    }

    public void mouseUpdate() {
        if (!isMousePositionIn()) return;

        Pouch pouch = getPouch(getPouchMouseId());
        Chip chip = pouch.getChip();
        if (chip == null) return;

        chip.up();
        pouch.setChip(new Chip(chip));
    }

    @Override
    public boolean dropChip(Chip chip) {
        return true;
    }
}
