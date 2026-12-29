package org.skypro.skyshop.basket;

import org.skypro.skyshop.product.Product;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ProductBasket {

    private final Map<String, List<Product>> products = new HashMap<>();

    // Добавление товара в корзину
    public void addProduct(Product product) {
        products.computeIfAbsent(
                product.getName(),
                key -> new ArrayList<>()
        ).add(product);
    }

    // Подсчёт общей стоимости корзины
    public int getTotalPrice() {
        return products.values().stream()
                .flatMap(Collection::stream)
                .mapToInt(Product::getPrice)
                .sum();
    }

    // Подсчёт специальных товаров
    private long getSpecialCount() {
        return products.values().stream()
                .flatMap(Collection::stream)
                .filter(Product::isSpecial)
                .count();
    }

    // Сохраняем совместимость с предыдущей домашкой
    public int getSpecialProductsCount() {
        return Math.toIntExact(getSpecialCount());
    }

    // Вывод содержимого корзины
    public void printBasket() {

        if (products.isEmpty()) {
            System.out.println("В корзине пусто");
            return;
        }

        products.values().stream()
                .flatMap(Collection::stream)
                .forEach(System.out::println);

        System.out.println("Итого: " + getTotalPrice());

        System.out.println(
                "Специальных товаров: " + getSpecialCount()
        );
    }

    // Проверка наличия товара
    public boolean containsProduct(String name) {
        return products.containsKey(name);
    }

    // Очистка корзины
    public void clearBasket() {
        products.clear();
    }

    // Удаление товаров по имени
    public List<Product> removeProductByName(String name) {

        List<Product> removedProducts = products.remove(name);

        if (removedProducts == null) {
            return new ArrayList<>();
        }

        return removedProducts;
    }
}