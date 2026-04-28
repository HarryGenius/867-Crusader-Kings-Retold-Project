package src;
import java.awt.Color;
import java.awt.Graphics;

public abstract class Actor {
  Color color;
  String name;
  Cell loc;
  int count;
  int power;
  int tileInitCount;
  boolean firstMove;
  String colorName;

//-- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- claimCell

  public void claimCell(){
    loc.claimCell(this);
  }

//-- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- increment

  public void increment() {
    count++;
  }

//-- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- decrement

  public void decrement() {
    count--;
  }

//-- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- paint

  public void paint(Graphics g) {
    //g.setColor(Color.WHITE);
    //g.fillRect(loc.x + 5, loc.y + 5, loc.width - 10, loc.height - 10);
    //g.setColor(Color.GRAY);
    //g.drawRect(loc.x + 5, loc.y + 5, loc.width - 10, loc.height - 10);
  }
}
