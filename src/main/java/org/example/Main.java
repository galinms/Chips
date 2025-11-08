package org.example;

import org.lwjgl.LWJGLException;

public class Main {
    public static void main(String[] args) throws LWJGLException {
        Core.core.load();
        Core.core.start();
    }
}