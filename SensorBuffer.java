package JavaIguess;
import java.util.Queue;
import java.util.LinkedList;

// Reusable generic buffer with type parameter
public class Buffer<T> {
    private Queue<T> queue = new LinkedList<>();

    public void enqueue(T data) {
        queue.add(data);
    }

    public T dequeue() {
        return queue.poll();
    }

    public boolean isEmpty() {
        return queue.isEmpty();
    }
}

// Type-safe buffer instances for specific data types
public class SensorBuffer extends Buffer<SensorTelemetry> {
}

public class TransactionBuffer extends Buffer<FinancialTransaction> {
}

public class LogBuffer extends Buffer<UserLog> {
}
