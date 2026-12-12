package com.project.restaurantpreorder.service;

import com.project.restaurantpreorder.dto.MenuItemDTO;
import com.project.restaurantpreorder.model.MenuItem;
import com.project.restaurantpreorder.repository.MenuItemRepository;
import com.project.restaurantpreorder.repository.RestaurantRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MenuItemService {


    private final RestaurantRepository restaurantRepository;
    private final JWTService jWTService;
    private final MenuItemRepository menuItemRepository;

    public MenuItemService(RestaurantRepository restaurantRepository, JWTService jWTService, MenuItemRepository menuItemRepository) {
        this.restaurantRepository = restaurantRepository;
        this.jWTService = jWTService;
        this.menuItemRepository = menuItemRepository;
    }

    public Long addMenuItem(String token, MenuItemDTO item) {
        try {
            Long accountId = getAccountId(token);
            MenuItem menuItem = MenuItem.builder()
                    .category(item.getCategory())
                    .description(item.getDescription())
                    .image("/xxx")
                    .name(item.getName())
                    .price(item.getPrice())
                    .veg(item.getVeg())
                    .restaurant(restaurantRepository.getReferenceById(accountId))
                    .build();
            MenuItem saved = menuItemRepository.save(menuItem);
            return saved.getId();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private Long getAccountId(String authToken) {
        String token = null;
        Long accountId = null;
        if(authToken!=null && authToken.startsWith("bearer ")){
            token = authToken.substring(7);
        }
        if(token!=null){
            accountId = jWTService.extractAccountId(token);
        }
        if(accountId==null){
            throw new RuntimeException("Can't extract account id");
        }
        return accountId;
    }

    public List<MenuItemDTO> getMenu(Long restaurantId) {
        return menuItemRepository.getAllByRestaurant_AccountId(restaurantId)
                .stream()
                .map(item-> MenuItemDTO
                        .builder()
                        .category(item.getCategory())
                        .description(item.getDescription())
                        .name(item.getName())
                        .price(item.getPrice())
                        .veg(item.getVeg())
                        .build())
                .toList();
    }
}
