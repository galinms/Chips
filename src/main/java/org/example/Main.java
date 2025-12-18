package org.example;

import org.example.game.Core;
import org.lwjgl.LWJGLException;

public class Main {
    public static void main(String[] args) throws LWJGLException {
        Core.core.load();
        EGLHelper.run(Core.core::run);

    }
}