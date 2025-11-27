package com.restaurant.controller;

import com.restaurant.entity.Menu;
import com.restaurant.repository.MenuRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/menus")
@CrossOrigin(origins = "*")
public class MenuController {
    
    @Autowired
    private MenuRepository menuRepository;
    
    @GetMapping
    public ResponseEntity<List<Menu>> getAllMenus(@RequestParam(required = false) String category) {
        if (category != null && !category.isEmpty() && !category.equals("All")) {
            return ResponseEntity.ok(menuRepository.findByCategory(category));
        }
        return ResponseEntity.ok(menuRepository.findAll());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Menu> getMenuById(@PathVariable Long id) {
        Optional<Menu> menu = menuRepository.findById(id);
        return menu.map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping
    public ResponseEntity<Menu> createMenu(@RequestBody Menu menu) {
        return ResponseEntity.ok(menuRepository.save(menu));
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Menu> updateMenu(@PathVariable Long id, @RequestBody Menu menuDetails) {
        Optional<Menu> menuOpt = menuRepository.findById(id);
        if (menuOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        
        Menu menu = menuOpt.get();
        menu.setName(menuDetails.getName());
        menu.setDescription(menuDetails.getDescription());
        menu.setPrice(menuDetails.getPrice());
        menu.setImage(menuDetails.getImage());
        menu.setCategory(menuDetails.getCategory());
        menu.setAvailable(menuDetails.getAvailable());
        
        return ResponseEntity.ok(menuRepository.save(menu));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMenu(@PathVariable Long id) {
        if (menuRepository.existsById(id)) {
            menuRepository.deleteById(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}

