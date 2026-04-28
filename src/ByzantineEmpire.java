package src;
import java.awt.Color;

public class ByzantineEmpire extends Actor {
  public ByzantineEmpire(Cell inLoc) {
  loc = inLoc;
  count = 0;
  name = "Byzantine Empire";
  colorName = "Purple";
  color = new Color(70, 0, 90, 100);
  power = 10;
  tileInitCount = 40;
  firstMove = true;
  loc.claimCell(this);
  }
}
