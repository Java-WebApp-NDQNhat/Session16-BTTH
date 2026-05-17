package com.re.miniecommerce.controller;

import com.re.miniecommerce.dto.CheckoutForm;
import com.re.miniecommerce.dto.ShoppingCart;
import com.re.miniecommerce.exception.InsufficientStockException;
import com.re.miniecommerce.service.CartService;
import com.re.miniecommerce.service.OrderService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequiredArgsConstructor
@RequestMapping("/checkout")
public class CheckoutController {
    private final CartService cartService;
    private final OrderService orderService;

    @GetMapping
    public String checkout(HttpSession session, Model model) {
        model.addAttribute("cart", cartService.getCart(session));
        if (!model.containsAttribute("checkoutForm")) {
            model.addAttribute("checkoutForm", new CheckoutForm());
        }
        return "checkout";
    }

    @PostMapping
    public String confirm(@Valid @ModelAttribute("checkoutForm") CheckoutForm checkoutForm,
                          BindingResult bindingResult,
                          HttpSession session,
                          RedirectAttributes redirectAttributes,
                          Model model) {
        ShoppingCart cart = cartService.getCart(session);
        if (bindingResult.hasErrors()) {
            model.addAttribute("cart", cart);
            return "checkout";
        }

        try {
            orderService.placeOrder(checkoutForm, cart);
            cartService.clear(session);
            redirectAttributes.addFlashAttribute("message", "Đặt hàng thành công");
            return "redirect:/";
        } catch (InsufficientStockException ex) {
            redirectAttributes.addFlashAttribute("error", ex.getMessage());
            return "redirect:/cart";
        } catch (IllegalStateException ex) {
            redirectAttributes.addFlashAttribute("error", ex.getMessage());
            return "redirect:/cart";
        }
    }
}

