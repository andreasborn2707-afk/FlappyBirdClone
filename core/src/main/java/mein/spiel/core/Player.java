package mein.spiel.core;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;

public class Player
{
    public Texture texture;
    public Rectangle bounds;

    public float velocityY = 0f;
    public float gravity = -700f;

    public Player(String texturePath, float x, float y, float width, float height){
        texture = new Texture(texturePath);
        bounds = new Rectangle(x,y,width,height);
    }

    public void update(float delta){
        velocityY += gravity * delta;

        bounds.y += velocityY * delta;

        if(bounds.y < 0) {
            bounds.y = 0;
            velocityY = 0;
        }
        if(bounds.y > 480 - ( 14 * 4)) {
            bounds.y = 480 - ( 14 * 4);

        }
    }

    public void jump(){
        velocityY = 300f;
    }


    public void draw(SpriteBatch batch){
        batch.draw(texture, bounds.x, bounds.y, bounds.width, bounds.height);
    }

    public void dispose(){
        texture.dispose();
    }
}
