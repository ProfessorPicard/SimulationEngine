package Engine.Interfaces;

@FunctionalInterface
public interface ChunkProcessor {
    void Process(int index, int x, int y);
}
