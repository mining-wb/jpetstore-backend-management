package org.csu.jpetstore.controller;

import jakarta.servlet.http.HttpSession;
import org.csu.jpetstore.domain.*;
import org.csu.jpetstore.service.CartService;
import org.csu.jpetstore.service.CatalogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.*;

@Controller
@RequestMapping("/cart")
@SessionAttributes(names= {"categories","category"})
public class CartController {

    @Autowired
    private CartService cartService;

    @Autowired
    private CatalogService catalogService;

    @RequestMapping("/getCategories")
    public List<Category> getCategoryList(){
        return catalogService.getCategoryList();
    }

    @RequestMapping("/getProducts")
    public List<Product> getProductList(){
        List<Product> products = new ArrayList<>();
        for(int i = 0;i < getCategoryList().size();i++){
            String categoryId = getCategoryList().get(i).getCategoryId();
            products.addAll(catalogService.getProductListByCategory(categoryId));
        }
        return products;
    }

    @RequestMapping("/getItems")
    public List<Item> getItemList(){
        List<Item> items = new ArrayList<>();
        for(int i = 0;i < getProductList().size();i++){
            String productId = getProductList().get(i).getProductId();
            items.addAll(catalogService.getItemListByProduct(productId));
        }
        return items;
    }

    @GetMapping("/suggestions")
    @ResponseBody
    public List<String> getUsernameSuggestions(@RequestParam String query) {
        List<Category> categories = getCategoryList();
        List<Product> products = getProductList();
        List<Item> items = getItemList();
        Set<String> suggestions = new HashSet<>();

        for (Category category : categories) {
            if (category.getName().toLowerCase().contains(query.toLowerCase())) {
                suggestions.add(category.getName());
            }
            if (category.getCategoryId().toLowerCase().contains(query.toLowerCase())) {
                suggestions.add(category.getCategoryId());
            }
        }
        for (Product product : products) {
            if (product.getName().toLowerCase().contains(query.toLowerCase())) {
                suggestions.add(product.getName());
            }
            if (product.getProductId().toLowerCase().contains(query.toLowerCase())) {
                suggestions.add(product.getProductId());
            }
        }
        for (Item item : items) {
            if (item.getItemId().toLowerCase().contains(query.toLowerCase())) {
                suggestions.add(item.getItemId());
            }
        }

        return new ArrayList<>(suggestions);
    }

    // 查看购物车
    @GetMapping("/view")
    public String viewCat(Model model){

        List<Category> categories = catalogService.getCategoryList();
        model.addAttribute("categories",categories);
        return "cart/cart";
    }
    @PostMapping("/find")
    public String getCategory(@RequestParam String keyword,Model model) {
        List<Category> categories = getCategoryList();
        List<Product> products = getProductList();
        List<Item> items = getItemList();

        //关键词为总类名
        for (Category category : categories) {
            String str1 = category.getCategoryId();
            String str2 = category.getName();
            boolean condition1 = Objects.equals(str1.toLowerCase(), keyword.toLowerCase());
            boolean condition2 = Objects.equals(str2.toLowerCase(), keyword.toLowerCase());
            if (condition1 || condition2)
                return "redirect:/catalog/category?categoryId=" + str1;
        }

        // 关键词为大类名
        for (Product product : products) {
            String str1 = product.getProductId();
            String str2 = product.getName();
            boolean condition1 = Objects.equals(str1.toLowerCase(), keyword.toLowerCase());
            boolean condition2 = Objects.equals(str2.toLowerCase(), keyword.toLowerCase());
            if (condition1 || condition2)
                return "redirect:/catalog/product?productId=" + str1;
        }

        // 关键词为小类名
        for (Item item : items) {
            String str = item.getItemId();
            if (Objects.equals(str.toLowerCase(), keyword.toLowerCase())) return "redirect:/catalog/item?itemId=" + str;
        }

        String msg = "no find";
        return "redirect:/cart/input?msg="+msg;
    }

    //修改订单
    @GetMapping("/input")
    public String reviseOrder(@RequestParam String msg,Model model){
        model.addAttribute("msg",msg);
        return "cart/input";
    }

    //查看所有大类
    @GetMapping("/allProducts")
    public String getAllProducts(Model model){
        List<Product> products = getProductList();
        model.addAttribute("productList",products);
        return "catalog/category";
    }

    //查看所有小类
    @GetMapping("/allItems")
    public String getAllItems(Model model){
        List<Item> items = getItemList();
        model.addAttribute("itemList",items);
        return "catalog/product";
    }
}