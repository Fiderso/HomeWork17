package org.skypro.skyshop.search;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class SearchEngine {

    private final List<Searchable> searchableItems = new ArrayList<>();

    public void add(Searchable searchable) {
        searchableItems.add(searchable);
    }

    public Map<String, Searchable> search(String searchString) {
        Map<String, Searchable> results = new TreeMap<>();

        for (Searchable item : searchableItems) {
            if (item.getSearchTerm().contains(searchString)) {
                results.put(item.getName(), item);
            }
        }

        return results;
    }

    public Searchable searchBestMatch(String search)
            throws BestResultNotFound {

        if (search == null || search.isEmpty()) {
            throw new BestResultNotFound(search);
        }

        Searchable bestResult = null;
        int maxCount = 0;

        for (Searchable item : searchableItems) {

            String searchTerm = item.getSearchTerm();

            int count = 0;
            int index = 0;

            int foundIndex = searchTerm.indexOf(search, index);

            while (foundIndex != -1) {
                count++;

                index = foundIndex + search.length();

                foundIndex = searchTerm.indexOf(search, index);
            }

            if (count > maxCount) {
                maxCount = count;
                bestResult = item;
            }
        }

        if (bestResult == null) {
            throw new BestResultNotFound(search);
        }

        return bestResult;
    }
}