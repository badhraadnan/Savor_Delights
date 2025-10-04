package com.resturent.savorDelights.controller;


import com.resturent.savorDelights.Model.ResponseModel;
import com.resturent.savorDelights.dto.cartItemsDTO;
import com.resturent.savorDelights.service.cartItemsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/savor/delights/cart")
@CrossOrigin(origins = "*")
public class cartController {

    @Autowired
    private cartItemsService cartItemsService;

    @PostMapping("/add")
    public ResponseModel addToCart(@RequestBody cartItemsDTO cartItemsDTO) {
        return cartItemsService.addToCart(cartItemsDTO);
    }

    @GetMapping("/{userId}")
    public ResponseModel getCart(@PathVariable Long userId) {
        return cartItemsService.getCartByUserId(userId);
    }

    @DeleteMapping("/remove/{cartId}")
    public ResponseModel removeCartItem(@PathVariable Long cartId) {
        return cartItemsService.removeCartItem(cartId);
    }

    @DeleteMapping("/clear/{userId}")
    public ResponseModel clearCart(@PathVariable Long userId) {
        return cartItemsService.clearCartByUserId(userId);
    }

    @PutMapping("/update")
    public ResponseModel updateQuantity(@RequestParam Long cartId, @RequestParam String quantity) {
        return cartItemsService.updateQuantity(cartId, quantity);
    }

}
