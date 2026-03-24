package JavaIguess;
import java.util.List;
import java.util.ArrayList;

// Reusable generic repository with type parameter
public class Repository<T extends DataModel> {
    private List<T> items = new ArrayList<>();
    
    public void save(T data) {
        items.add(data);
        System.out.println(data.getClass().getSimpleName() + " saved");
    }
    
    public T findById(String id) {
        for (T item : items) {
            if (item.getId().equals(id)) {
                return item;
            }
        }
        return null;
    }
    
    public List<T> findAll() {
        return new ArrayList<>(items);
    }
}

// Type-safe repository instances for specific data types
public class SensorRepository extends Repository<SensorTelemetry> {
}

public class TransactionRepository extends Repository<FinancialTransaction> {
}

public class LogRepository extends Repository<UserLog> {
}
