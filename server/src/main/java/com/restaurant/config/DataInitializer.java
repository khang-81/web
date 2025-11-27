package com.restaurant.config;

import com.restaurant.entity.Menu;
import com.restaurant.repository.MenuRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class DataInitializer implements CommandLineRunner {
    
    @Autowired
    private MenuRepository menuRepository;
    
    @Override
    public void run(String... args) {
        if (menuRepository.count() == 0) {
            // Sample menu items
            Menu menu1 = new Menu();
            menu1.setName("Burger Deluxe");
            menu1.setDescription("Juicy beef burger with fresh vegetables");
            menu1.setPrice(new BigDecimal("12.99"));
            menu1.setImage("https://via.placeholder.com/300x200");
            menu1.setCategory("Burger");
            menu1.setRating(4.5);
            menu1.setReviewCount(120);
            menu1.setPrepTimeMinutes(15);
            menuRepository.save(menu1);
            
            Menu menu2 = new Menu();
            menu2.setName("Margherita Pizza");
            menu2.setDescription("Classic Italian pizza with mozzarella and basil");
            menu2.setPrice(new BigDecimal("15.99"));
            menu2.setImage("https://via.placeholder.com/300x200");
            menu2.setCategory("Pizza");
            menu2.setRating(4.8);
            menu2.setReviewCount(200);
            menu2.setPrepTimeMinutes(20);
            menuRepository.save(menu2);
            
            Menu menu3 = new Menu();
            menu3.setName("Chocolate Cake");
            menu3.setDescription("Rich chocolate cake with cream");
            menu3.setPrice(new BigDecimal("8.99"));
            menu3.setImage("https://via.placeholder.com/300x200");
            menu3.setCategory("Dessert");
            menu3.setRating(4.7);
            menu3.setReviewCount(150);
            menu3.setPrepTimeMinutes(5);
            menuRepository.save(menu3);
        }
    }
}

