package org.example.game.chip;

import com.yellog.point.point2.Point2I;
import org.example.Main;
import org.example.EGL;
import org.example.Texture;
import org.example.game.chip.connection.Connection;
import org.example.game.chip.connection.LogicConnection;
import org.example.game.field.pouch.PointPosition;
import org.example.game.field.pouch.Pouch;
import org.lwjgl.opengl.GL11;

import java.util.List;

public class LogicChip extends Chip {

    public final Connection output;

    public final Mode mode;

    public LogicChip(List<PointPosition> inputs, PointPosition output, Mode mode) {
        if (inputs.size() != mode.inputs) throw new IllegalArgumentException("inputs count != mode inputs count");
        for (PointPosition pp : inputs) if (pp == output) throw new IllegalArgumentException("input cannot be output");
        this.output = new LogicConnection(output);
        ((LogicConnection) this.output).mode = LogicConnection.Mode.output;
        this.mode = mode;
        addConnection(this.output);
        for (PointPosition pp : inputs) {
            LogicConnection lc = new LogicConnection(pp);
            addConnection(lc);
            lc.mode = LogicConnection.Mode.input;
        }
    }

    public LogicChip(LogicChip chip) {
        this.output = Factory.copyConnection(chip.output);
        ((LogicConnection) this.output).mode = LogicConnection.Mode.output;
        addConnection(output);
        this.mode = chip.mode;
        for (Connection c : chip.connections) if (c != chip.output) {
            Connection lc = Factory.copyConnection(c);
            addConnection(lc);
            ((LogicConnection) lc).mode = LogicConnection.Mode.input;
        }
    }

    public boolean isMore1() {
        for (Connection connection : connections) if (connection != output && connection.point1.getConnections().size() > 1) return true;
        return false;
    }

    public boolean isForcedUpdate() {
        return mode == Mode.NOT || mode == Mode.ALL;
    }

    @Override
    public void addConnection(Connection connection) {
        if (!(connection instanceof LogicConnection lc)) return;
        super.addConnection(lc);
        lc.setChip(this);
    }

    public void update() {
        if (output.point1.link != null) output.point1.link.update();
    }

    public void updateR() {
        for (Connection connection : connections) if (connection != output && connection.link != null) connection.link.update();
    }

    public boolean condition() {
        return switch (mode) {
            case AND -> andCondition();
            case OR -> orCondition();
            case XOR -> xorCondition();
            case NOT -> notCondition();
            case ALL -> true;
        };
    }

    private boolean orCondition() {
        for (Connection c : connections) if (c != output && (c.link != null && c.link.isActive)) return true;
        return false;
    }

    private boolean andCondition() {
        boolean b = true;
        for (Connection c : getConnections()) if (c != output) b = b && (c.link != null && c.link.isActive);
        return b;
    }

    private boolean xorCondition() {
        int count = 0;
        for (Connection c : connections) if (c != output && (c.link != null && c.link.isActive)) count++;
        return count == 1;
    }

    private boolean notCondition() {
        for (Connection c : connections) if (c != output && (c.link != null && c.link.isActive)) return false;
        return true;
    }

    @Override
    public void draw() {
        if (isUp && !Main.game.mouseInfo.isButtonPress(0)) {
            down();
            return;
        }

        Point2I mouse = new Point2I(Main.game.mouseInfo.position);

        GL11.glPushMatrix();
        if (isUp) EGL.glTranslated(mouse.sub(Pouch.width / 2, Pouch.height / 2));

        textures.draw();

        for (Connection connection : connections) connection.draw();

        textures.draw(mode.region);

        GL11.glPopMatrix();
    }

    private static final Texture.Region
            and = new Texture.Region(new Point2I(9, 14), new Point2I(168, 178), new Point2I(32, 22)),
            or = new Texture.Region(new Point2I(9, 14), new Point2I(136, 178), new Point2I(32, 22)),
            not = new Texture.Region(new Point2I(9, 14), new Point2I(104, 178), new Point2I(32, 22)),
            xor = new Texture.Region(new Point2I(9, 14), new Point2I(72, 178), new Point2I(32, 22));

    public enum Mode {
        AND(2, and), OR(2, or), XOR(2, xor), NOT(1, not), ALL(0, and);

        public final int inputs;
        public final Texture.Region region;

        Mode(int inputs, Texture.Region region) {
            this.inputs = inputs;
            this.region = region;
        }

    }

    @Override
    public int hashCode() {
        return super.hashCode() + mode.hashCode();
    }


    @Override
    public String toString() {
        return "LogicChip{connections=" + connections + ", mode=" + mode + '}';
    }

}
