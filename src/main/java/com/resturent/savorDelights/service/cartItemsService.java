package com.resturent.savorDelights.service;

import com.resturent.savorDelights.Model.ResponseModel;
import com.resturent.savorDelights.dto.cartItemsDTO;

public interface cartItemsService {
    ResponseModel addToCart(cartItemsDTO itemsDTO);

    ResponseModel getCartByUserId(Long userId);

    ResponseModel removeCartItem(Long cartId);

    ResponseModel clearCartByUserId(Long userId);

    ResponseModel updateQuantity(Long cartId, String quantity);

}
