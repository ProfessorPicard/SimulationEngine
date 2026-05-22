package Engine.Utility;

public class DoubleBuffer <T> {

    public T current;
    public T next;

    public DoubleBuffer(T currentArray, T nextArray) {
        this.current = currentArray;
        this.next = nextArray;
    }

    public void Swap() {
        T temp = current;
        current = next;
        next = temp;
    }
}
