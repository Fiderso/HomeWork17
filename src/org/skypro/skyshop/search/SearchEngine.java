package org.skypro.skyshop.search;

import java.util.LinkedList;
import java.util.List;

public class SearchEngine {

    private final List<Searchable> searchableItems = new LinkedList<>();

    public void add(Searchable searchable) {
        searchableItems.add(searchable);
    }

    public List<Searchable> search(String searchString) {
        List<Searchable> results = new LinkedList<>();

        for (Searchable item : searchableItems) {
            if (item == null) {
                continue;
            }

            if (item.getSearchTerm().contains(searchString)) {
                results.add(item);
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
            if (item == null) {
                continue;
            }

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
