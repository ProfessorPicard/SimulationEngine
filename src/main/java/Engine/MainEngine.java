package Engine;

import Engine.Rendering.RenderEngine;
import Engine.Simulation.SimulationEngine;
import Engine.Map.MapDefinition;

public class MainEngine implements Runnable {

    public static final double TARGET_TICK_RATE = 60;
    public static final double TIME_BETWEEN_TICKS = 1_000_000_000.0 / TARGET_TICK_RATE;

    private boolean running = false;
    private int tickCount = 0;
    private long lastTickReportTime = System.nanoTime();
    private int currentTPS = 60;

    private final MapDefinition map;
    private final SimulationEngine simEngine;
    private final RenderEngine renderEngine;

    public MainEngine(SimulationEngine simEngine,
                      RenderEngine renderEngine,
                      MapDefinition map) {
        this.map = map;
        this.renderEngine = renderEngine;
        this.simEngine = simEngine;
    }

    @Override
    public void run() {
        simEngine.initialiseWorldChunks();
        running = true;

        double lastUpdateTime = System.nanoTime();
        double accumlator = 0;

        while (running) {
            long currentTime = System.nanoTime();
            double elapsedTime = currentTime - lastUpdateTime;
            lastUpdateTime = currentTime;

            accumlator += elapsedTime;

            while(accumlator >= TIME_BETWEEN_TICKS) {
                simEngine.simulationTick();
                tickCount++;
                accumlator -= TIME_BETWEEN_TICKS;
            }

            if(currentTime - lastTickReportTime >= 1_000_000_000L) {
                currentTPS = tickCount;

                System.out.println("Engine Health | TPS: " + currentTPS + " / 60");
                tickCount = 0;
                lastTickReportTime = currentTime;
            }

            renderEngine.render();
            renderEngine.updateLwjglDisplay();

            try {
                Thread.sleep(1);
            } catch (InterruptedException e) {
                running = false;
            }
        }
    }

}
