package io.github.some_example_name.screens;

import static io.github.some_example_name.characters.Tube.setSpeed;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.ScreenUtils;

import io.github.some_example_name.Main;
import io.github.some_example_name.characters.Tube;
import io.github.some_example_name.components.MovingBackground;
import io.github.some_example_name.components.TextButton;

public class ScreenDifficulty implements Screen {
    Main main;
    MovingBackground background;
    Tube tube;
    Tube[] tubes;
    public TextButton buttonEasy;
    public TextButton buttonHard;

    public ScreenDifficulty(Main main) {
        this.main = main;
        buttonEasy = new TextButton(100, 400, "Easy");
        buttonHard = new TextButton(650, 400, "Hard");
        background = new MovingBackground("MovingBackground/restart_bg.png");


    }

    @Override
    public void show() {


    }

    @Override
    public void render ( float delta){
        ScreenUtils.clear(1f, 0f, 0f, 1f);
        main.camera.update();
        main.batch.setProjectionMatrix(main.camera.combined);
        main.batch.begin();
        if (Gdx.input.justTouched()) {
            Vector3 touch = main.camera.unproject(new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0));
            if (buttonEasy.isHit((int) touch.x, (int) touch.y)) {
                tube.setSpeed(10);
                main.setScreen(main.screenGame);

            } else if (buttonHard.isHit((int) touch.x, (int) touch.y)) {
                tube.setSpeed(30);
                main.setScreen(main.screenGame);
            }
        }



//        if (Gdx.input.justTouched()) {
//            Vector3 touch = main.camera.unproject(new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0));
//            if (buttonHard.isHit((int) touch.x, (int) touch.y)) {
//                tube.setSpeed(30);
//                main.setScreen(main.screenGame);
//
//            }
//        }
        background.draw(main.batch);
        buttonEasy.draw(main.batch);
        buttonHard.draw(main.batch);

        main.batch.end();


    }

    @Override
    public void resize ( int width, int height){

    }

    @Override
    public void pause () {

    }

    @Override
    public void resume () {

    }

    @Override
    public void hide () {

    }

    @Override
    public void dispose () {
        buttonHard.dispose();
        buttonEasy.dispose();
        background.dispose();

    }
}


