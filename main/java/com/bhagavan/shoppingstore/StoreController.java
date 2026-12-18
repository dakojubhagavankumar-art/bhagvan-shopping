
package com.bhagavan.shoppingstore;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
public class StoreController {

    private final List<Product> products = List.of(

        new Product(1, "Wireless Headphones",
                "Clear sound for music and calls.",
                1499, "🎧"),

        new Product(2, "Smart Watch",
                "A simple watch for everyday use.",
                2299, "⌚"),

        new Product(3, "Backpack",
                "A useful bag for work and travel.",
                999, "🎒"),

        new Product(4, "Bluetooth Speaker",
                "Compact speaker for your desk.",
                1299, "🔊"),

        new Product(5, "Running Shoes",
                "Comfortable shoes for daily walks.",
                1799, "👟"),

        new Product(6, "Desk Lamp",
                "A bright lamp for your study table.",
                699, "💡")
    );

    @GetMapping("/")
    public String home(Model model,
                       HttpSession session) {

        model.addAttribute("products", products);
        model.addAttribute(
            "cartCount", getCart(session).size()
        );

        return "index";
    }

    @PostMapping("/cart/add")
    public String addToCart(
            @RequestParam int productId,
            HttpSession session) {

        products.stream()
            .filter(p -> p.getId() == productId)
            .findFirst()
            .ifPresent(p -> getCart(session).add(p));

        return "redirect:/";
    }

    @GetMapping("/cart")
    public String cart(Model model,
                       HttpSession session) {

        List<Product> cart = getCart(session);

        double total = cart.stream()
            .mapToDouble(Product::getPrice)
            .sum();

        model.addAttribute("cart", cart);
        model.addAttribute("total", total);

        return "cart";
    }

    @PostMapping("/cart/clear")
    public String clearCart(HttpSession session) {

        getCart(session).clear();

        return "redirect:/cart";
    }

    private List<Product> getCart(HttpSession session) {

        @SuppressWarnings("unchecked")
        List<Product> cart =
            (List<Product>) session.getAttribute("cart");

        if (cart == null) {

            cart = new ArrayList<>();

            session.setAttribute("cart", cart);
        }

        return cart;
    }
}

