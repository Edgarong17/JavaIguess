package JavaIguess;
// Central coordinator managing all repositories and processors
public class AnalyticsCoordinator {
    private SensorRepository sensorRepo;
    private TransactionRepository transactionRepo;
    private LogRepository logRepo;

    private SensorProcessor sensorProcessor;
    private TransactionProcessor transactionProcessor;
    private LogProcessor logProcessor;

    private SensorBuffer sensorBuffer;
    private TransactionBuffer transactionBuffer;
    private LogBuffer logBuffer;

    public AnalyticsCoordinator() {
        this.sensorRepo = new SensorRepository();
        this.transactionRepo = new TransactionRepository();
        this.logRepo = new LogRepository();

        this.sensorProcessor = new SensorProcessor();
        this.transactionProcessor = new TransactionProcessor();
        this.logProcessor = new LogProcessor();

        this.sensorBuffer = new SensorBuffer();
        this.transactionBuffer = new TransactionBuffer();
        this.logBuffer = new LogBuffer();
    }

    public void processSensorData(Object data) {
        sensorBuffer.enqueue(data);
        sensorProcessor.process(data);
        sensorRepo.save(data);
    }

    public void processTransactionData(Object data) {
        transactionBuffer.enqueue(data);
        transactionProcessor.process(data);
        transactionRepo.save(data);
    }

    public void processLogData(Object data) {
        logBuffer.enqueue(data);
        logProcessor.process(data);
        logRepo.save(data);
    }

    public List<Object> retrieveAllSensors() {
        return sensorRepo.findAll();
    }

    public List<Object> retrieveAllTransactions() {
        return transactionRepo.findAll();
    }

    public List<Object> retrieveAllLogs() {
        return logRepo.findAll();
    }
}
