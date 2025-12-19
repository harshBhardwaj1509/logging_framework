package logging_framework.modules;

public class LoggerManager {

	protected static AbstractLogger buildChainLogger() {
		AbstractLogger infoLogger = new InfoLogger(1);
		AbstractLogger errorLogger = new ErrorLogger(2);
		AbstractLogger debugLogger = new DebugLogger(3);

		infoLogger.setNextLogging(errorLogger);
		errorLogger.setNextLogging(debugLogger);

		return infoLogger;

	}

	public static LoggerSubject buildLoggerSubject() {

		LoggerSubject loggerSubject = new LoggerSubject();

		LoggerObserver consoleLogger = new ConsoleLogger();
		LoggerObserver databaseLogger = new DatabaseLoggeer();
		LoggerObserver fileLogger = new FileLogger();

		loggerSubject.addObserver(1, consoleLogger);
		loggerSubject.addObserver(2, databaseLogger);
		loggerSubject.addObserver(3, fileLogger);
		loggerSubject.addObserver(1, fileLogger);

		return loggerSubject;

	}
}
