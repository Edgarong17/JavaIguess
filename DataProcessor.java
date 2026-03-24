package JavaIguess;
// Generic processor interface with type parameter
public interface DataProcessor<T extends DataModel> {
    void process(T data);
}

// Sensor Processor - type-safe, no casting needed
public class SensorProcessor implements DataProcessor<SensorTelemetry> {
    @Override
    public void process(SensorTelemetry sensor) {
        System.out.println("Processing sensor: " + sensor.getSensorId() +
                " Temp: " + sensor.getTemperature());
        // Perform analytics on sensor data
    }
}

// Transaction Processor - type-safe, no casting needed
public class TransactionProcessor implements DataProcessor<FinancialTransaction> {
    @Override
    public void process(FinancialTransaction transaction) {
        System.out.println("Processing transaction: " + transaction.getTransactionId() +
                " Amount: " + transaction.getAmount());
        // Perform analytics on transaction data
    }
}

// Log Processor - type-safe, no casting needed
public class LogProcessor implements DataProcessor<UserLog> {
    @Override
    public void process(UserLog log) {
        System.out.println("Processing log: " + log.getUserId() +
                " Action: " + log.getAction());
        // Perform analytics on log data
    }
}
