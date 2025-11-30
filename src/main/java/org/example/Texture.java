package org.example;

import org.newdawn.slick.opengl.TextureLoader;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

public class Texture {

    private org.newdawn.slick.opengl.Texture texture;

    public Texture(String path, String name) {
        this(path + "\\" + name);
    }

    public Texture(String both) {
//        try {
//            this.texture = TextureLoader.getTexture("PNG", new FileInputStream(new File()));
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
    }
}
