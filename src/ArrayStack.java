import java.util.Arrays;
import java.util.EmptyStackException;

public class ArrayStack<T> {
    private static final int DEFAULT_SIZE = 2;
    private int topIndex;
    private T[] elements;

    // Default constructor
    public ArrayStack() {
        this(DEFAULT_SIZE);
    }

    // Constructor with custom size
    public ArrayStack(int initialSize) {
        topIndex = 0;
        elements = (T[]) new Object[initialSize];
    }

    // Returns current size
    public int size() {
        return topIndex;
    }

    // Adds an element on top of the stack
    public void push(T item) {
        if (topIndex == elements.length)
            expand();
        elements[topIndex++] = item;
    }

    // Removes and returns the top element
    public T pop() {
        if (isEmpty())
            throw new EmptyStackException();
        T value = elements[--topIndex];
        elements[topIndex] = null; // clear reference
        return value;
    }

    // Returns the top element without removing it
    public T peek() {
        if (isEmpty())
            throw new EmptyStackException();
        return elements[topIndex - 1];
    }

    // Checks if stack is empty
    public boolean isEmpty() {
        return topIndex == 0;
    }

    // Expands the internal array
    private void expand() {
        elements = Arrays.copyOf(elements, elements.length * 2);
    }

    // Displays all elements
    public void display() {
        if (isEmpty())
            throw new EmptyStackException();

        System.out.println("Stack elements:");
        for (int i = 0; i < topIndex; i++) {
            System.out.println(elements[i] + " ");
        }
        System.out.println();
    }
}
