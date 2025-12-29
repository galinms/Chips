package org.example;

import org.example.game.Core;
import org.lwjgl.LWJGLException;

public class Main {

    private static CoreManager manager;

    public static void main(String[] args) throws LWJGLException {
        load();

        manager = new CoreManager(new org.example.menus.main.Core(), Core.core);
        manager.setCurrentCore(1);

        EGLHelper.run(Main::update);
    }

    private static void load() throws LWJGLException {
        EGLHelper.settings.enableTextures2D = true;
        EGLHelper.settings.enableBlend = true;
        EGLHelper.settings.clearColor.set(100f, 100f, 100f);
        EGLHelper.load();
    }

    private static boolean update() {
        return manager.update();
    }

}