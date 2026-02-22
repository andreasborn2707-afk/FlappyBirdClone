package mein.spiel.core;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;

import java.util.ArrayList;

public class PipeSpawner
{
    private ArrayList<Pipe> pipe;
    private float Gapheight = 150;
    public boolean[][] isPlayerInside;
    public int score = 0;
    public boolean dead = false;
    public void create(){
        pipe = new ArrayList<Pipe>();
        isPlayerInside = new boolean[6][3];
        for(int i = 0; i < 6; i++) {
            for (int j = 0; j < 3; j++) {
                isPlayerInside[i][j] = false;
            }
        }
        for (int i = 0; i < 6; i++) {
            pipe.add( new Pipe("pipeTop.png", 500 +  i * 320, MathUtils.random(-200f, -400f), (44 * 2) , ((480 * 2) + Gapheight) * 2, Gapheight));
        }
    }

    public void draw(SpriteBatch batch, Rectangle PlayerBounds){

        if(pipe.get(0).boundsPipeTop.x < -70f)
        {
            Pipe p = pipe.remove(0);
            p.dispose();
            pipe.add(new Pipe("pipeTop.png", pipe.get(4).boundsPipeTop.x + 320, MathUtils.random(-200f, -400f), (44 * 2) , ((480 * 2) + Gapheight) * 2, Gapheight));
        }

        for(int i = 0; i < 6; i++)
        {
            if(PlayerBounds.overlaps(pipe.get(i).boundsPipeTop)){
                if(!isPlayerInside[i][0]) {
                    isPlayerInside[i][0] = true;

                    dead = true;
                }
            }
            else {
                isPlayerInside[i][0] = false;
            }
            if(PlayerBounds.overlaps(pipe.get(i).boundsPipeBottom)){
                if(!isPlayerInside[i][1]) {
                    isPlayerInside[i][1] = true;
                    dead = true;
                }
            }
            else {
                isPlayerInside[i][1] = false;
            }
            if(PlayerBounds.overlaps(pipe.get(i).boundsscore)){
                if(!isPlayerInside[i][2]) {
                    isPlayerInside[i][2] = true;
                    score ++;
                }
            }
            else {
                isPlayerInside[i][2] = false;
            }
        }

        for (int i = 0; i < 6; i++) {

            pipe.get(i).draw(batch);
        }
    }

    public void dispose(){
        for (int i = 0; i < 6; i++) {
            pipe.get(6).dispose();
        }
    }
}
