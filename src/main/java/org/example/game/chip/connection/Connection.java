package org.example.game.chip.connection;

import com.yellog.point.point2.Point2I;
import org.example.Texture;
import org.example.game.chip.Chip;
import org.example.game.field.field.Link;
import org.example.game.field.pouch.EnergyPoint;
import org.example.game.field.pouch.PointPosition;

import java.util.*;

import static com.yellog.Utils.xEquals;

public class Connection {

    public final PointPosition pointPosition1;
    public final PointPosition pointPosition2;

    public EnergyPoint point1;
    public EnergyPoint point2;

    public boolean isActive = false;

    public Link link = null;

    private final Texture.Region region, activeRegion;

    public Connection(PointPosition pointPosition1, PointPosition pointPosition2) {
        this.pointPosition1 = pointPosition1;
        this.pointPosition2 = pointPosition2;

        if (xEquals(pointPosition1, pointPosition2, PointPosition.left, PointPosition.up)) {
            activeRegion = left_up_active;
            region = left_up;
        } else if (xEquals(pointPosition1, pointPosition2, PointPosition.right, PointPosition.down)) {
            activeRegion = right_down_active;
            region = right_down;
        } else if (xEquals(pointPosition1, pointPosition2, PointPosition.right, PointPosition.up)) {
            activeRegion = right_up_active;
            region = right_up;
        } else if (xEquals(pointPosition1, pointPosition2, PointPosition.left, PointPosition.down)) {
            activeRegion = left_down_active;
            region = left_down;
        } else if (xEquals(pointPosition1, pointPosition2, PointPosition.lu, PointPosition.down)) {
            activeRegion = lu_down_active;
            region = lu_down;
        } else if (xEquals(pointPosition1, pointPosition2, PointPosition.rd, PointPosition.up)) {
            activeRegion = rd_up_active;
            region = rd_up;
        } else if (xEquals(pointPosition1, pointPosition2, PointPosition.lu, PointPosition.rd)) {
            activeRegion = lu_rd_active;
            region = lu_rd;
        } else if (xEquals(pointPosition1, pointPosition2, PointPosition.lu, PointPosition.right)) {
            activeRegion = lu_right_active;
            region = lu_right;
        } else if (xEquals(pointPosition1, pointPosition2, PointPosition.left, PointPosition.rd)) {
            activeRegion = left_rd_active;
            region = left_rd;
        } else if (xEquals(pointPosition1, pointPosition2, PointPosition.left, PointPosition.ru)) {
            activeRegion = left_ru_active;
            region = left_ru;
        } else if (xEquals(pointPosition1, pointPosition2, PointPosition.ld, PointPosition.right)) {
            activeRegion = ld_right_active;
            region = ld_right;
        } else if (xEquals(pointPosition1, pointPosition2, PointPosition.ld, PointPosition.ru)) {
            activeRegion = ld_ru_active;
            region = ld_ru;
        } else if (xEquals(pointPosition1, pointPosition2, PointPosition.ru, PointPosition.down)) {
            activeRegion = ru_down_active;
            region = ru_down;
        } else if (xEquals(pointPosition1, pointPosition2, PointPosition.ld, PointPosition.up)) {
            activeRegion = ld_up_active;
            region = ld_up;
        } else if (xEquals(pointPosition1, pointPosition2, PointPosition.up, PointPosition.down)) {
            activeRegion = up_down_active;
            region = up_down;
        } else if (xEquals(pointPosition1, pointPosition2, PointPosition.left, PointPosition.right)) {
            activeRegion = left_right_active;
            region = left_right;
        } else if (xEquals(pointPosition1, pointPosition2, PointPosition.lu, PointPosition.center)) {
            activeRegion = lu_center_active;
            region = lu_center;
        } else if (xEquals(pointPosition1, pointPosition2, PointPosition.rd, PointPosition.center)) {
            activeRegion = rd_center_active;
            region = rd_center;
        } else if (xEquals(pointPosition1, pointPosition2, PointPosition.ld, PointPosition.center)) {
            activeRegion = ld_center_active;
            region = ld_center;
        } else if (xEquals(pointPosition1, pointPosition2, PointPosition.ru, PointPosition.center)) {
            activeRegion = ru_center_active;
            region = ru_center;
        } else if (xEquals(pointPosition1, pointPosition2, PointPosition.up, PointPosition.center)) {
            activeRegion = up_center_active;
            region = up_center;
        } else if (xEquals(pointPosition1, pointPosition2, PointPosition.down, PointPosition.center)) {
            activeRegion = down_center_active;
            region = down_center;
        } else if (xEquals(pointPosition1, pointPosition2, PointPosition.right, PointPosition.center)) {
            activeRegion = right_center_active;
            region = right_center;
        } else if (xEquals(pointPosition1, pointPosition2, PointPosition.left, PointPosition.center)) {
            activeRegion = left_center_active;
            region = left_center;
        } else {
            region = Chip.textures.baseRegion;
            activeRegion = Chip.textures.baseRegion;
        }

    }

