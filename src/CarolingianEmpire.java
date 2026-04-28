package src;
import java.awt.Color;

public class CarolingianEmpire extends Actor {
  public CarolingianEmpire(Cell inLoc) {
  loc = inLoc;
  count = 0;
  name = "Carolingian Empire";
  colorName = "Blue";
  color = new Color(26, 0, 212, 80);
  power = 10;
  tileInitCount = 40;
  firstMove = true;
  loc.claimCell(this);
  }
}
