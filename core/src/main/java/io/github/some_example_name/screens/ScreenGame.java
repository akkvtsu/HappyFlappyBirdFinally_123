package io.github.some_example_name.screens;

import static io.github.some_example_name.Main.SCR_HEIGHT;
import static io.github.some_example_name.Main.SCR_WIDTH;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.ScreenUtils;

import io.github.some_example_name.Main;
import io.github.some_example_name.characters.Bird;
import io.github.some_example_name.characters.Tube;
import io.github.some_example_name.components.MovingBackground;
import io.github.some_example_name.components.PointCounter;

public class ScreenGame implements Screen {
    final int pointCounterMarginTop = 60;
    final int pointCounterMarginRight = 400;
    Main main;

    Bird bird;
    int tubeCount = 3;
    Tube[] tubes;
    Tube tube;

//    public int speed;




    PointCounter pointCounter;
    MovingBackground background;
    boolean isGameOver;
    public  int gamePoints;
    ScreenDifficulty screenDifficulty;


    public ScreenGame(Main main) {
        this.main = main;
        initTubes();
        background = new MovingBackground("MovingBackground/game_bg.png");
        screenDifficulty = new ScreenDifficulty(main);
        bird = new Bird(20, 0, 10, 250, 200);
        pointCounter = new PointCounter(SCR_WIDTH - pointCounterMarginRight, SCR_HEIGHT - pointCounterMarginTop);

    }

    @Override
    public void show() {
        gamePoints = 0;
        isGameOver = false;
        bird.setY(SCR_HEIGHT / 2);
        initTubes();

    }



    @Override
    public void render(float delta) {
        if (isGameOver) {
            main.screenRestart.gamePoints = gamePoints;
            main.setScreen(main.screenRestart);
        }




        if (Gdx.input.justTouched()) {
            bird.onClick();
        }
        background.move();

        bird.fly();
        if (!bird.isInField()) {
            System.out.println("not in field");
            main.screenRestart.gamePoints = gamePoints;
            main.setScreen(main.screenRestart);
            isGameOver = true;
        }




        for (Tube tube : tubes) {
//                    if (gamePoints >= 3){
//
//                     tube.setSpeed(15);
//                }

            tube.move();
            if (tube.isHit(bird)) {
                System.out.println("hit");
                isGameOver = true;
            } else if (tube.needAddPoint(bird)) {
                gamePoints += 1;
                tube.setPointReceived();
                System.out.println(gamePoints);
            }

        }


        ScreenUtils.clear(0.15f, 0.15f, 0.2f, 1f);
        main.camera.update();
        main.batch.setProjectionMatrix(main.camera.combined);
        main.batch.begin();

        background.draw(main.batch);
        bird.draw(main.batch);
        for (Tube tube : tubes) tube.draw(main.batch);
        pointCounter.draw(main.batch, gamePoints);



        main.batch.end();


    }


    @Override
    public void resize(int width, int height) {

    }

    @Override
    public void pause() {

    }

    @Override
    public void resume() {

    }

    @Override
    public void hide() {

    }

    @Override
    public void dispose() {

        bird.dispose();
        background.dispose();
        pointCounter.dispose();
        screenDifficulty.buttonHard.dispose();
        for (int i = 0; i < tubeCount; i++) {
            tubes[i].dispose();
        }
    }

    void initTubes() {
        tubes = new Tube[tubeCount];
        for (int i = 0; i < tubeCount; i++) {
            tubes[i] = new Tube(tubeCount, i);
        }

    }
}
