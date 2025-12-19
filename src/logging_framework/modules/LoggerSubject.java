package logging_framework.modules;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LoggerSubject {

	private Map<Integer, List<LoggerObserver>> logObservers = new HashMap<>();;

	public void addObserver(int level, LoggerObserver logegerObserver) {

		List<LoggerObserver> logObserverList = logObservers.getOrDefault(level, new ArrayList<>());

		logObserverList.add(logegerObserver);

		logObservers.put(level, logObserverList);

	}

	public void notifyAllObserver(int level, String msg) {

		for (Map.Entry<Integer, List<LoggerObserver>> entry : logObservers.entrySet()) {

			if (entry.getKey() == level) {
				entry.getValue().forEach(observer -> observer.log(msg));
			}
		}
	}
}
