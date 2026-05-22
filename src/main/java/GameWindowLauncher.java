import Engine.MainEngine;
import Engine.Map.MapDefinition;
import Engine.Rendering.RenderEngine;
import Engine.Simulation.SimulationEngine;
import org.lwjgl.glfw.GLFWErrorCallback;
import org.lwjgl.opengl.GL;
import static org.lwjgl.glfw.GLFW.*;
import static org.lwjgl.opengl.GL11.*;
import static org.lwjgl.system.MemoryUtil.NULL;

public class GameWindowLauncher {

    private long windowId;

    private final int windowWidth = 1280;
    private final int windowHeight = 720;

    public void run() {
        GLFWErrorCallback.createPrint(System.err).set();

        if (!glfwInit()) {
            throw new IllegalStateException("Fatal: Unable to initialize GLFW");
        }

        glfwDefaultWindowHints();
        glfwWindowHint(GLFW_VISIBLE, GLFW_FALSE);
        glfwWindowHint(GLFW_RESIZABLE, GLFW_TRUE);

        // ✓ THE STABILITY FIX: Configure for compatibility profile so legacy commands work!
        glfwWindowHint(GLFW_CONTEXT_VERSION_MAJOR, 3);
        glfwWindowHint(GLFW_CONTEXT_VERSION_MINOR, 2);
        glfwWindowHint(GLFW_OPENGL_PROFILE, GLFW_OPENGL_COMPAT_PROFILE);

        windowId = glfwCreateWindow(windowWidth, windowHeight, "Industrial Sandbox Simulation Grid", NULL, NULL);
        if (windowId == NULL) {
            throw new RuntimeException("Failed to create the GLFW window");
        }

        var videoMode = glfwGetVideoMode(glfwGetPrimaryMonitor());
        if (videoMode != null) {
            glfwSetWindowPos(
                    windowId,
                    (videoMode.width() - windowWidth) / 2,
                    (videoMode.height() - windowHeight) / 2
            );
        }

        glfwMakeContextCurrent(windowId);
        glfwSwapInterval(1);
        glfwShowWindow(windowId);

        // ◄ CRITICAL: Never remove or skip this line!
        // This bridges LWJGL's Java layer directly into your system's hardware graphics card driver.
        GL.createCapabilities();

        // Safe default dark background clearance color
        glClearColor(0.06f, 0.06f, 0.10f, 1.0f);

        launchSimulationEngine();
    }

    private void launchSimulationEngine() {
        // Create the world data structures
        MapDefinition map = new MapDefinition(512, 1024);

        // Setup the modular subsystems, injecting dependencies cleanly
        SimulationEngine simEngine = new SimulationEngine(map);
        RenderEngine renderEngine = new RenderEngine(map, windowId);

        // Pass BOTH the windowId handle and systems straight into the game thread loop wrapper
        MainEngine engineLoop = new MainEngine(simEngine, renderEngine, map);

        engineLoop.run();
    }

    public static void main(String[] args) {
        new GameWindowLauncher().run();
    }
}
