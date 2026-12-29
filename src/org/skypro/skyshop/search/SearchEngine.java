package org.skypro.skyshop.search;

import java.util.Comparator;
import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Collectors;

public class SearchEngine {

    private final Set<Searchable> searchableItems = new HashSet<>();

    private final Set<String> names = new HashSet<>();

    // Добавление объекта без дубликатов
    public void add(Searchable searchable) {
        if (searchable != null
                && searchable.getName() != null
                && names.add(searchable.getName())) {

            searchableItems.add(searchable);
        }
    }

    // Поиск с использованием Stream API
    public Set<Searchable> search(String searchString) {

        Comparator<Searchable> comparator = (first, second) -> {

            String firstName = first.getName();
            String secondName = second.getName();

            int compare = Integer.compare(
                    secondName.length(),
                    firstName.length()
            );

            if (compare == 0) {
                return firstName.compareTo(secondName);
            }

            return compare;
        };

        return searchableItems.stream()
                .filter(item -> item.getSearchTerm().contains(searchString))
                .collect(Collectors.toCollection(
                        () -> new TreeSet<>(comparator)
                ));
    }

    // Поиск наиболее подходящего результата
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