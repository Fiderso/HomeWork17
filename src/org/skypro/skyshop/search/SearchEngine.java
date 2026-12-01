package org.skypro.skyshop.search;

public class SearchEngine {

    private final Searchable[] searchableItems;

    public SearchEngine(int size) {
        searchableItems = new Searchable[size];
    }

    // Добавление объекта
    public void add(Searchable searchable) {
        for (int i = 0; i < searchableItems.length; i++) {
            if (searchableItems[i] == null) {
                searchableItems[i] = searchable;
                return;
            }
        }
    }

    // Обычный поиск максимум пяти результатов
    public Searchable[] search(String searchString) {
        Searchable[] results = new Searchable[5];
        int resultIndex = 0;

        for (Searchable item : searchableItems) {
            if (item == null) {
                continue;
            }

            if (item.getSearchTerm().contains(searchString)) {
                results[resultIndex] = item;
                resultIndex++;

                if (resultIndex == results.length) {
                    break;
                }
            }
        }

        return results;
    }

    // Поиск самого подходящего результата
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
