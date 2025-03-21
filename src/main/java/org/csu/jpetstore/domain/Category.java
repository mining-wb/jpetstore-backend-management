package org.csu.jpetstore.domain;

public class Category {
    // 这三个变量对应数据库的表头名字
    private String cartId;
    private String Name;
    private String Description;
    private double Price;

    public String getCartId() {
        return cartId;
    }

    private String Status;

    private int price;


    public String getCategoryId() {
        return cartId;
    }

    public void setCategoryId(String categoryId) {
        this.cartId = categoryId;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        this.Name = name;
    }

    public String getDescription() {
        return Description;
    }

    public void setDescription(String description) {
        this.Description = description;
    }

    public String getStatus() {
        return Status;
    }

    public void setStatus(String Status) {
        this.Status = Status;
    }
    public int getPrice() {
        return price;
    }

    public void setPrice(Integer Price) {
        this.price = Price;
    }
}
