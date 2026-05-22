package Engine.Rendering;

import Engine.Map.MapDefinition;
import org.lwjgl.BufferUtils;

import java.nio.FloatBuffer;

import static org.lwjgl.glfw.GLFW.glfwPollEvents;
import static org.lwjgl.glfw.GLFW.glfwSwapBuffers;
import static org.lwjgl.opengl.GL33.*;

public class RenderEngine {

    private MapDefinition map;
    public static final float TILE_SIZE = 6f;
    private long windowId;

    public RenderEngine(MapDefinition map, long windowID) {
        this.map = map;
        this.windowId = windowID;
    }

    public void render() {
        int mapWidth = map.mapWidth;
        int mapHeight = map.mapHeight;

        byte[] tileGrid = map.tileGrid.current;
        float[] gasGrid = map.gasGrid.current;
        float[] fluidGrid = map.fluidGrid.current;
        float[] tempGrid = map.tempGrid.current;
        float[] healthGrid = map.healthGrid.current;

        glBindVertexArray(0);
        org.lwjgl.opengl.GL15.glBindBuffer(org.lwjgl.opengl.GL15.GL_ARRAY_BUFFER, 0);

        glDisable(GL_TEXTURE_2D);
        glDisable(GL_LIGHTING);
        glDisable(GL_DEPTH_TEST);

        // ORTHO PROJECTION
        glMatrixMode(GL_PROJECTION);
        glLoadIdentity();

        // Maps the matrix so that 1 unit in OpenGL = exactly 1 data cell in your array!
        // (0,0) is top-left, (512, 1024) is bottom-right.
        // We completely ignore pixels and tile sizes; OpenGL fits the grid to the window natively.
        glOrtho(0, map.mapWidth, map.mapHeight, 0, -1, 1);

        glMatrixMode(GL_MODELVIEW);
        glLoadIdentity();

        // Begin drawing direct, solid Quads
        glBegin(GL_QUADS);

        for (int i = 0; i < map.mapSize; i++) {
            int x = i % mapWidth;
            int y = i / mapWidth;

            // Direct 1-to-1 tile bounds configuration
            float x1 = x;
            float y1 = y;
            float x2 = x + 1.0f;
            float y2 = y + 1.0f;

            // Strict Layer Color Priority Checks
            if (tileGrid[i] == 1) {
                glColor3f(0.54f, 0.35f, 0.17f); // Dirt (Brown)
            } else if (tileGrid[i] == 2) {
                glColor3f(0.0f, 0.3f, 0.8f);    // Water (Deep Blue)
            } else if (tileGrid[i] == 3) {
                glColor3f(0.68f, 0.85f, 0.9f);  // Oxygen (Light Blue)
            } else {
                // Subtle checkerboard pattern for your empty vacuum sky space
                if ((x + y) % 2 == 0) {
                    glColor3f(0.10f, 0.10f, 0.13f);
                } else {
                    glColor3f(0.12f, 0.12f, 0.15f);
                }
            }

            glVertex2f(x1, y1);
            glVertex2f(x2, y1);
            glVertex2f(x2, y2);
            glVertex2f(x1, y2);
        }

        glEnd();
    }

    private int getCellColour(int index) {

        return switch (index) {
            case 1 -> 0x8B5A2BFF;
            case 2 -> 0xADD8E6FF;
            case 3 -> 0x00008BFF;
            default -> 0x11111BFF;
        };
    }

    public void updateLwjglDisplay() {
        // Swap the front and back window color buffers.
        // This pushes everything onto the monitor.
        glfwSwapBuffers(windowId);

        // Poll for window events (like checking if the player clicked the close button,
        // moved their mouse, or pressed a keyboard shortcut).
        glfwPollEvents();
    }
}
