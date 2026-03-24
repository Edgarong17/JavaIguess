package JavaIguess;
// Sensor Buffer - identical structure to others
public class SensorBuffer {
    private Queue<Object> queue = new LinkedList<>();

    public void enqueue(Object data) {
        queue.add(data);
    }

    public Object dequeue() {
        return queue.poll();
    }

    public boolean isEmpty() {
        return queue.isEmpty();
    }
}

// Transaction Buffer - identical structure to SensorBuffer
public class TransactionBuffer {
    private Queue<Object> queue = new LinkedList<>();

    public void enqueue(Object data) {
        queue.add(data);
    }

    public Object dequeue() {
        return queue.poll();
    }

    public boolean isEmpty() {
        return queue.isEmpty();
    }
}

// Log Buffer - identical structure to SensorBuffer and TransactionBuffer
public class LogBuffer {
    private Queue<Object> queue = new LinkedList<>();

    public void enqueue(Object data) {
        queue.add(data);
    }

    public Object dequeue() {
        return queue.poll();
    }

    public boolean isEmpty() {
        return queue.isEmpty();
    }
}
