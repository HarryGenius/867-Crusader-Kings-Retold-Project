package src;

import java.awt.Graphics;
import java.awt.Point;
import java.util.ArrayList;
import java.util.List;

public class Stage {
    Grid grid;
    List<Actor> actors = new ArrayList<>();
    Main main;

//-- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- Stage

    public Stage(Main main) {
        this.main = main;
        grid = new Grid(this, main);
         Spawner spawner = new Spawner(this);
        spawner.spawnActors();
        spawner.initializeTiles(40);
    }

//-- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- getRandomRow

    public int getRandomRow() {
        return (int)(Math.random() * 8);
    }

//-- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- getRandomCol

    public int getRandomCol() {
        return (int)(Math.random() * 15);
    }

//-- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- returnPlayerCount

    public int returnPlayerCount() {
        return actors.size();
    }

//-- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- removePlayer

    public void removePlayer(Actor actor) {
        if (actor == null) return;

        grid.diedToThemselves(actor); 
        actors.remove(actor);         
        if(main != null) main.decrementPlayerCount();
    }

//-- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- getActor

    public <T extends Actor> T getActor(int i, Class<T> type) {
        if (i < 0 || i >= actors.size()) return null;

        Actor a = actors.get(i);
        return type.isInstance(a) ? type.cast(a) : null;
    }

//-- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- paint

    public void paint(Graphics g, Point mouseLoc) {
        grid.paint(g, mouseLoc);

        for (Actor actor : actors) {
            actor.paint(g);
        }
    }
}
