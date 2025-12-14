package io.github.some_example_name.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.ScreenUtils;

import io.github.some_example_name.Main;
import io.github.some_example_name.components.MovingBackground;
import io.github.some_example_name.components.PointCounter;
import io.github.some_example_name.components.TextButton;

public class ScreenRestart  implements Screen {
    Main main;
    TextButton buttonRestart;
    MovingBackground background;
    PointCounter pointCounter;
    TextButton buttonMenu;

    int gamePoints;
    public  ScreenRestart(Main main){
        this.main = main;

        buttonRestart = new TextButton(100, 400, "Restart");
        background = new MovingBackground("MovingBackground/restart_bg.png");
        buttonMenu = new TextButton(100,150,"Menu");
        pointCounter = new PointCounter(750, 530);
    }
    @Override
    public void show() {

    }

    @Override
    public void render(float delta) {
        ScreenUtils.clear(1f, 0f, 0f, 1f);
        main.camera.update();
        main.batch.setProjectionMatrix(main.camera.combined);
        main.batch.begin();
        if (Gdx.input.justTouched()){
            Vector3 touch = main.camera.unproject(new Vector3(Gdx.input.getX(), Gdx.input.getY(),0));
            if ( buttonRestart.isHit((int) touch.x, (int) touch.y)){
                main.setScreen(main.screenGame);
            }

        }
        if (Gdx.input.justTouched()){
            Vector3 touch = main.camera.unproject(new Vector3(Gdx.input.getX(), Gdx.input.getY(),0));
            if ( buttonMenu.isHit((int) touch.x, (int) touch.y)){
                main.setScreen(main.screenMenu);

            }

        }



        background.draw(main.batch);

        buttonRestart.draw(main.batch);
        pointCounter.draw(main.batch, gamePoints);
        buttonMenu.draw(main.batch);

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
        background.dispose();
        buttonRestart.dispose();
        pointCounter.dispose();
    }
}
