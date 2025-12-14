package io.github.some_example_name.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.ScreenUtils;

import io.github.some_example_name.Main;
import io.github.some_example_name.components.MovingBackground;
import io.github.some_example_name.components.TextButton;

public class ScreenMenu implements Screen {
    MovingBackground background;
    Main main;
    TextButton buttonStart;
    TextButton buttonExit;
    public ScreenMenu(Main main){
        this.main = main;
        buttonStart = new TextButton(100, 400, "Start");
        buttonExit = new TextButton(100,150,"Exit");
        background = new MovingBackground("MovingBackground/restart_bg.png");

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
        if (Gdx.input.justTouched()) {
            Vector3 touch = main.camera.unproject(new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0));
            if (buttonStart.isHit((int) touch.x, (int) touch.y)) {
                main.setScreen(main.screenDifficulty);

            }

        }
        if (Gdx.input.justTouched()) {
            Vector3 touch = main.camera.unproject(new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0));
            if (buttonExit.isHit((int) touch.x, (int) touch.y)) {
                Gdx.app.exit();

            }

        }


        background.draw(main.batch);
        buttonStart.draw(main.batch);
        buttonExit.draw(main.batch);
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
        buttonStart.dispose();
        buttonExit.dispose();
    }
}
