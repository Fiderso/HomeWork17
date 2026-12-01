package org.skypro.skyshop;

import org.skypro.skyshop.product.Product;
import org.skypro.skyshop.product.SimpleProduct;
import org.skypro.skyshop.product.DiscountedProduct;
import org.skypro.skyshop.product.FixPriceProduct;

import org.skypro.skyshop.article.Article;
import org.skypro.skyshop.basket.ProductBasket;

import org.skypro.skyshop.search.SearchEngine;
import org.skypro.skyshop.search.Searchable;
import org.skypro.skyshop.search.BestResultNotFound;

import java.util.List;

public class App {

    public static void main(String[] args) {

        // Создаём товары
        Product phone = new SimpleProduct("Телефон", 50000);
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
        basket.addProduct(laptop);
        basket.addProduct(headphones);
        basket.addProduct(mouse);
        basket.addProduct(keyboard);

        // Добавляем второй телефон для проверки удаления дубликатов
        basket.addProduct(new SimpleProduct("Телефон", 45000));

        // Удаляем существующие товары
        System.out.println("\nУдаление телефона:");

        List<Product> removedProducts =
                basket.removeProductsByName("Телефон");

        System.out.println("Удалённые продукты:");
        for (Product product : removedProducts) {
            System.out.println(product);
        }

        // Выводим содержимое корзины
        System.out.println("\nКорзина после удаления:");
        basket.printBasket();

        // Удаляем несуществующий товар
        System.out.println("\nУдаление планшета:");

        List<Product> notRemovedProducts =
                basket.removeProductsByName("Планшет");

        if (notRemovedProducts.isEmpty()) {
            System.out.println("Список пуст");
        }

        // Повторно выводим содержимое корзины
        System.out.println("\nКорзина после попытки удаления:");
        basket.printBasket();

        // Демонстрация корзины
        System.out.println("Содержимое корзины:");
        basket.printBasket();

        // Создаём статьи
        Article article1 = new Article(
                "Как выбрать телефон",
                "При выборе телефона обратите внимание на процессор и камеру."
        );

        Article article2 = new Article(
                "Как выбрать ноутбук",
                "Ноутбук должен соответствовать вашим задачам."
        );

        Article article3 = new Article(
                "Обзор наушников",
                "Наушники бывают проводные и беспроводные."
        );

        // Создаём поисковый движок
        SearchEngine searchEngine = new SearchEngine();

        // Добавляем товары
        searchEngine.add(phone);
        searchEngine.add(laptop);
        searchEngine.add(headphones);
        searchEngine.add(mouse);
        searchEngine.add(keyboard);

        // Добавляем статьи
        searchEngine.add(article1);
        searchEngine.add(article2);
        searchEngine.add(article3);

        // Демонстрация обычного поиска
        System.out.println("\nПоиск: телефон");
        List<Searchable> result1 = searchEngine.search("телефон");
        System.out.println(result1);

        System.out.println("\nПоиск: ноутбук");
        List<Searchable> result2 = searchEngine.search("ноутбук");
        System.out.println(result2);

        System.out.println("\nПоиск: наушников");
        List<Searchable> result3 = searchEngine.search("наушников");
        System.out.println(result3);

        System.out.println("\nПоиск: компьютер");
        List<Searchable> result4 = searchEngine.search("компьютер");
        System.out.println(result4);

        // Проверка SimpleProduct: неправильная цена
        try {
            new SimpleProduct("Телефон", 0);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        // Проверка пустого названия обычного товара
        try {
            new SimpleProduct("   ", 1000);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        // Проверка DiscountedProduct: неправильная цена
        try {
            new DiscountedProduct("Наушники", -500, 20);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        // Проверка DiscountedProduct: неправильная скидка
        try {
            new DiscountedProduct("Мышка", 2000, 150);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        // Проверка FixPriceProduct: неправильное название
        try {
            new FixPriceProduct(null);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        // Создаём дополнительные статьи для проверки лучшего поиска
        Article bestArticle1 = new Article(
                "Телефон",
                "Телефон хороший. Этот телефон быстрый."
        );

        Article bestArticle2 = new Article(
                "Ноутбук",
                "Ноутбук подходит для работы."
        );

        Article bestArticle3 = new Article(
                "Выбор телефона",
                "Телефон должен иметь хорошую камеру."
        );

        // Добавляем дополнительные статьи
        searchEngine.add(bestArticle1);
        searchEngine.add(bestArticle2);
        searchEngine.add(bestArticle3);

        // Сценарий 1: результат существует
        try {
            Searchable result = searchEngine.searchBestMatch("Телефон");

            System.out.println("\nЛучший результат поиска:");
            System.out.println(result.getStringRepresentation());

        } catch (BestResultNotFound e) {
            System.out.println(e.getMessage());
        }

        // Сценарий 2: результат не существует
        try {
            Searchable result = searchEngine.searchBestMatch("Планшет");

            System.out.println(result.getStringRepresentation());

        } catch (BestResultNotFound e) {
            System.out.println("\nОшибка поиска:");
            System.out.println(e.getMessage());
        }
        // Проверка поиска более пяти результатов
        for (int i = 1; i <= 7; i++) {
            searchEngine.add(new SimpleProduct("Тест " + i, 100));
        }

        List<Searchable> testResults = searchEngine.search("Тест");

        System.out.println("\nКоличество результатов: " + testResults.size());
        System.out.println(testResults);
    }
}
