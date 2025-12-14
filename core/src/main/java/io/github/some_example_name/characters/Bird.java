package io.github.some_example_name.characters;

import  static io.github.some_example_name.Main.SCR_HEIGHT;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;

public class Bird {
    int x, y;
    int speed;

    private float jumpHeight;
    private final int maxHeightOfJump = 200;
    private boolean jump = false;
    Texture[] framesArray;
    int frameCount;
    int width,height;


    public void fly() {
        if (y >= jumpHeight) {
            jump = false;
        }
        if (jump) {
            y += speed;
        } else {
            y -= speed;
        }
    }

    public void onClick() {
        jump = true;
        jumpHeight = maxHeightOfJump + y;
    }

    public Bird(int x, int y, int speed, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        framesArray = new Texture[]
            {
                new Texture("birdsTiles/bird0.png"),
                new Texture("birdsTiles/bird1.png"),
                new Texture("birdsTiles/bird2.png"),
            };

        this.speed = speed;

    }
    public boolean isInField() {
        if (y + height < 0) return false;
        if (y > SCR_HEIGHT) return false;
        return true;
    }


    public void draw(Batch batch) {
        int frameMultiplier = 10;
        batch.draw(framesArray[frameCount/ frameMultiplier], x,y ,width,height);
        if (frameCount++ == framesArray.length * frameMultiplier - 1){
            frameCount = 0;
        }
    }
    public void dispose(){
        for (Texture texture: framesArray){
            texture.dispose();
        }

    }

    public void setY(int y) {
        this.y = y;
    }
}


