package org.example.redactor;

import org.example.Main;
import org.example.game.chip.Chip;

public class Core implements org.example.Core {

    Chip chip = null;

    public void setChip(Chip chip) {
        if (this.chip != null) return;
        this.chip = chip;
    }

    @Override
    public void load() {

    }

    @Override
    public void unload() {
        this.chip = null;
    }

    @Override
    public boolean update() {
        Main.game.update();
        return true;
    }
}
