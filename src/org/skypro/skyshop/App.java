package org.skypro.skyshop;

import org.skypro.skyshop.article.Article;
import org.skypro.skyshop.basket.ProductBasket;
import org.skypro.skyshop.product.DiscountedProduct;
import org.skypro.skyshop.product.FixPriceProduct;
import org.skypro.skyshop.product.Product;
import org.skypro.skyshop.product.SimpleProduct;
import org.skypro.skyshop.search.BestResultNotFound;
import org.skypro.skyshop.search.SearchEngine;
import org.skypro.skyshop.search.Searchable;

import java.util.List;
import java.util.Set;

public class App {

    public static void main(String[] args) {

        // Создаём товары
        Product phone = new SimpleProduct("Телефон", 50000);
        Product phone2 = new SimpleProduct("Телефон", 45000);
        Product laptop = new SimpleProduct("Ноутбук", 80000);

        Product headphones = new DiscountedProduct(
                "Наушники", 5000, 20
        );

        Product mouse = new DiscountedProduct(
                "Мышка", 2000, 10
        );

        Product keyboard = new FixPriceProduct("Клавиатура");

        // Создаём корзину
        ProductBasket basket = new ProductBasket();

        basket.addProduct(phone);
        basket.addProduct(phone2);
        basket.addProduct(laptop);
        basket.addProduct(headphones);
        basket.addProduct(mouse);
        basket.addProduct(keyboard);

        System.out.println("=== Содержимое корзины ===");
        basket.printBasket();

        // Проверка наличия товара
        System.out.println("\n=== Проверка наличия товара ===");

        System.out.println(
                "Телефон: " + basket.containsProduct("Телефон")
        );

        System.out.println(
                "Планшет: " + basket.containsProduct("Планшет")
        );

        // Удаление существующего товара
        System.out.println("\n=== Удаление телефона ===");

        List<Product> removedProducts =
                basket.removeProductByName("Телефон");

        for (Product product : removedProducts) {
            System.out.println(product);
        }

        System.out.println("\n=== Корзина после удаления ===");
        basket.printBasket();

        // Удаление отсутствующего товара
        System.out.println("\n=== Удаление отсутствующего товара ===");

        List<Product> emptyList =
                basket.removeProductByName("Планшет");

        if (emptyList.isEmpty()) {
            System.out.println("Список пуст");
        }

        // Создаём поисковый движок
        SearchEngine searchEngine = new SearchEngine();

        // Добавляем товары
        searchEngine.add(phone);
        searchEngine.add(phone2);
        searchEngine.add(laptop);
        searchEngine.add(headphones);
        searchEngine.add(mouse);
        searchEngine.add(keyboard);

        // Создаём статьи
        Article article1 = new Article(
                "Как выбрать телефон",
                "Телефон должен иметь хорошую камеру."
        );

        Article article2 = new Article(
                "Аксессуары для телефона",
                "Телефон можно дополнить чехлом."
        );

        Article article3 = new Article(
                "Обзор телефона",
                "Телефон хороший. Телефон быстрый."
        );

        Article article4 = new Article(
                "Телефон Б",
                "Описание второй модели."
        );

        Article article5 = new Article(
                "Телефон А",
                "Описание первой модели."
        );

        // Добавляем статьи
        searchEngine.add(article1);
        searchEngine.add(article2);
        searchEngine.add(article3);
        searchEngine.add(article4);
        searchEngine.add(article5);

        // Проверка добавления дубликатов
        searchEngine.add(
                new SimpleProduct("Телефон", 99999)
        );

        searchEngine.add(
                new Article(
                        "Как выбрать телефон",
                        "Дубликат статьи"
                )
        );

        // Проверка equals и hashCode
        System.out.println("\n=== Проверка equals и hashCode ===");

        System.out.println(
                "Товары равны: " + phone.equals(phone2)
        );

        System.out.println(
                "Хеш-коды равны: "
                        + (phone.hashCode() == phone2.hashCode())
        );

        // Поиск и сортировка результатов
        System.out.println("\n=== Отсортированные результаты поиска ===");

        Set<Searchable> results = searchEngine.search("Телефон");

        for (Searchable item : results) {
            System.out.println(item.getStringRepresentation());
        }

        System.out.println(
                "Количество результатов: " + results.size()
        );

        // Проверка одинаковой длины названий
        System.out.println("\n=== Одинаковая длина названий ===");

        for (Searchable item : searchEngine.search("Телефон ")) {
            System.out.println(item.getStringRepresentation());
        }

        // Проверка отсутствия дубликатов
        System.out.println("\n=== Проверка дубликатов ===");

        System.out.println(
                "Найдено дубликатов: "
                        + searchEngine.search("Дубликат").size()
        );

        // Проверка отсутствующего результата
        System.out.println("\n=== Поиск отсутствующего товара ===");

        Set<Searchable> emptyResults =
                searchEngine.search("Планшет");

        if (emptyResults.isEmpty()) {
            System.out.println("Ничего не найдено");
        }

        // Поиск наиболее подходящего результата
        System.out.println("\n=== Поиск лучшего результата ===");

        try {
            Searchable bestResult =
                    searchEngine.searchBestMatch("Телефон");

            System.out.println(
                    bestResult.getStringRepresentation()
            );

        } catch (BestResultNotFound e) {
            System.out.println(e.getMessage());
        }

        // Проверка исключения
        System.out.println("\n=== Поиск отсутствующего результата ===");

        try {
            Searchable bestResult =
                    searchEngine.searchBestMatch("Планшет");

            System.out.println(
                    bestResult.getStringRepresentation()
            );

        } catch (BestResultNotFound e) {
            System.out.println(e.getMessage());
        }
    }
}