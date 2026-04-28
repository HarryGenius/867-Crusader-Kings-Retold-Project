package src;

import java.util.ArrayList;

public class Spawner {
    Stage stage;

    public Spawner(Stage stage) {
        this.stage = stage;
    }

    // Spawn all actors
    public void spawnActors() {
        // Pick random spawn cells
        Cell carolingianCell = stage.grid.cellAtColRow(stage.getRandomCol(), stage.getRandomRow());
        Cell umayyadCell = stage.grid.cellAtColRow(stage.getRandomCol(), stage.getRandomRow());
        Cell byzantineCell = stage.grid.cellAtColRow(stage.getRandomCol(), stage.getRandomRow());

        // Add actors to the stage
        stage.actors.add(new CarolingianEmpire(carolingianCell));
        stage.actors.add(new UmayyadCaliphate(umayyadCell));
        stage.actors.add(new ByzantineEmpire(byzantineCell));
    }

    // Initialize tiles for each actor
    public void initializeTiles(int tilesPerActor) {
        ArrayList<Cell> taken = new ArrayList<>();
        Cell check;

        for (Actor actor : stage.actors) {
            int count = 0;
            while (count < tilesPerActor) {
                check = stage.grid.cellAtColRow(stage.getRandomCol(), stage.getRandomRow());
                if (!taken.contains(check)) {
                    taken.add(check);
                    check.initOwner(actor);
                    count++;
                }
            }
        }
    }
}
