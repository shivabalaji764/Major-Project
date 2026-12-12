package com.project.restaurantpreorder.controller;

import com.project.restaurantpreorder.dto.MenuItemDTO;
import com.project.restaurantpreorder.model.MenuItem;
import com.project.restaurantpreorder.service.MenuItemService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/menu")
public class MenuItemController {

    private final MenuItemService menuItemService;

    public MenuItemController(MenuItemService menuItemService) {
        this.menuItemService = menuItemService;
    }

    @GetMapping("/get/{restaurantId}")
    public ResponseEntity<?> getMenu(@PathVariable Long restaurantId){
        try{
            List<MenuItemDTO> menu = menuItemService.getMenu(restaurantId);
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(menu);
        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(e.getMessage());
        }
    }
}
