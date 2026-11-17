package kz.atu.lab12.repository;

import kz.atu.lab12.model.Smartphone;
import java.io.File;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SmartphoneRepository {
    private static final String URL = "jdbc:sqlite:smartphones.db";

    public void initializeDatabase() throws SQLException {
        // Удаляем старую базу, чтобы гарантированно обновить схему и данные при запуске
        File dbFile = new File("smartphones.db");
        if (dbFile.exists()) {
            dbFile.delete();
        }

        String sql = """
            CREATE TABLE IF NOT EXISTS smartphones (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                brand TEXT NOT NULL,
                model TEXT NOT NULL,
                price REAL NOT NULL CHECK (price >= 0),
                cpu TEXT, ram TEXT, camera TEXT, battery TEXT, display TEXT
            )""";
        try (Connection c = DriverManager.getConnection(URL);
             Statement st = c.createStatement()) {
            st.execute(sql);
        }
        initDefaultData();
    }

    private void initDefaultData() throws SQLException {
        if (findAll().isEmpty()) {
            // Apple
            insert("Apple", "iPhone 15 Pro Max", 1299.99, "A17 Pro", "8 GB", "48+12+12 MP", "4441 mAh", "6.7\" OLED 120Hz");
            insert("Apple", "iPhone 15 Pro", 1099.99, "A17 Pro", "8 GB", "48+12+12 MP", "3274 mAh", "6.1\" OLED 120Hz");
            insert("Apple", "iPhone 15", 899.00, "A16 Bionic", "6 GB", "48+12 MP", "3349 mAh", "6.1\" OLED 60Hz");
            insert("Apple", "iPhone 14", 799.00, "A15 Bionic", "6 GB", "12+12 MP", "3279 mAh", "6.1\" OLED 60Hz");
            insert("Apple", "iPhone 13", 699.00, "A15 Bionic", "4 GB", "12+12 MP", "3240 mAh", "6.1\" OLED 60Hz");
            insert("Apple", "iPhone SE (2022)", 429.00, "A15 Bionic", "4 GB", "12 MP", "2018 mAh", "4.7\" IPS 60Hz");

            // Samsung
            insert("Samsung", "Galaxy S24 Ultra", 1299.50, "Snapdragon 8 Gen 3", "12 GB", "200+50+12+10 MP", "5000 mAh", "6.8\" AMOLED 120Hz");
            insert("Samsung", "Galaxy S24+", 999.99, "Exynos 2400", "12 GB", "50+10+12 MP", "4900 mAh", "6.7\" AMOLED 120Hz");
            insert("Samsung", "Galaxy S24", 799.99, "Exynos 2400", "8 GB", "50+10+12 MP", "4000 mAh", "6.2\" AMOLED 120Hz");
            insert("Samsung", "Galaxy Z Fold 5", 1799.00, "Snapdragon 8 Gen 2", "12 GB", "50+12+10 MP", "4400 mAh", "7.6\" Foldable 120Hz");
            insert("Samsung", "Galaxy Z Flip 5", 999.00, "Snapdragon 8 Gen 2", "8 GB", "12+12 MP", "3700 mAh", "6.7\" Foldable 120Hz");
            insert("Samsung", "Galaxy A54", 349.99, "Exynos 1380", "8 GB", "50+12+5 MP", "5000 mAh", "6.4\" AMOLED 120Hz");
            insert("Samsung", "Galaxy A34", 299.00, "Dimensity 1080", "6 GB", "48+8+5 MP", "5000 mAh", "6.6\" AMOLED 120Hz");
            insert("Samsung", "Galaxy M14", 199.00, "Exynos 1330", "4 GB", "50+2 MP", "6000 mAh", "6.6\" PLS LCD 90Hz");

            // Xiaomi
            insert("Xiaomi", "Xiaomi 14 Ultra", 1099.00, "Snapdragon 8 Gen 3", "16 GB", "50+50+50+50 MP", "5300 mAh", "6.73\" AMOLED 120Hz");
            insert("Xiaomi", "Xiaomi 13T Pro", 799.00, "Dimensity 9200+", "12 GB", "50+50+12 MP", "5000 mAh", "6.67\" AMOLED 144Hz");
            insert("Xiaomi", "Redmi Note 13 Pro", 299.00, "Snapdragon 7s Gen 2", "8 GB", "200+8+2 MP", "5100 mAh", "6.67\" AMOLED 120Hz");
            insert("Xiaomi", "Redmi Note 13", 199.99, "Dimensity 6080", "6 GB", "108+8+2 MP", "5000 mAh", "6.67\" AMOLED 120Hz");
            insert("Xiaomi", "Redmi 13C", 129.00, "Helio G85", "4 GB", "50+2+2 MP", "5000 mAh", "6.74\" IPS LCD 90Hz");
            insert("Xiaomi", "POCO X6 Pro", 349.00, "Dimensity 8300-Ultra", "8 GB", "64+8+2 MP", "5000 mAh", "6.67\" AMOLED 120Hz");

            // Google
            insert("Google", "Pixel 8 Pro", 999.00, "Google Tensor G3", "12 GB", "50+48+48 MP", "5050 mAh", "6.7\" LTPO OLED 120Hz");
            insert("Google", "Pixel 8", 799.00, "Google Tensor G3", "8 GB", "50+12 MP", "4575 mAh", "6.2\" OLED 120Hz");
            insert("Google", "Pixel 7a", 499.00, "Google Tensor G2", "8 GB", "64+13 MP", "4385 mAh", "6.1\" OLED 90Hz");
            insert("Google", "Pixel 7", 599.00, "Google Tensor G2", "8 GB", "50+12 MP", "4355 mAh", "6.3\" OLED 90Hz");

            // Huawei
            insert("Huawei", "P60 Pro", 1099.00, "Snapdragon 8+ Gen 1", "8 GB", "48+13+48 MP", "4815 mAh", "6.67\" LTPO OLED 120Hz");
            insert("Huawei", "Mate 60 Pro", 1199.00, "Kirin 9000s", "12 GB", "50+48+12 MP", "5000 mAh", "6.82\" LTPO OLED 120Hz");
            insert("Huawei", "Nova 12", 499.00, "Snapdragon 778G", "8 GB", "50+8 MP", "4600 mAh", "6.7\" OLED 120Hz");

            // Oppo
            insert("Oppo", "Find X7 Ultra", 1099.00, "Snapdragon 8 Gen 3", "16 GB", "50+50+50+50 MP", "5000 mAh", "6.82\" LTPO AMOLED 120Hz");
            insert("Oppo", "Reno 11 Pro", 549.00, "Dimensity 8200", "12 GB", "50+8+2 MP", "4700 mAh", "6.7\" AMOLED 120Hz");
            insert("Oppo", "A98", 299.00, "Snapdragon 695", "8 GB", "64+2 MP", "5000 mAh", "6.72\" LCD 120Hz");

            // Vivo
            insert("Vivo", "X100 Pro", 999.00, "Dimensity 9300", "16 GB", "50+50+50 MP", "5400 mAh", "6.78\" LTPO AMOLED 120Hz");
            insert("Vivo", "V30 Pro", 499.00, "Dimensity 8200", "12 GB", "50+50 MP", "5000 mAh", "6.78\" AMOLED 120Hz");
            insert("Vivo", "Y100", 249.00, "Snapdragon 695", "8 GB", "50+2 MP", "5000 mAh", "6.64\" AMOLED 120Hz");

            // Realme
            insert("Realme", "GT 5 Pro", 649.00, "Snapdragon 8 Gen 3", "12 GB", "50+8+50 MP", "5400 mAh", "6.78\" LTPO AMOLED 144Hz");
            insert("Realme", "Realme 12 Pro+", 399.00, "Snapdragon 7s Gen 2", "12 GB", "50+64+8 MP", "5000 mAh", "6.7\" AMOLED 120Hz");
            insert("Realme", "Narzo 60", 199.00, "Dimensity 6020", "8 GB", "64+2 MP", "5000 mAh", "6.43\" AMOLED 90Hz");
        }
    }

    public List<Smartphone> findAll() throws SQLException {
        List<Smartphone> result = new ArrayList<>();
        String sql = "SELECT * FROM smartphones ORDER BY id";
        try (Connection c = DriverManager.getConnection(URL);
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                result.add(new Smartphone(
                        rs.getInt("id"), rs.getString("brand"), rs.getString("model"),
                        rs.getDouble("price"), rs.getString("cpu"), rs.getString("ram"),
                        rs.getString("camera"), rs.getString("battery"), rs.getString("display")));
            }
        }
        return result;
    }

    public void insert(String brand, String model, double price, String cpu, String ram, String camera, String battery, String display) throws SQLException {
        String sql = "INSERT INTO smartphones(brand, model, price, cpu, ram, camera, battery, display) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection c = DriverManager.getConnection(URL);
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, brand); ps.setString(2, model); ps.setDouble(3, price);
            ps.setString(4, cpu); ps.setString(5, ram); ps.setString(6, camera);
            ps.setString(7, battery); ps.setString(8, display);
            ps.executeUpdate();
        }
    }

    public int update(int id, String brand, String model, double price, String cpu, String ram, String camera, String battery, String display) throws SQLException {
        String sql = "UPDATE smartphones SET brand=?, model=?, price=?, cpu=?, ram=?, camera=?, battery=?, display=? WHERE id=?";
        try (Connection c = DriverManager.getConnection(URL);
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, brand); ps.setString(2, model); ps.setDouble(3, price);
            ps.setString(4, cpu); ps.setString(5, ram); ps.setString(6, camera);
            ps.setString(7, battery); ps.setString(8, display); ps.setInt(9, id);
            return ps.executeUpdate();
        }
    }

    public int delete(int id) throws SQLException {
        try (Connection c = DriverManager.getConnection(URL);
             PreparedStatement ps = c.prepareStatement("DELETE FROM smartphones WHERE id=?")) {
            ps.setInt(1, id);
            return ps.executeUpdate();
        }
    }
}