    public Connection(Connection connection) {
        this.pointPosition1 = connection.pointPosition1;
        this.pointPosition2 = connection.pointPosition2;
        this.region = connection.region;
        this.activeRegion = connection.activeRegion;
    }

    public boolean isConnected(PointPosition pointPosition1, PointPosition pointPosition2) {
        return (pointPosition1 == this.pointPosition1 && pointPosition2 == this.pointPosition2) || (pointPosition1 == this.pointPosition2 && pointPosition2 == this.pointPosition1);
    }

    public void draw() {
        Chip.textures.draw(isActive ? activeRegion : region);
    }

    public Set<Chip> update(EnergyPoint point) {
        if (isActive) return new HashSet<>();
        isActive = true;
        return getOtherPoint(point).update();
    }

    private static final Texture.Region
            left_up = new Texture.Region(new Point2I(4, 4), new Point2I(50, 6), new Point2I(22, 22)),
            left_up_active = new Texture.Region(new Point2I(4, 4), new Point2I(72, 6), new Point2I(22, 22)),
            right_down = new Texture.Region(new Point2I(24, 24), new Point2I(50, 6), new Point2I(22, 22)),
            right_down_active = new Texture.Region(new Point2I(24, 24), new Point2I(72, 6), new Point2I(22, 22)),
            right_up = new Texture.Region(new Point2I(24, 4), new Point2I(130, 92), new Point2I(22, 22)),
            right_up_active = new Texture.Region(new Point2I(24, 4), new Point2I(152, 92), new Point2I(22, 22)),
            left_down = new Texture.Region(new Point2I(4, 24), new Point2I(130, 92), new Point2I(22, 22)),
            left_down_active = new Texture.Region(new Point2I(4, 24), new Point2I(152, 92), new Point2I(22, 22)),
            lu_down = new Texture.Region(new Point2I(4, 4), new Point2I(178, 0), new Point2I(22, 42)),
            lu_down_active = new Texture.Region(new Point2I(4, 4), new Point2I(178, 42), new Point2I(22, 42)),
            rd_up = new Texture.Region(new Point2I(24, 4), new Point2I(178, 0), new Point2I(22, 42)),
            rd_up_active = new Texture.Region(new Point2I(24, 4), new Point2I(178, 42), new Point2I(22, 42)),
            lu_rd = new Texture.Region(new Point2I(4, 4), new Point2I(46, 72), new Point2I(42, 42)),
            lu_rd_active = new Texture.Region(new Point2I(4, 4), new Point2I(88, 72), new Point2I(42, 42)),
            lu_right = new Texture.Region(new Point2I(4, 4), new Point2I(94, 28), new Point2I(42, 22)),
            lu_right_active = new Texture.Region(new Point2I(4, 4), new Point2I(136, 28), new Point2I(42, 22)),
            left_rd = new Texture.Region(new Point2I(4, 24), new Point2I(94, 28), new Point2I(42, 22)),
            left_rd_active = new Texture.Region(new Point2I(4, 24), new Point2I(136, 28), new Point2I(42, 22)),
            left_ru = new Texture.Region(new Point2I(4, 4), new Point2I(94, 6), new Point2I(42, 22)),
            left_ru_active = new Texture.Region(new Point2I(4, 4), new Point2I(136, 6), new Point2I(42, 22)),
            ld_right = new Texture.Region(new Point2I(4, 24), new Point2I(94, 6), new Point2I(42, 22)),
            ld_right_active = new Texture.Region(new Point2I(4, 24), new Point2I(136, 6), new Point2I(42, 22)),
            ld_ru = new Texture.Region(new Point2I(4, 4), new Point2I(4, 51), new Point2I(42, 42)),
            ld_ru_active = new Texture.Region(new Point2I(4, 4), new Point2I(4, 93), new Point2I(42, 42)),
            ru_down = new Texture.Region(new Point2I(24, 4), new Point2I(134, 50), new Point2I(22, 42)),
            ru_down_active = new Texture.Region(new Point2I(24, 4), new Point2I(157, 50), new Point2I(22, 42)),
            ld_up = new Texture.Region(new Point2I(4, 4), new Point2I(134, 50), new Point2I(22, 42)),
            ld_up_active = new Texture.Region(new Point2I(4, 4), new Point2I(157, 50), new Point2I(22, 42)),
            up_down = new Texture.Region(new Point2I(24, 4), new Point2I(0, 51), new Point2I(2, 42)),
            up_down_active = new Texture.Region(new Point2I(24, 4), new Point2I(2, 51), new Point2I(2, 42)),
            left_right = new Texture.Region(new Point2I(4, 24), new Point2I(60, 0), new Point2I(42, 2)),
            left_right_active = new Texture.Region(new Point2I(4, 24), new Point2I(60, 2), new Point2I(42, 2)),
            lu_center = new Texture.Region(new Point2I(4, 4), new Point2I(46, 72), new Point2I(22, 22)),
            lu_center_active = new Texture.Region(new Point2I(4, 4), new Point2I(88, 72), new Point2I(22, 22)),
            rd_center = new Texture.Region(new Point2I(24, 24), new Point2I(46, 72), new Point2I(22, 22)),
            rd_center_active = new Texture.Region(new Point2I(24, 24), new Point2I(88, 72), new Point2I(22, 22)),
            ru_center = new Texture.Region(new Point2I(24, 4), new Point2I(4, 51), new Point2I(22, 22)),
            ru_center_active = new Texture.Region(new Point2I(24, 4), new Point2I(4, 93), new Point2I(22, 22)),
            ld_center = new Texture.Region(new Point2I(4, 24), new Point2I(4, 51), new Point2I(22, 22)),
            ld_center_active = new Texture.Region(new Point2I(4, 24), new Point2I(4, 93), new Point2I(22, 22)),
            up_center = new Texture.Region(new Point2I(24, 4), new Point2I(0, 51), new Point2I(2, 22)),
            up_center_active = new Texture.Region(new Point2I(24, 4), new Point2I(2, 51), new Point2I(2, 22)),

