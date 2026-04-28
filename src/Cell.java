package src;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Point;
import java.awt.Rectangle;

public class Cell extends Rectangle {
    static int size = 39;
    private Color color;
    private Actor owner; 
    Stage stage;

//-- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- Cell

    public Cell(int x, int y, Color color, Stage stage) {
        super(x, y, size, size);
        this.color = color;
        this.owner = null;
        this.stage = stage;
    }

//-- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- getRandomAttackValue
    
    private int getRandomAttackValue(int max) {
        return (int) (Math.random() * max);
    }

//-- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- initOwner

    public void initOwner(Actor actor) {
        if (actor == null) return;

        this.owner = actor;
        this.color = actor.color;
        actor.increment();
        actor.loc = this;
    }

//-- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- claimCell

    public void claimCell(Actor newOwner) {
        if (newOwner == null) return;

        if (owner == newOwner){
            owner.power += (getRandomAttackValue((owner.count)));
            return;
        } 

        if (newOwner.firstMove) {
            newOwner.firstMove = false;
            System.out.println(newOwner.power);
        }

        if (owner == null) {
            newOwner.power += (10 - getRandomAttackValue(5));
        }

        if (owner != null) {
            newOwner.power -= getRandomAttackValue(owner.power);
            owner.power -= getRandomAttackValue(newOwner.power);

            if (newOwner.power <= 0) {
                stage.removePlayer(newOwner);

                if (owner.power <= 0) {
                    stage.removePlayer(owner);
                }

                return;
            }

            if (owner.power <= 0) {
                stage.removePlayer(owner);
            } 
            
            else {
                owner.decrement();
                
                if (owner.count == 0) {
                    stage.removePlayer(owner);
                }
            }
        } 
        
        else {
            this.color = new Color(250,250,250,80);
        }

        if (stage.actors.contains(newOwner)) {
            newOwner.increment();
            this.owner = newOwner;
            this.color = newOwner.color;
            newOwner.loc = this;
            owner.power += (getRandomAttackValue((owner.count)));
        } 
            
        else {
            this.owner = null;
            this.color = new Color(250,250,250,80);;
        }
    }

//-- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- paintHover

    public void paintHover(Graphics g, Point mousePos) {
        if (mousePos != null && contains(mousePos)) {
            g.setColor(new Color(50,50,50,80));
        } 
        
        else {
            g.setColor(color);
        }

        g.fillRect(x, y, size, size);
        g.setColor(Color.BLACK);
        g.drawRect(x, y, size, size);
    }

//-- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- getColor

    public Color getColor() {
        return color;
    }

//-- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- remove

    public void remove() {
        this.owner = null;
        this.color = new Color(250,250,250,80);;
    }

//-- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- getOwner    

    public <T extends Actor> T getOwner(Class<T> type) {
    return type.isInstance(owner) ? type.cast(owner) : null;
}

//-- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- contains    

    @Override
    public boolean contains(Point p) {
        if (p != null) return super.contains(p);
        
        return false;
    }
}
