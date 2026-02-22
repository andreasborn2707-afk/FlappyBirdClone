package mein.spiel.core;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Rectangle;

public class Pipe
{
    public TextureRegion texturePipeTop;
    public TextureRegion texturePipeBottom;
    public Rectangle boundsscore;
    public Rectangle boundsPipeTop;
    public Rectangle boundsPipeBottom;


    public Pipe(String texturePath, float x, float y, float width, float height, float GapHeight){
        texturePipeTop = new TextureRegion(new Texture(texturePath));
        texturePipeBottom = new TextureRegion(new Texture(texturePath));

        texturePipeBottom.flip(false, true);
        boundsPipeTop = new Rectangle(x,y + (GapHeight / 2) + (((height - GapHeight) / 2) / 2), width, (height - GapHeight) / 2);
        boundsPipeBottom = new Rectangle(x,y - (GapHeight / 2) - (((height - GapHeight) / 2) / 2), width, (height - GapHeight) / 2);
        boundsscore = new Rectangle(x,y,width,height);
    }






    public void draw(SpriteBatch batch){

        batch.draw(texturePipeTop, boundsPipeTop.x, boundsPipeTop.y, boundsPipeTop.width, boundsPipeTop.height);

        batch.draw(texturePipeBottom, boundsPipeBottom.x, boundsPipeBottom.y, boundsPipeBottom.width, boundsPipeBottom.height);

        boundsscore.x -= 1f;
        boundsPipeBottom.x -= 1f;
        boundsPipeTop.x -= 1f;

    }

    public void dispose(){


        texturePipeTop.getTexture().dispose();
        texturePipeBottom.getTexture().dispose();
    }
}
