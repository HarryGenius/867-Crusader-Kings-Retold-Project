package src;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Point;
import java.util.List;

public class Grid {
    Cell[][] cells = new Cell[8][15];
    Stage stage;
    Main main;

//-- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- Grid

    public Grid(Stage stage, Main main) {
        this.stage = stage;
        this.main = main;

        for (int row = 0; row < cells.length; row++) {
            for (int col = 0; col < cells[row].length; col++) {
                cells[row][col] = new Cell(10 + Cell.size * col, 10 + Cell.size * row, new Color(0,0,0,0), stage);
            }
        }
    }

//-- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- getCellAt

    public Cell getCellAt(Point p) {
        if (p == null) return null;

        int col = (p.x - 10) / Cell.size;
        int row = (p.y - 10) / Cell.size;

        try {
            return cells[row][col];
        } 
        
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Click outside grid");
        }

        return null;
    }

//-- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- paint

    public void paint(Graphics g, Point mouseLoc) {
        int x = main.returnTurn();
        int baseX = 610;
        int count = 1;
        Actor current = stage.<Actor>getActor(x, Actor.class);

            if (current != null) {
                g.drawString("Current: " + current.name, baseX, 30);
            }

            List<? extends Actor> actorView = stage.actors; 
            for (Actor a : actorView) {
                if (a != null) {
                    int baseY = 30 + (count - 1) * 80;
                    count++;

                    if (a != null) {
                        g.drawString(a.name + " ( " + a.colorName + " )", baseX, baseY + 30);
                        g.drawString("Power " + a.power, baseX, baseY + 50);
                        g.drawString("Tile Count " + a.count, baseX, baseY + 70);
                    }
                }
            }
        
            

        for(int i=0; i<cells.length; i++) {
            for(int j=0; j<cells[i].length; j++) {
                cells[i][j].paintHover(g, mouseLoc);
            }
        }
    }

//-- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- handleClick

    public void handleClick(Point mouseLoc, Stage stage, int i) {
        Cell clicked = getCellAt(mouseLoc);

        if(clicked == null){
            System.out.println("Ignoring the click");
            main.incrementPlayerTurn();
            return;
        }

        Actor a = stage.<Actor>getActor(i, Actor.class);

        if (a != null) {
            clicked.claimCell(a);
        }
    }

//-- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- diedToThemselves

    public void diedToThemselves(Actor a) {
        for (int i = 0; i < cells.length; i++) {
        for (int j = 0; j < cells[i].length; j++) {
            Cell cell = cells[i][j];
            Actor owner = cell.getOwner(Actor.class);

                if (owner != null && owner == a) {
                    cell.remove();
                }
            }
        }
    }

//-- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- cellAtColRow

    public Cell cellAtColRow(int c, int r) {
        return cells[r][c];
    }
}
