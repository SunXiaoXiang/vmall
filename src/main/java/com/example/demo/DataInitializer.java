package com.example.demo;

import com.example.demo.entity.Category;
import com.example.demo.entity.Product;
import com.example.demo.entity.User;
import com.example.demo.repository.CategoryRepository;
import com.example.demo.repository.ProductRepository;
import com.example.demo.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;

    public DataInitializer(UserRepository userRepository, CategoryRepository categoryRepository, ProductRepository productRepository) {
        this.userRepository = userRepository;
        this.categoryRepository = categoryRepository;
        this.productRepository = productRepository;
    }

    @Override
    public void run(String... args) {
        if (userRepository.count() > 0) return;

        // Create users
        User admin = new User("admin", "admin123", "admin@vmall.com", User.Role.ADMIN);
        User user = new User("user", "user123", "user@vmall.com", User.Role.USER);
        userRepository.save(admin);
        userRepository.save(user);

        // Create categories
        Category phones = categoryRepository.save(new Category("手机"));
        Category laptops = categoryRepository.save(new Category("电脑"));
        Category earphones = categoryRepository.save(new Category("耳机"));
        Category tablets = categoryRepository.save(new Category("平板"));
        Category accessories = categoryRepository.save(new Category("配件"));

        // Create products
        createProduct("iPhone 16 Pro", "Apple 最新旗舰手机，A18 Pro 芯片", 8999.0, 50, phones);
        createProduct("Samsung Galaxy S25", "三星旗舰，骁龙 8 Gen4", 6999.0, 30, phones);
        createProduct("Xiaomi 15 Pro", "小米旗舰，徕卡影像", 4999.0, 100, phones);

        createProduct("MacBook Pro 14", "M4 Pro 芯片，专业创作本", 14999.0, 20, laptops);
        createProduct("ThinkPad X1 Carbon", "商务轻薄本标杆", 9999.0, 15, laptops);
        createProduct("Dell XPS 15", "4K OLED 屏幕", 12999.0, 10, laptops);

        createProduct("AirPods Pro 3", "主动降噪，空间音频", 1899.0, 200, earphones);
        createProduct("Sony WH-1000XM6", "头戴式降噪王者", 2499.0, 80, earphones);
        createProduct("Samsung Galaxy Buds", "性价比之选", 699.0, 150, earphones);

        createProduct("iPad Pro 13", "M4 芯片，OLED 屏幕", 9999.0, 25, tablets);
        createProduct("Samsung Galaxy Tab S10", "安卓平板旗舰", 5999.0, 35, tablets);
        createProduct("Xiaomi Pad 7 Pro", "高性价比平板", 2499.0, 60, tablets);

        createProduct("Apple Watch Ultra 3", "户外运动手表", 5999.0, 40, accessories);
        createProduct("MagSafe 充电器", "15W 无线快充", 299.0, 500, accessories);
        createProduct("Logitech MX Master 4", "办公鼠标旗舰", 799.0, 120, accessories);
    }

    private void createProduct(String name, String description, double price, int stock, Category category) {
        Product product = new Product();
        product.setName(name);
        product.setDescription(description);
        product.setPrice(price);
        product.setStock(stock);
        product.setCategory(category);
        productRepository.save(product);
    }
}
