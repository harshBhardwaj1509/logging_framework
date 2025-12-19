package logging_framework.modules;

public class InfoLogger extends AbstractLogger {

	
	public InfoLogger(int level) {
		this.level =level;
	}
	
	@Override
	protected void display(String msg, LoggerSubject LoggerSubject) {
		// TODO Auto-generated method stub
		//LoggerSubject.notifyAllObserver(this.level, msg);
		System.out.println("INFO : " + msg);
	}

}
