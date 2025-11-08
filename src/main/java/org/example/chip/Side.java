package org.example.chip;

import com.yellog.vector.vector2.Vector2I;

public enum Side {

    left(-1, 0), right(1, 0), up(0, -1), down(0, 1);

    public final Vector2I d;

    Side(int dx, int dy) {
        d = new Vector2I(dx, dy);
    }

    public Side reverse() {
        return reverse(this);
    }

    public static Side reverse(Side side) {
        return switch (side) {
            case left -> right;
            case right -> left;
            case up -> down;
            case down -> up;
        };
    }

}
