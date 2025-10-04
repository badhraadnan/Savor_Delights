package com.resturent.savorDelights.dto;

import com.resturent.savorDelights.entity.Items;
import com.resturent.savorDelights.entity.User;
import com.resturent.savorDelights.entity.cartItems;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class cartItemsDTO {
    private Long cartId;

    private Long userId;

    private Long itemId;

    private String name;
    private String imageUrl;
    private Double price;
    private String quantity;

    public static cartItems toEntity(cartItemsDTO cartItemsDTO, User user, Items items){
        return cartItems.builder()
                .user(user)
                .items(items)
                .name(cartItemsDTO.getName())
                .imageUrl(cartItemsDTO.getImageUrl())
                .price(cartItemsDTO.getPrice())
                .quantity(cartItemsDTO.getQuantity())
                .build();
    }

    public static cartItemsDTO toDto(cartItems cartItems){
        return cartItemsDTO.builder()
                .cartId(cartItems.getCartId())
                .userId(cartItems.getUser().getUserId())
                .itemId(cartItems.getItems().getItemId())
                .name(cartItems.getName())
                .imageUrl(cartItems.getImageUrl())
                .price(cartItems.getPrice())
                .quantity(cartItems.getQuantity())
                .build();
    }
}
