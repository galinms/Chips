package org.example;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class CoreManager {

    private final List<Core> cores = new ArrayList<>();

    private int currentCore = 0;
    private int nextCurrentCore = -1;

    public CoreManager(Core core) {
        this.cores.add(core);
        load();
    }

    public CoreManager(Core... cores) {
        this.cores.addAll(Arrays.asList(cores));
        load();
    }

    public void setCurrentCore(int num) {
        isIn(num);
        nextCurrentCore = num;
    }

    public Core getCurrentCore() {
        return cores.get(currentCore);
    }

    public Core getCore(int num) {
        isIn(num);
        return cores.get(num);
    }

    public boolean isInSize(int num) {
        return num >= 0 && num < cores.size();
    }

    private void isIn(int num) {
        if (!isInSize(num)) throw new IllegalArgumentException("num not in [0;" + cores.size() + "): " + num);
    }

    private void load() {
        getCurrentCore().load();
    }

    public boolean update() {
        boolean b = getCurrentCore().update();
        checkNextCore();
        return b;
    }

    private void checkNextCore() {
        if (nextCurrentCore == -1) return;
        currentCore = nextCurrentCore;
        nextCurrentCore = -1;
        load();

    }

}
