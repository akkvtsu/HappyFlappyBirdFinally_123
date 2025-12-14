package io.github.some_example_name.characters;

import static io.github.some_example_name.Main.SCR_HEIGHT;
import static io.github.some_example_name.Main.SCR_WIDTH;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;

import java.util.Random;

import io.github.some_example_name.screens.ScreenGame;

public class Tube {
    Texture textureUpperTube;
    Texture textureDownTube;

    boolean  isPointReceived;
    ScreenGame screenGame;
    int gamePoints;

    Random random;

    int x, gapY;
    int distanceBetweenTubes;


    final int width = 200;
    final int height = 700;
    int gapHeight = 400;
    int padding = 100;
    static int speed = 10;
    static Tube tube;
    public void setPointReceived() {
        isPointReceived = true;
    }
    public static void setSpeed(int speed)
    {

        tube.speed = speed;
    }


    public boolean isHit(Bird bird){
        // bird.y == gapY - gapHeight / 2 && bird.x + bird.width == x && bird.x == x + width

        if (bird.y <= gapY - gapHeight / 2 && bird.x + bird.width >= x && bird.x <= x) {
            return true;
        }
        if (bird.y + bird.height >= gapY + gapHeight / 2 && bird.x + bird.width >= x && bird.x <= x + width) {
            return true;
        }
        return false;
    }
    public Tube(int tubeCount, int tubeIdx) {
        random = new Random();

        gapY = gapHeight / 2 + padding + random.nextInt(SCR_HEIGHT - 2 * (padding + gapHeight / 2));
        distanceBetweenTubes = (SCR_WIDTH + width) / (tubeCount - 1);
        x = distanceBetweenTubes * tubeIdx + SCR_WIDTH;

        textureUpperTube = new Texture("tubes/tube_flipped.png");
        textureDownTube = new Texture("tubes/tube.png");
        isPointReceived = false;
    }
    public boolean needAddPoint(Bird bird) {
        return bird.x > x + width && !isPointReceived;

    }

    public void draw(Batch batch) {
        batch.draw(textureUpperTube, x, gapY + gapHeight / 2, width, height);
        batch.draw(textureDownTube, x, gapY - gapHeight / 2 - height, width, height);
    }

    public void move() {
        x -= speed;
        if (x < -width) {
            isPointReceived = false;
            x = SCR_WIDTH + distanceBetweenTubes;
            gapY = gapHeight / 2 + padding + random.nextInt(SCR_HEIGHT - 2 * (padding + gapHeight / 2));
        }
    }

    public void dispose() {
        textureDownTube.dispose();
        textureUpperTube.dispose();
    }

}
