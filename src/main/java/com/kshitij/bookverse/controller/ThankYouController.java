package com.kshitij.bookverse.controller;

import com.kshitij.bookverse
.model.Order;
import com.kshitij.bookverse
.model.User;
import com.kshitij.bookverse
.service.AuthService;
import com.kshitij.bookverse
.service.CartService;
import com.kshitij.bookverse
.service.profile.ProfileInformationService;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@Controller
public class ThankYouController {

    final AuthService authService;
    final ProfileInformationService profileInformationService;
    final CartService cartService;
    Order order;

    public ThankYouController(AuthService authService,
                              ProfileInformationService profileInformationService,
                              CartService cartService) {
        this.authService = authService;
        this.profileInformationService = profileInformationService;
        this.cartService = cartService;
    }

    @RequestMapping(value = "/thank-you", method = RequestMethod.GET)
    public String showThankYouPage(Model model) {
        UserDetails userDetails = authService.getUserDetails();
        User user = profileInformationService.getByEmail(userDetails.getUsername());
        model.addAttribute("user", user);

        for (Order o : user.getOrders()) {
            if (o.getPaymentStatus() == Order.PaymentStatus.NULL) {
                order = o;
            }
        }

        order.setPaymentStatus(Order.PaymentStatus.COMPLETED);
        profileInformationService.save(user);
        model.addAttribute("order", order);
        return "thank-you";
    }
}
