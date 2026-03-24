package JavaIguess;
// Sensor Repository - identical structure to others
public class SensorRepository {
    private List<Object> sensors = new ArrayList<>();
    
    public void save(Object data) {
        if (data instanceof SensorTelemetry) {
            sensors.add(data);
            System.out.println("Sensor saved");
        } else {
            throw new IllegalArgumentException("Expected SensorTelemetry");
        }
    }
    
    public Object findById(String id) {
        for (Object sensor : sensors) {
            if (sensor instanceof SensorTelemetry) {
                SensorTelemetry s = (SensorTelemetry) sensor;
                if (s.getId().equals(id)) {
                    return s;
                }
            }
        }
        return null;
    }
    
    public List<Object> findAll() {
        return new ArrayList<>(sensors);
    }
}

// Transaction Repository - identical structure to SensorRepository
public class TransactionRepository {
    private List<Object> transactions = new ArrayList<>();
    
    public void save(Object data) {
        if (data instanceof FinancialTransaction) {
            transactions.add(data);
            System.out.println("Transaction saved");
        } else {
            throw new IllegalArgumentException("Expected FinancialTransaction");
        }
    }
    
    public Object findById(String id) {
        for (Object transaction : transactions) {
            if (transaction instanceof FinancialTransaction) {
                FinancialTransaction t = (FinancialTransaction) transaction;
                if (t.getId().equals(id)) {
                    return t;
                }
            }
        }
        return null;
    }
    
    public List<Object> findAll() {
        return new ArrayList<>(transactions);
    }
}

// Log Repository - identical structure to SensorRepository and TransactionRepository
public class LogRepository {
    private List<Object> logs = new ArrayList<>();
    
    public void save(Object data) {
        if (data instanceof UserLog) {
            logs.add(data);
            System.out.println("Log saved");
        } else {
            throw new IllegalArgumentException("Expected UserLog");
        }
    }
    
    public Object findById(String id) {
        for (Object log : logs) {
            if (log instanceof UserLog) {
                UserLog l = (UserLog) log;
                if (l.getId().equals(id)) {
                    return l;
                }
            }
        }
        return null;
    }
    
    public List<Object> findAll() {
        return new ArrayList<>(logs);
    }
}
