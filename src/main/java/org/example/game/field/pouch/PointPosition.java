package org.example.game.field.pouch;

import com.yellog.point.point2.Point2I;

public enum PointPosition {

    lu(-1, -1),
    up(0, -1),
    ru(1, -1),
    left(-1, 0),
    center(0, 0),
    right(1, 0),
    ld(-1, 1),
    down(0, 1),
    rd(1, 1)
    ;

    public final Point2I point;

    PointPosition(int dx, int dy) {
        point = new Point2I(dx, dy);
    }

}
