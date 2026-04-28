package src;

import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Point;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.JFrame;
import javax.swing.JPanel;

public class Main extends JFrame {
    int playerCount = 3;
    boolean ended = false;
    boolean playerDied = false;
    boolean menu = true;   
    Stage stage;      
    int playerTurn = 0;

//-- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- main

    public static void main(String[] args) {
        Main window = new Main();
        window.run();
    }

//-- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- Canvas Class

    class Canvas extends JPanel {
        Point lastClick = null;
        
        public Canvas() {
            setPreferredSize(new Dimension(790, 360));
            
            addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    if (menu) {
                        // Starting a new game
                        startGame();
                        repaint();
                        return;
                    }

                    if (!ended) {
                        stage.grid.handleClick(e.getPoint(), stage, playerTurn);
                        repaint();

                        if (playerDied) {
                            playerTurn = (playerTurn + 2) % playerCount;
                            playerDied = false;
                        } 
                        
                        else {
                            playerTurn = (playerTurn + 1) % playerCount;
                        }

                        if (playerCount <= 1) {
                            endGame();
                            repaint();
                        }
                    }
                }
            });
        }

        @Override
        public void paint(Graphics g) {
            int baseY = 80;
            int baseX = 50;

            if (menu) {

                if(!ended){

                g.drawString("== START MENU ==", 200, 50);
                g.drawString(" START Click to start", 200, 80);
                g.drawString("RULES", baseX, baseY);
                g.drawString("1. Press an opponents tile to attack and claim their tile, if you beat their army", baseX, baseY + 30);
                g.drawString("   (<= 0) their captured territories will rise up resulting in their GAME OVER", baseX, baseY + 50);
                g.drawString("2. Should you have insufficeint power (<= 0) when attacking your army will be", baseX, baseY + 80);
                g.drawString("   vanquished captured territories will and your captured territories will rise up", baseX, baseY + 100);
                g.drawString("   resulting in a GAME OVER", baseX, baseY + 120);
                g.drawString("3. Capturing an 'unaligned territory' (White tile) will be easier than capturing", baseX, baseY + 150);
                g.drawString("   an occupied territory and will result in growing your army's strength", baseX, baseY + 170);
                g.drawString("4. To regain your army's strength, clicking one of your own tiles will grow your", baseX, baseY + 200);
                g.drawString("   troop count", baseX, baseY + 220);
                g.drawString("5. The last player standing wins the game", baseX, baseY + 250);

                } 
                
                else {
                    Actor winner = stage.<Actor>getActor(0, Actor.class);

                    if (winner != null) {
                        g.drawString("== END MENU ==", 200, 50);
                        g.drawString("      " + winner.name + " Won", 200, 80);
                        g.drawString("   Click to restart", 200, 110);
                    }
                }

            } 
            
            else {
                stage.paint(g, getMousePosition());
            }
        }
    }

//-- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- decrementPlayerCount

    public void decrementPlayerCount() {
        playerCount--;
        playerDied = true;
    }

//-- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- returnTurn

    public int returnTurn(){
        return playerTurn;
    }

//-- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- incrementPlayerTurn

    public void incrementPlayerTurn(){
        playerTurn = (playerTurn - 1) % playerCount;
    }

//-- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- Main

    private Main() {
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Canvas canvas = new Canvas();
        this.setContentPane(canvas);
        this.pack();
        this.setVisible(true);
    }

//-- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- startGame

    private void startGame() {
        System.out.println("Starting new game...");
        stage = new Stage(this);
        playerCount = stage.actors.size();
        ended = false;
        menu = false;
    }

//-- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- endGame

    private void endGame() {
        System.out.println("End of the game!");
        ended = true;
        menu = true;
    }

//-- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- -- run

    public void run() {
        while (true) {
            repaint();
        }
    }
}
