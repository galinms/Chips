package org.example.chip;

import org.example.field.pouch.EnergyPoint;
import org.example.field.pouch.PointPosition;

public class Connection {

    public PointPosition pointPosition1;
    public PointPosition pointPosition2;

    public EnergyPoint point1;
    public EnergyPoint point2;

    public boolean isActive = false;

    public Connection(PointPosition pointPosition1, PointPosition pointPosition2) {
        this.pointPosition1 = pointPosition1;
        this.pointPosition2 = pointPosition2;
    }

    public Connection(Connection connection) {
        this(connection.pointPosition1, connection.pointPosition2);
    }

    public boolean isConnected(PointPosition pointPosition1, PointPosition pointPosition2) {
        return (pointPosition1 == this.pointPosition1 && pointPosition2 == this.pointPosition2) || (pointPosition1 == this.pointPosition2 && pointPosition2 == this.pointPosition1);
    }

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
        if (point1 == (point)) return point2;
        return point1;
    }

}
