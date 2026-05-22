package Engine.Simulation;

import Engine.Interfaces.ChunkProcessor;
import Engine.Map.MapDefinition;

public class ChunkSimulator {

    public static final int CHUNK_SIZE = 32;
    private MapDefinition map;

    public ChunkSimulator(MapDefinition map) {
        this.map = map;
    }

    public void processOnChunk(int chunkX, int chunkY, ChunkProcessor processor) {
        int startX = chunkX * CHUNK_SIZE;
        int startY = chunkY * CHUNK_SIZE;

        for(int localY = 0; localY < CHUNK_SIZE; localY++) {
            int globalY = startY + localY;
            int rowOffset = globalY * map.mapWidth;
            for(int localX = 0; localX < CHUNK_SIZE; localX++) {
                int globalX = startX + localX;
                int globalIndex = globalX + rowOffset;

                processor.Process(globalIndex, globalX, globalY);
            }
        }
    }

}
