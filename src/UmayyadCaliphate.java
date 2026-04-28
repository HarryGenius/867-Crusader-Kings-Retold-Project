package src;
import java.awt.Color;

public class UmayyadCaliphate extends Actor {
  public UmayyadCaliphate(Cell inLoc) {
    loc = inLoc;
    count = 0;
    name = "Umayyad Caliphate";
    colorName = "Green";
    color = new Color(0, 150, 75, 100);
    power = 10;
    tileInitCount = 40;
    firstMove = true;
    loc.claimCell(this);
  }
}
