package org.example.chip;

public class Connection {

    public Side side1;
    public Side side2;

    public boolean isActive = false;

    public Connection(Side side1, Side side2) {
        this.side1 = side1;
        this.side2 = side2;
    }

    public Connection(Connection connection) {
        this(connection.side1, connection.side2);
    }

    public boolean isConnected(Side side1, Side side2) {
        return (side1 == this.side1 && side2 == this.side2) || (side1 == this.side2 && side2 == this.side1);
    }

    public boolean isContains(Side side) {
        return side == side1 || side == side2;
    }

    public Side getOther(Side side) {
        if (side == side1) return side2;
        return side1;
    }

}
