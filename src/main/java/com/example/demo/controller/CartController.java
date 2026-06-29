package com.example.demo.controller;

import com.example.demo.entity.Product;
import com.example.demo.entity.User;
import com.example.demo.service.CartService;
import com.example.demo.service.ProductService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/cart")
public class CartController {

    private final CartService cartService;
    private final ProductService productService;

    public CartController(CartService cartService, ProductService productService) {
        this.cartService = cartService;
        this.productService = productService;
    }

    @GetMapping
    public String cart(Model model, HttpSession session) {
        User user = (User) session.getAttribute("user");
        model.addAttribute("cartItems", cartService.findByUser(user.getId()));
        model.addAttribute("totalAmount", cartService.getCartTotal(user.getId()));
        return "cart";
    }

    @PostMapping("/add")
    public String addToCart(@RequestParam Long productId,
                            @RequestParam(defaultValue = "1") int quantity,
                            HttpSession session,
                            RedirectAttributes redirectAttributes) {
        User user = (User) session.getAttribute("user");
        Product product = productService.findById(productId)
                .orElseThrow(() -> new RuntimeException("商品不存在"));
        cartService.addToCart(user, product, quantity);
        redirectAttributes.addFlashAttribute("success", "已添加到购物车");
        return "redirect:/products/" + productId;
    }

    @PostMapping("/update")
    public String updateCart(@RequestParam Long cartItemId,
                             @RequestParam int quantity,
                             RedirectAttributes redirectAttributes) {
        cartService.updateQuantity(cartItemId, quantity);
        return "redirect:/cart";
    }

    @PostMapping("/remove")
    public String removeCart(@RequestParam Long cartItemId,
                             RedirectAttributes redirectAttributes) {
        cartService.removeFromCart(cartItemId);
        return "redirect:/cart";
    }
}
