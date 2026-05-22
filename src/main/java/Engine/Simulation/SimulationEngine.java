package Engine.Simulation;

import Engine.Map.MapDefinition;

import java.util.ArrayList;
import java.util.List;

public class SimulationEngine {

    public record ChunkCoordinate(int cx, int cy) { }
    private final ChunkSimulator chunkSimulator;
    private final List<ChunkCoordinate> activeChunks = new ArrayList<>();

    private MapDefinition map;



    public SimulationEngine(MapDefinition map) {
        this.map = map;
        chunkSimulator = new ChunkSimulator(map);
    }

    public void initialiseWorldChunks() {
        activeChunks.clear();

        int chunksX = map.mapWidth / ChunkSimulator.CHUNK_SIZE;
        int chunksY = map.mapHeight / ChunkSimulator.CHUNK_SIZE;

        for(int cy = 0; cy < chunksY; cy++) {
            for(int cx = 0; cx < chunksX; cx++) {
                activeChunks.add(new ChunkCoordinate(cx, cy));
            }
        }
    }



    public void simulationTick() {
        //resolvePower();
        //resolveMachineLogic();

        activeChunks.parallelStream().forEach(chunk -> {
            tickChunk(chunk.cx, chunk.cy);
        });
    }

    private void tickChunk(int cx, int cy) {
        chunkSimulator.processOnChunk(cx, cy, this::updateTile);
        chunkSimulator.processOnChunk(cx, cy, this::updateFluids);
        chunkSimulator.processOnChunk(cx, cy, this::updateGasses);
        chunkSimulator.processOnChunk(cx, cy, this::updateTemperature);
        chunkSimulator.processOnChunk(cx, cy, this::updateHealth);

        map.swapAllBuffers();

    }

    private void updateTile(int index, int x, int y) {
        byte[] currentTiles = map.tileGrid.current;
        byte[] nextTiles = map.tileGrid.next;
    }

    private void updateFluids(int index, int x, int y) {
        float[] currentTiles = map.fluidGrid.current;
        float[] nextTiles = map.fluidGrid.next;
    }

    private void updateGasses(int index, int x, int y) {
        float[] currentTiles = map.gasGrid.current;
        float[] nextTiles = map.gasGrid.next;
    }

    private void updateTemperature(int index, int x, int y) {
        float[] currentTiles = map.tempGrid.current;
        float[] nextTiles = map.tempGrid.next;
    }

    private void updateHealth(int index, int x, int y) {
        float[] currentTiles = map.healthGrid.current;
        float[] nextTiles = map.healthGrid.next;
    }


}