            down_center = new Texture.Region(new Point2I(24, 24), new Point2I(0, 51), new Point2I(2, 22)),
            down_center_active = new Texture.Region(new Point2I(24, 24), new Point2I(2, 51), new Point2I(2, 22)),

            left_center = new Texture.Region(new Point2I(4, 24), new Point2I(60, 0), new Point2I(22, 2)),
            left_center_active = new Texture.Region(new Point2I(4, 24), new Point2I(60, 2), new Point2I(22, 2)),
            right_center = new Texture.Region(new Point2I(24, 24), new Point2I(60, 0), new Point2I(22, 2)),
            right_center_active = new Texture.Region(new Point2I(24, 24), new Point2I(60, 2), new Point2I(22, 2));

    public boolean isConnect(PointPosition pointPosition) {
        return pointPosition == pointPosition1 || pointPosition == pointPosition2;
    }

    public PointPosition getOther(PointPosition pointPosition) {
        if (pointPosition == pointPosition1) return pointPosition2;
        return pointPosition1;
    }

    public EnergyPoint getPoint(PointPosition position) {
        if (pointPosition1.equals(position)) return point1;
        return point2;
    }

    public EnergyPoint getOtherPoint(EnergyPoint point) {
        if (point1 == point) return point2;
        return point1;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Connection that = (Connection) o;
        return isActive == that.isActive && pointPosition1 == that.pointPosition1 && pointPosition2 == that.pointPosition2 && Objects.equals(point1, that.point1) && Objects.equals(point2, that.point2) && Objects.equals(region, that.region) && Objects.equals(activeRegion, that.activeRegion);
    }

    @Override
    public int hashCode() {
        return Objects.hash(pointPosition1, pointPosition2, region, activeRegion);
    }
}
