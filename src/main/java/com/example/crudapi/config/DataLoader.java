package com.example.crudapi.config;

import com.example.crudapi.entity.Product;
import com.example.crudapi.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final ProductRepository productRepository;

    @Override
    public void run(String... args) {
        productRepository.saveAll(Arrays.asList(
            new Product("Laptop Pro 15", "High-performance laptop with 15-inch display, 16GB RAM, 512GB SSD", 1299.99),
            new Product("Wireless Mouse", "Ergonomic wireless mouse with precision tracking", 29.99),
            new Product("USB-C Hub", "7-in-1 USB-C hub with HDMI, USB 3.0, and SD card reader", 49.99),
            new Product("Mechanical Keyboard", "RGB backlit mechanical keyboard with blue switches", 89.99),
            new Product("4K Monitor", "27-inch 4K UHD monitor with HDR support", 399.99),
            new Product("Webcam HD", "1080p webcam with auto-focus and built-in microphone", 79.99),
            new Product("External SSD 1TB", "Portable external SSD with 1TB storage capacity", 119.99),
            new Product("Bluetooth Headphones", "Noise-cancelling wireless headphones with 30-hour battery", 149.99),
            new Product("USB Flash Drive 64GB", "High-speed USB 3.0 flash drive", 15.99),
            new Product("Laptop Stand", "Adjustable aluminum laptop stand with cooling ventilation", 39.99),
            new Product("Phone Charger", "Fast charging 20W USB-C power adapter", 24.99),
            new Product("Cable Organizer", "Desktop cable management system", 12.99),
            new Product("Desk Lamp", "LED desk lamp with adjustable brightness and color temperature", 34.99),
            new Product("Portable Charger", "20000mAh power bank with dual USB ports", 44.99),
            new Product("Screen Protector", "Tempered glass screen protector for 15-inch laptops", 19.99)
        ));
    }
}
