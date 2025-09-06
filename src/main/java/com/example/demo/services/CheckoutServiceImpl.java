package com.example.demo.services;

import com.example.demo.dao.CartItemRepository;
import com.example.demo.dao.CartRepository;
import com.example.demo.entities.Cart;
import com.example.demo.entities.CartItem;
import com.example.demo.entities.Customer;
import com.example.demo.entities.StatusType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Set;
import java.util.UUID;

@Service
public class CheckoutServiceImpl implements Checkout {

    @Autowired
    private final CartItemRepository cartItemRepository;

    @Autowired
    private final CartRepository cartRepository;

    public CheckoutServiceImpl(CartRepository cartRepository, CartItemRepository cartItemRepository) {
        this.cartItemRepository = cartItemRepository;
        this.cartRepository = cartRepository;
    }

    @Override
    @Transactional
    public PurchaseResponse placeOrder(Purchase purchase) {
        // Retrieve cart and customer from the purchase
        Cart cart = purchase.getCart();
        Customer customer = purchase.getCustomer();

        //Set cartItems
        Set<CartItem> cartItems = purchase.getCartItems();

        // Generate order tracking number
        String orderTrackingNumber = UUID.randomUUID().toString();
        cart.setOrderTrackingNumber(orderTrackingNumber);

        // Set cart status to "ordered"
        cart.setStatus(StatusType.ordered);

        //Add cart items to cart
        cartItems.forEach(cart::add);

        // Set cart reference for each cart item
        cartItems.forEach(cartItem -> cartItem.setCart(cart));

        // Set create date and update date for each cart item
        LocalDateTime now = LocalDateTime.now();
        cartItems.forEach(cartItem -> cartItem.setCreateDate(now));
        cartItems.forEach(cartItem -> cartItem.setLastUpdate(now));


        //save cart
        cartRepository.save(cart);


        return new PurchaseResponse(orderTrackingNumber);






    }


}
