package mein.spiel.core;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class Main extends ApplicationAdapter {
    private SpriteBatch batch;
    private PipeSpawner pipeSpawner;
    private Player player;
    private BitmapFont font;


    @Override
    public void create() {
        batch = new SpriteBatch();
        batch.enableBlending();
        player = new Player("FlappyBird.png", 100,200,19 * 4,14 * 4);
        pipeSpawner = new PipeSpawner();
        pipeSpawner.create();
        font = new BitmapFont();
        font.getData().setScale(2);


    }

    @Override
    public void render() {
        if(pipeSpawner.dead == false){
            float delta = Gdx.graphics.getDeltaTime();

            player.update(delta);

            if(Gdx.input.isKeyJustPressed(Input.Keys.SPACE)){
                player.jump();
            }
            ScreenUtils.clear(0.3f, 0.3f, 1f, 1f);
            batch.begin();
            player.draw(batch);
            pipeSpawner.draw(batch, player.bounds);
            font.draw(batch, "Score: " + pipeSpawner.score, 20, Gdx.graphics.getHeight()- 20);
            batch.end();
        }
        else{
            pipeSpawner.dead = true;
            create();

        }
    }

    @Override
    public void dispose() {
        if(pipeSpawner.dead == false) {
            batch.dispose();
            player.dispose();
            pipeSpawner.dispose();
            font.dispose();
        }


    }
}
