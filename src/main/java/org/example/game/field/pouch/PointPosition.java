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

    public PointPosition reverse() {
        return reverse(this);
    }

    public static PointPosition reverse(PointPosition pointPosition) {

        return switch (pointPosition) {
            case left -> right;
            case right -> left;
            case up -> down;
            case down -> up;
            case center -> center;
            case lu -> rd;
            case rd -> lu;
            case ld -> ru;
            case ru -> ld;
        };
    }

    public static PointPosition getPosition(Point2I point) {
        for (PointPosition pp : values()) if (pp.point.equals(point)) return pp;
        return center;
    }

}
