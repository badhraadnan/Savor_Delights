package com.resturent.savorDelights.service.IMPL;

import com.resturent.savorDelights.Model.ResponseModel;
import com.resturent.savorDelights.dto.cartItemsDTO;
import com.resturent.savorDelights.entity.Items;
import com.resturent.savorDelights.entity.User;
import com.resturent.savorDelights.entity.cartItems;
import com.resturent.savorDelights.repo.UserRepository;
import com.resturent.savorDelights.repo.cartItemsRepo;
import com.resturent.savorDelights.repo.itemsRepo;
import com.resturent.savorDelights.service.cartItemsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class cartItemsIMPL implements cartItemsService {
    @Autowired
    private cartItemsRepo cartItemsRepo;

    @Autowired
    private itemsRepo itemsRepo;

    @Autowired
    private UserRepository userRepo;

    // addToCart
    @Override
    public ResponseModel addToCart(cartItemsDTO cartItemsDTO) {
        try {
            Optional<User> user = userRepo.findById(cartItemsDTO.getUserId());
            Optional<Items> item = itemsRepo.findById(cartItemsDTO.getItemId());

            if (user.isEmpty()) {
                return new ResponseModel(HttpStatus.NOT_FOUND, null, "User not found");
            }
            if (item.isEmpty()) {
                return new ResponseModel(HttpStatus.NOT_FOUND, null, "Item not found");
            }

            Items items = item.get();
            double basePrice = items.getPrice();
            String qty = cartItemsDTO.getQuantity();

            double finalPrice = switch (qty) {
                case "Half" -> basePrice * 0.55;
                case "Quarter" -> basePrice * 0.35;
                default -> basePrice; // Full
            };

            cartItems cartItem = cartItemsDTO.toEntity(cartItemsDTO, user.get(), item.get());
            cartItem.setPrice(finalPrice);
            cartItems saved = cartItemsRepo.save(cartItem);

            return new ResponseModel(HttpStatus.OK, cartItemsDTO.toDto(saved), "Item added to cart");

        } catch (Exception e) {
            return new ResponseModel(HttpStatus.INTERNAL_SERVER_ERROR, null, "Something went wrong: " + e.getMessage());
        }
    }

    //Get Cart By userId
    @Override
    public ResponseModel getCartByUserId(Long userId) {
        try {
            Optional<User> user = userRepo.findById(userId);
            if (user.isEmpty()) {
                return new ResponseModel(HttpStatus.NOT_FOUND, null, "User not found");
            }

            List<cartItems> cartList = cartItemsRepo.findByUser_UserId(userId);

            List<cartItemsDTO> cartDTOList = cartList.stream()
                    .map(cartItemsDTO::toDto)
                    .toList();

            return new ResponseModel(HttpStatus.OK, cartDTOList, "Cart items retrieved");
        } catch (Exception e) {
            return new ResponseModel(HttpStatus.INTERNAL_SERVER_ERROR, null, "Error: " + e.getMessage());
        }
    }

    //Remove CartItems From Cart
    @Override
    public ResponseModel removeCartItem(Long cartId) {
        try {
            boolean exists = cartItemsRepo.existsById(cartId);
            if (!exists) {
                return new ResponseModel(HttpStatus.NOT_FOUND, null, "Cart item not found");
            }

            cartItemsRepo.deleteById(cartId);
            return new ResponseModel(HttpStatus.OK, null, "Item removed from cart");

        } catch (Exception e) {
            return new ResponseModel(HttpStatus.INTERNAL_SERVER_ERROR, null, "Error: " + e.getMessage());
        }
    }

    //Remove All Cart Items
    @Override
    public ResponseModel clearCartByUserId(Long userId) {
        try {
            Optional<User> user = userRepo.findById(userId);
            if (user.isEmpty()) {
                return new ResponseModel(HttpStatus.NOT_FOUND, null, "User not found");
            }

            List<cartItems> userCart = cartItemsRepo.findByUser_UserId(userId);

            if (userCart.isEmpty()) {
                return new ResponseModel(HttpStatus.NO_CONTENT, null, "Cart already empty");
            }

            cartItemsRepo.deleteAll(userCart);

            return new ResponseModel(HttpStatus.OK, null, "Cart cleared successfully");

        } catch (Exception e) {
            return new ResponseModel(HttpStatus.INTERNAL_SERVER_ERROR, null, "Error: " + e.getMessage());
        }
    }

    //Update Quantity
    @Override
    public ResponseModel updateQuantity(Long cartId, String quantity) {
        try {
            Optional<cartItems> cartItemOpt = cartItemsRepo.findById(cartId);
            if (cartItemOpt.isEmpty()) {
                return new ResponseModel(HttpStatus.NOT_FOUND, null, "Cart item not found");
            }

            cartItems cartItem = cartItemOpt.get();
            cartItem.setQuantity(quantity);

            // Adjust price based on portion size
            double basePrice = itemsRepo.findById(cartItem.getItems().getItemId())
                    .map(Items::getPrice)
                    .orElse(0.0);

            double finalPrice = basePrice; // Default is Full
            if ("Half".equalsIgnoreCase(quantity)) {
                finalPrice = basePrice * 0.55;
            } else if ("Quarter".equalsIgnoreCase(quantity)) {
                finalPrice = basePrice * 0.35;
            }

            cartItem.setPrice(finalPrice);
            cartItemsRepo.save(cartItem);

            return new ResponseModel(HttpStatus.OK, cartItemsDTO.toDto(cartItem), "Quantity and price updated");

        } catch (Exception e) {
            return new ResponseModel(HttpStatus.INTERNAL_SERVER_ERROR, null, "Error: " + e.getMessage());
        }
    }


}
