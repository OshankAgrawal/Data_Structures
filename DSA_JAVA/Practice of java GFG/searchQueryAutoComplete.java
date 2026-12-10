public class searchQueryAutoComplete {
    
}
import java.util.*;

class AutoCompleteSystem {
    private Map<String, Integer> freqMap;
    private String currentQuery;

    public AutoCompleteSystem(String sentences[],int times[]) {
        freqMap = new HashMap<>();
        currentQuery = "";
        for (int i = 0; i < sentences.length; i++) {
            freqMap.put(sentences[i], times[i]);
        }
    }

    public List<String> input(char c) {
        if (c == '#') {
            freqMap.put(currentQuery, freqMap.getOrDefault(currentQuery, 0) + 1);
            currentQuery = "";
            return new ArrayList<>();
        }
        currentQuery += c;

        List<Map.Entry<String, Integer>> matches = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : freqMap.entrySet()) {
            if (entry.getKey().startsWith(currentQuery)) {
                matches.add(entry);
            }
        }

        matches.sort((a, b) -> {
            if (a.getValue().equals(b.getValue())) {
                return a.getKey().compareTo(b.getKey());
            }
            return b.getValue().compareTo(a.getValue());
        });

        List<String> result = new ArrayList<>();
        for (int i = 0; i < Math.min(3, matches.size()); i++) {
            result.add(matches.get(i).getKey());
        }

        return result;
    }
}

