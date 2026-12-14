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
import java.util.Map;

public class App {

    public static void main(String[] args) {

        Product phone = new SimpleProduct("Телефон", 50000);
        Product phone2 = new SimpleProduct("Телефон", 45000);
        Product laptop = new SimpleProduct("Ноутбук", 80000);
        Product headphones = new DiscountedProduct("Наушники", 5000, 20);
        Product mouse = new DiscountedProduct("Мышка", 2000, 10);
        Product keyboard = new FixPriceProduct("Клавиатура");

        ProductBasket basket = new ProductBasket();

        basket.addProduct(phone);
        basket.addProduct(phone2);
        basket.addProduct(laptop);
        basket.addProduct(headphones);
        basket.addProduct(mouse);
        basket.addProduct(keyboard);

        System.out.println("=== Содержимое корзины ===");
        basket.printBasket();

        System.out.println("\n=== Проверка наличия товара ===");

        System.out.println("Телефон: "
                + basket.containsProduct("Телефон"));

        System.out.println("Планшет: "
                + basket.containsProduct("Планшет"));

        System.out.println("\n=== Удаление телефона ===");

        List<Product> removedProducts =
                basket.removeProductByName("Телефон");

        for (Product product : removedProducts) {
            System.out.println(product);
        }

        System.out.println("\n=== Корзина после удаления ===");
        basket.printBasket();

        System.out.println("\n=== Удаление отсутствующего товара ===");

        List<Product> notFoundProducts =
                basket.removeProductByName("Планшет");

        System.out.println(notFoundProducts);

        SearchEngine searchEngine = new SearchEngine();

        Article article1 = new Article(
                "Как выбрать телефон",
                "При выборе телефона обратите внимание на процессор и камеру."
        );

        Article article2 = new Article(
                "Как выбрать ноутбук",
                "Ноутбук должен соответствовать вашим задачам."
        );

        Article article3 = new Article(
                "Аксессуары для телефона",
                "Телефон можно дополнить различными аксессуарами."
        );

        searchEngine.add(phone);
        searchEngine.add(phone2);
        searchEngine.add(laptop);
        searchEngine.add(headphones);
        searchEngine.add(mouse);
        searchEngine.add(keyboard);

        searchEngine.add(article1);
        searchEngine.add(article2);
        searchEngine.add(article3);

        System.out.println("\n=== Отсортированные результаты поиска ===");

        Map<String, Searchable> results = searchEngine.search("ефон");

        for (Searchable item : results.values()) {
            System.out.println(item.getStringRepresentation());
        }

        System.out.println("\n=== Поиск лучшего результата ===");

        try {
            Searchable bestResult =
                    searchEngine.searchBestMatch("Телефон");

            System.out.println(bestResult.getStringRepresentation());

        } catch (BestResultNotFound e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\n=== Поиск отсутствующего результата ===");

        try {
            Searchable bestResult =
                    searchEngine.searchBestMatch("Планшет");

            System.out.println(bestResult.getStringRepresentation());

        } catch (BestResultNotFound e) {
            System.out.println(e.getMessage());
        }
    }
}