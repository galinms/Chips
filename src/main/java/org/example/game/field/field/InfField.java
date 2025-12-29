package org.example.game.field.field;

import com.yellog.point.point2.Point2I;
import org.example.game.chip.Chip;
import org.example.game.chip.Factory;
import org.example.game.field.pouch.Pouch;

import java.util.ArrayList;
import java.util.List;

public class InfField extends Field {

    public InfField(Chip[]... chips) {
        super(chips);
    }

    public void mouseUpdate() {
        if (!isMousePositionIn()) return;

        Pouch pouch = getPouch(getPouchMouseId());
        if (!pouch.canUp) return;
        Chip chip = pouch.getChip();
        if (chip == null) return;

        Factory.copyChip(chip).up();
//        pouch.setChip(Factory.copyChip(chip));
    }

    @Override
    protected void setPouch() {
        for (int y = 0; y < size.getY(); y++) {
            List<Pouch> subList = new ArrayList<>();
            for (int x = 0; x < size.getX(); x++) subList.add(new Pouch(new Point2I(x, y), new Point2I(x * (Pouch.width + Pouch.offset), y * (Pouch.height + Pouch.offset))));
            pouch.add(subList);
        }
    }

    @Override
    public boolean dropChip(Chip chip) {
        return isMousePositionIn();
    }
}
