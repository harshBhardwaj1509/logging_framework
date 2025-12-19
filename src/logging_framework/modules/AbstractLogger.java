package logging_framework.modules;

public abstract class AbstractLogger {
	 public int level;

	AbstractLogger nextLogging;

	public void setNextLogging(AbstractLogger nextLogging) {
		this.nextLogging = nextLogging;
	}

	public void logMessage(int level, String msg, LoggerSubject loggerSubject) {

		if (this.level == level) {
			display(msg, loggerSubject);
		} else {
			if (nextLogging != null)
				nextLogging.logMessage(level, msg, loggerSubject);
		}
	}

	protected abstract void display(String msg, LoggerSubject loggerSubject);
}
