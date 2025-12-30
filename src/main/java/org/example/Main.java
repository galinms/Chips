package org.example;

import org.example.game.Core;
import org.lwjgl.LWJGLException;

public class Main {

    public static final org.example.redactor.Core redactor = new org.example.redactor.Core();
    public static final Core game = new Core();
    public static final org.example.menus.main.Core mainMenu = new org.example.menus.main.Core();

    public static void main(String[] args) throws LWJGLException {
        EGLHelper.settings.enableTextures2D = true;
        EGLHelper.settings.enableBlend = true;
        EGLHelper.settings.clearColor.set(100f, 100f, 100f);
        EGLHelper.core = new CoreManager(mainMenu, game, redactor);
        ((CoreManager) EGLHelper.core).setCurrentCore(1);
        EGLHelper.load();
        EGLHelper.run();
    }

}