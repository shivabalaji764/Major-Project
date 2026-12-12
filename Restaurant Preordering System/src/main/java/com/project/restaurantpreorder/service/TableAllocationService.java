
package com.project.restaurantpreorder.service;

import com.project.restaurantpreorder.model.RestaurantTable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
public class TableAllocationService {

    public List<RestaurantTable> findBestFit(List<RestaurantTable> availableTables, int guestCount) {
        if (guestCount <= 0 || availableTables.isEmpty()) {
            return List.of();
        }

        List<RestaurantTable> tables = availableTables.stream()
                .sorted(Comparator.comparing(RestaurantTable::getTableId))
                .toList();

        int totalCapacity = tables.stream()
                .mapToInt(RestaurantTable::getTableCapacity)
                .sum();

        if (totalCapacity < guestCount) {
            return List.of();
        }

        List<RestaurantTable>[] dp = new ArrayList[totalCapacity + 1];

        dp[0] = new ArrayList<>();

        for (RestaurantTable table : tables) {
            int capacity = table.getTableCapacity();
            for (int current = totalCapacity; current >= capacity; current--) {
                if (dp[current - capacity] == null) {
                    continue;
                }

                List<RestaurantTable> candidate = new ArrayList<>(dp[current - capacity]);

                candidate.add(table);

                if (dp[current] == null ||
                        candidate.size() < dp[current].size()) {

                    dp[current] = candidate;
                }
            }
        }

        List<RestaurantTable> bestFit = null;

        for (int capacity = guestCount; capacity <= totalCapacity; capacity++) {

            List<RestaurantTable> candidate = dp[capacity];

            if (candidate == null) {
                continue;
            }

            if (bestFit == null || candidate.size() < bestFit.size()) {
                bestFit = candidate;
            }
        }

        return bestFit == null ? List.of() : bestFit;
    }
}
