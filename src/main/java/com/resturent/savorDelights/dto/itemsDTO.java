package com.resturent.savorDelights.dto;

import com.resturent.savorDelights.Enum.Status;
import com.resturent.savorDelights.entity.Category;
import com.resturent.savorDelights.entity.Items;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class itemsDTO {

    private Long itemId;

    private String name;

    private Long catId;

    private String description;

    private Double price;

    private String imageUrl;

    @Enumerated(EnumType.STRING)
    private Status status;

    public static Items toEntity(itemsDTO itemsDTO, Category category) {
        return Items.builder()
                .name(itemsDTO.getName())
                .category(category)
                .description(itemsDTO.getDescription())
                .price(itemsDTO.getPrice())
                .imageUrl(itemsDTO.getImageUrl())
                .status(Status.ACTIVE)
                .build();
    }

    public static itemsDTO toDto(Items items) {
        return itemsDTO.builder()
                .itemId(items.getItemId())
                .name(items.getName())
                .catId(items.getItemId())
                .description(items.getDescription())
                .price(items.getPrice())
                .imageUrl(items.getImageUrl())
                .status(items.getStatus())
                .build();
    }


    public void toUpdate(itemsDTO itemsDTO, Items items, Category category) {

        if (itemsDTO.getName() != null && !itemsDTO.getName().isBlank()) {
            items.setName(itemsDTO.getName());
        }
        if (itemsDTO.getDescription() != null && !itemsDTO.getDescription().isBlank()) {
            items.setDescription(itemsDTO.getDescription());
        }
        if (itemsDTO.getPrice() != null && itemsDTO.getPrice() > 0) {
            items.setPrice(itemsDTO.getPrice());
        }
        if (itemsDTO.getImageUrl() != null && !itemsDTO.getImageUrl().isBlank()) {
            items.setImageUrl(itemsDTO.getImageUrl());
        }
        if (category != null) {
            items.setCategory(category);
        }

        items.setUpdatedAt(LocalDateTime.now());
    }

}
