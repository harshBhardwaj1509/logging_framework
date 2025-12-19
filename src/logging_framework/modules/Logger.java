package logging_framework.modules;

public class Logger {

	private LoggerManager loggerManger;
	private AbstractLogger abstractLogger;
	private LoggerSubject loggerSubject;

	public Logger() {
		this.abstractLogger = loggerManger.buildChainLogger();
		this.loggerSubject = loggerManger.buildLoggerSubject();
	}

	public void info(String msg) {
		abstractLogger.logMessage(1, msg, loggerSubject);
	}

	public void error(String msg) {
		abstractLogger.logMessage(2, msg, loggerSubject);
	}

	public void debug(String msg) {
		abstractLogger.logMessage(3, msg, loggerSubject);
	}
}
