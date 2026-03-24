package JavaIguess;
// Abstract base class for all data types
public abstract class DataModel {
    protected String id;
    protected long timestamp;
    
    public DataModel(String id, long timestamp) {
        this.id = id;
        this.timestamp = timestamp;
    }
    
    public String getId() {
        return id;
    }
    
    public long getTimestamp() {
        return timestamp;
    }
}

// Sensor Telemetry Data
public class SensorTelemetry extends DataModel {
    private String sensorId;
    private double temperature;
    private double humidity;
    
    public SensorTelemetry(String id, long timestamp, String sensorId, 
                          double temperature, double humidity) {
        super(id, timestamp);
        this.sensorId = sensorId;
        this.temperature = temperature;
        this.humidity = humidity;
    }
    
    public String getSensorId() {
        return sensorId;
    }
    
    public double getTemperature() {
        return temperature;
    }
    
    public double getHumidity() {
        return humidity;
    }
}

// Financial Transaction Data
public class FinancialTransaction extends DataModel {
    private String transactionId;
    private double amount;
    private String currency;
    
    public FinancialTransaction(String id, long timestamp, String transactionId,
                               double amount, String currency) {
        super(id, timestamp);
        this.transactionId = transactionId;
        this.amount = amount;
        this.currency = currency;
    }
    
    public String getTransactionId() {
        return transactionId;
    }
    
    public double getAmount() {
        return amount;
    }
    
    public String getCurrency() {
        return currency;
    }
}

// User Log Data
public class UserLog extends DataModel {
    private String userId;
    private String action;
    private String details;
    
    public UserLog(String id, long timestamp, String userId, 
                  String action, String details) {
        super(id, timestamp);
        this.userId = userId;
        this.action = action;
        this.details = details;
    }
    
    public String getUserId() {
        return userId;
    }
    
    public String getAction() {
        return action;
    }
    
    public String getDetails() {
        return details;
    }
}
