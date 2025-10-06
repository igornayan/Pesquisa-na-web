import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/**
 * Perform "web search" (from a  file), notify the interested observers of each query.
 */
public class WebSearchModel {
    private final File sourceFile;
    private final Map<QueryObserver, QueryFilterStrategy> observers = new HashMap<>();

    public interface QueryObserver {
        void onQuery(String query);
    }

    public interface QueryFilterStrategy {
        boolean isInteresting(String query);
    }

    public WebSearchModel(File sourceFile) {
        this.sourceFile = sourceFile;
    }

    public void pretendToSearch() {
        try (BufferedReader br = new BufferedReader(new FileReader(sourceFile))) {
            while (true) {
                String line = br.readLine();
                if (line == null) {
                    break;
                }
                notifyAllObservers(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void addQueryObserver(QueryObserver queryObserver, QueryFilterStrategy filterStrategy) {
        observers.put(queryObserver, filterStrategy);
    }

    private void notifyAllObservers(String line) {
        for (Map.Entry<QueryObserver, QueryFilterStrategy> entry : observers.entrySet()) {
            QueryObserver obs = entry.getKey();
            QueryFilterStrategy strategy = entry.getValue();
            if (strategy.isInteresting(line)) {
                obs.onQuery(line);
            }
        }
    }
}