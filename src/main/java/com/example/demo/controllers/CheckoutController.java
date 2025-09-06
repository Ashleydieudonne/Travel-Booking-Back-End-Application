package com.example.demo.controllers;


import com.example.demo.services.Checkout;
import com.example.demo.services.Purchase;
import com.example.demo.services.PurchaseResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@CrossOrigin("http://localhost:4200")
@RestController
@RequestMapping("api/checkout")
public class CheckoutController {

    private Checkout checkout;

    @Autowired
    public CheckoutController(Checkout checkout){
        this.checkout = checkout;
    }

    @PostMapping("/purchase")
   public PurchaseResponse placeOrder(@RequestBody Purchase purchase){
        PurchaseResponse purchaseResponse = checkout.placeOrder(purchase);

        return purchaseResponse;
    }

}


