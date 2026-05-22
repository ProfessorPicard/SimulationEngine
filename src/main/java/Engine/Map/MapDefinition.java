package Engine.Map;

import Engine.Utility.DoubleBuffer;

public class MapDefinition {

    public DoubleBuffer<byte[]> tileGrid;

    public DoubleBuffer<float[]> fluidGrid;
    public DoubleBuffer<float[]> gasGrid;
    public DoubleBuffer<float[]> tempGrid;
    public DoubleBuffer<float[]> healthGrid;

    public int mapSize;
    public int mapWidth;
    public int mapHeight;

    public MapDefinition(int width, int height) {
        mapSize = width * height;
        mapWidth = width;
        mapHeight = height;

        tileGrid = new DoubleBuffer<>(new byte[mapSize], new byte[mapSize]);
        fluidGrid = new DoubleBuffer<>(new float[mapSize], new float[mapSize]);
        gasGrid = new DoubleBuffer<>(new float[mapSize], new float[mapSize]);
        tempGrid = new DoubleBuffer<>(new float[mapSize], new float[mapSize]);
        healthGrid = new DoubleBuffer<>(new float[mapSize], new float[mapSize]);

//        byte[] terrain = tileGrid.current;
//        float[] fluid = fluidGrid.current;
//        float[] gas = gasGrid.current;

        for (int i = 0; i < mapSize; i++) {
            int x = i % width;
            int y = i / width;

            tileGrid.current[i] = 0;
            fluidGrid.current[i]  = 0f;
            gasGrid.current[i]   = 0f;

            if (y < 300) {
                tileGrid.current[i] = 1; // Solid Dirt
            }

//            if (y >= 400 && y <= 500 && x >= 100 && x <= 400) {
//                tileGrid.current[i] = 2;    // Water ID
//                fluidGrid.current[i]  = 5.0f; // 5kg mass
//            }

            if (y >= 700 && y <= 800 && x >= 200 && x <= 300) {
                tileGrid.current[i] = 3;    // Oxygen ID
                gasGrid.current[i] = 1.2f; // 1.2kg mass
            }
        }

        tileGrid.next = tileGrid.current;
        fluidGrid.next = fluidGrid.current;
        gasGrid.next = gasGrid.current;
    }

    public void swapAllBuffers() {
        tileGrid.Swap();
        fluidGrid.Swap();
        gasGrid.Swap();
        tempGrid.Swap();
        healthGrid.Swap();
    }

}
