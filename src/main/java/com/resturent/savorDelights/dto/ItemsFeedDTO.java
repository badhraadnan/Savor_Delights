package com.resturent.savorDelights.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ItemsFeedDTO {
    private Long itemId;

    private String name;

    private Long catId;

    private String category_name;

    private String description;

    private Double price;

    private String imageUrl;

    public ItemsFeedDTO(Long itemId, String name, Long catId, String category_name,
                        String description, Double price, String imageUrl) {
        this.itemId = itemId;
        this.name = name;
        this.catId = catId;
        this.category_name = category_name;
        this.description = description;
        this.price = price;
        this.imageUrl = imageUrl;
    }



}
