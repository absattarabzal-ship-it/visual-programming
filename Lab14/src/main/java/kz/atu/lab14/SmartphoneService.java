package kz.atu.lab14;

import java.util.ArrayList;
import java.util.List;

public class SmartphoneService {
    public static final double MIN_PRICE_KZT = 50_000.0;
    public static final double MAX_PRICE_KZT = 2_500_000.0;

    private final List<Smartphone> items = new ArrayList<>();

    public SmartphoneService() {
        seedDemoData();
    }

    private void seedDemoData() {
        addSmartphone("Galaxy S26 Ultra", "Samsung", "512 ГБ", "Титановый чёрный", 849990);
        addSmartphone("Galaxy S26 Ultra", "Samsung", "1 ТБ", "Титановый серый", 999990);
        addSmartphone("Galaxy S26 Ultra", "Samsung", "256 ГБ", "Титановый серебристый", 769990);
        addSmartphone("Galaxy S25+", "Samsung", "256 ГБ", "Синий сапфир", 549990);
        addSmartphone("Galaxy A56 5G", "Samsung", "256 ГБ", "Графитовый", 229990);
        addSmartphone("Galaxy Z Fold 7", "Samsung", "512 ГБ", "Серебристый", 1099990);
        addSmartphone("iPhone 16 Pro Max", "Apple", "256 ГБ", "Пустынный титан", 789990);
        addSmartphone("iPhone 16 Pro", "Apple", "512 ГБ", "Натуральный титан", 749990);
        addSmartphone("Xiaomi 15 Ultra", "Xiaomi", "512 ГБ", "Чёрный", 649990);
        addSmartphone("Redmi Note 14 Pro+", "Xiaomi", "256 ГБ", "Фиолетовый", 219990);
    }

    public List<Smartphone> getAll() {
        return new ArrayList<>(items);
    }

    public void addSmartphone(String model, String brand, String storage, String color, double priceKzt) {
        validate(model, brand, storage, color, priceKzt);
        items.add(new Smartphone(model.trim(), brand.trim(), storage.trim(), color.trim(), priceKzt));
    }

    public void updateSmartphone(int index, String model, String brand, String storage, String color, double priceKzt) {
        if (index < 0 || index >= items.size()) {
            throw new IllegalArgumentException("Выберите запись в таблице для изменения");
        }
        validate(model, brand, storage, color, priceKzt);
        Smartphone target = items.get(index);
        target.setModel(model.trim());
        target.setBrand(brand.trim());
        target.setStorage(storage.trim());
        target.setColor(color.trim());
        target.setPriceKzt(priceKzt);
    }

    public void deleteSmartphone(Smartphone smartphone) {
        if (smartphone == null || !items.remove(smartphone)) {
            throw new IllegalArgumentException("Выберите смартфон для удаления");
        }
    }

    public static void validate(String model, String brand, String storage, String color, double priceKzt) {
        if (model == null || model.trim().length() < 2 || model.trim().length() > 60) {
            throw new IllegalArgumentException("Модель должна содержать от 2 до 60 символов");
        }
        if (brand == null || brand.trim().isEmpty()) {
            throw new IllegalArgumentException("Выберите бренд смартфона");
        }
        if (storage == null || storage.trim().isEmpty()) {
            throw new IllegalArgumentException("Выберите объём памяти");
        }
        if (color == null || color.trim().length() < 2 || color.trim().length() > 40) {
            throw new IllegalArgumentException("Укажите цвет корпуса (от 2 до 40 символов)");
        }
        if (!Double.isFinite(priceKzt) || priceKzt < MIN_PRICE_KZT || priceKzt > MAX_PRICE_KZT) {
            throw new IllegalArgumentException("Цена должна быть числом от 50 000 до 2 500 000 ₸");
        }
    }
}