package org.example;

import org.lwjgl.LWJGLException;

public class Main {
    public static void main(String[] args) throws LWJGLException {
        Core main = new Core();
        main.load();
        main.start();
    }
}