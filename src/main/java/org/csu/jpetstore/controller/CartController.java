package org.csu.jpetstore.controller;

import jakarta.servlet.http.HttpSession;
import org.csu.jpetstore.domain.Account;
import org.csu.jpetstore.domain.Cart;
import org.csu.jpetstore.domain.CartItem;
import org.csu.jpetstore.domain.Item;
import org.csu.jpetstore.service.CartService;
import org.csu.jpetstore.service.CatalogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/cart")
public class CartController {

    @Autowired
    private CartService cartService;

    @Autowired
    private CatalogService catalogService;

    // 查看购物车
    @GetMapping("/view")
    public String viewCart(HttpSession session, Model model) {
        return "cart/cart";
//        Account account = (Account) session.getAttribute("account");
//        if (account == null) {
//            return "/Account/signon";
//        }
//
//        List<CartItem> cartItems = cartService.getCartItems(account.getUsername());
//        Cart cart = new Cart();
//        for (CartItem item : cartItems) {
//            cart.addItem(item.getItem(), item.isInStock());
//            cart.setQuantityByItemId(item.getItem().getItemId(), item.getQuantity());
//        }
//
//        session.setAttribute("cart", cart);
//        model.addAttribute("cart", cart);
//        return "carts/cart";
    }
//
//    // 添加商品到购物车
//    @GetMapping("/add")
//    public String addItemToCart(@RequestParam("itemId") String itemId,
//                                @RequestParam(value = "quantity", defaultValue = "1") int quantity,
//                                HttpSession session) {
//        Account account = (Account) session.getAttribute("account");
//        if (account == null) {
//            return "/Account/signon";
//        }
//
//        Item item = catalogService.getItem(itemId);
//        if (item != null) {
//            cartService.addItemToCart(account.getUsername(), itemId, quantity);
//        }
//
//        return "/carts/cart";
//    }
//
//    // 从购物车移除商品
//    @GetMapping("/remove")
//    public String removeItemFromCart(@RequestParam("itemId") String itemId,
//                                     HttpSession session) {
//        Account account = (Account) session.getAttribute("account");
//        if (account == null) {
//            return "/Account/signon";
//        }
//
//        cartService.removeItemFromCart(account.getUsername(), itemId);
//        return "/carts/cart";
//    }
//
//    // 更新购物车
//    @PostMapping("/update")
//    public String updateCart(@RequestParam Map<String, String> params,
//                             HttpSession session) {
//        Account account = (Account) session.getAttribute("account");
//        if (account == null) {
//            return "/Account/signon";
//        }
//
//        // 遍历所有参数，更新购物车中商品的数量
//        for (Map.Entry<String, String> entry : params.entrySet()) {
//            if (!entry.getKey().equals("_csrf")) {  // 跳过CSRF token
//                String itemId = entry.getKey();
//                int quantity = Integer.parseInt(entry.getValue());
//                cartService.updateCartItemQuantity(account.getUsername(), itemId, quantity);
//            }
//        }
//
//        return "/carts/cart";
//    }
//
//    // 清空购物车
//    @PostMapping("/clear")
//    public String clearCart(HttpSession session) {
//        Account account = (Account) session.getAttribute("account");
//        if (account == null) {
//            return "/Account/signon";
//        }
//
//        cartService.clearCart(account.getUsername());
//        return "/carts/cart";
//    }
}