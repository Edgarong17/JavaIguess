package JavaIguess;
// Generic processor interface (uses Object - the problem!)
public interface DataProcessor {
    void process(Object data);
}

// Sensor Processor - requires casting
public class SensorProcessor implements DataProcessor {
    @Override
    public void process(Object data) {
        if (data instanceof SensorTelemetry) {
            SensorTelemetry sensor = (SensorTelemetry) data;
            System.out.println("Processing sensor: " + sensor.getSensorId() +
                    " Temp: " + sensor.getTemperature());
            // Perform analytics on sensor data
        } else {
            throw new IllegalArgumentException("Expected SensorTelemetry");
        }
    }
}

// Transaction Processor - requires casting
public class TransactionProcessor implements DataProcessor {
    @Override
    public void process(Object data) {
        if (data instanceof FinancialTransaction) {
            FinancialTransaction transaction = (FinancialTransaction) data;
            System.out.println("Processing transaction: " + transaction.getTransactionId() +
                    " Amount: " + transaction.getAmount());
            // Perform analytics on transaction data
        } else {
            throw new IllegalArgumentException("Expected FinancialTransaction");
        }
    }
}

// Log Processor - requires casting
public class LogProcessor implements DataProcessor {
    @Override
    public void process(Object data) {
        if (data instanceof UserLog) {
            UserLog log = (UserLog) data;
            System.out.println("Processing log: " + log.getUserId() +
                    " Action: " + log.getAction());
            // Perform analytics on log data
        } else {
            throw new IllegalArgumentException("Expected UserLog");
        }
    }
}
