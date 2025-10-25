package com.codeTeam_3.model;

import java.math.BigDecimal;

public class ProductView {
    private int id;
    private String name;
    private BigDecimal price;
    private BigDecimal weight;
    private String category;           // tên danh mục
    private String productDescription; // mô tả sản phẩm

    // ✅ Thêm constructor mặc định (để có thể new ProductView() không tham số)
    public ProductView() {
    }

    // ✅ Constructor đầy đủ
    public ProductView(int id, String name, BigDecimal price, BigDecimal weight,
                       String category, String productDescription) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.weight = weight;
        this.category = category;
        this.productDescription = productDescription;
    }

    // ✅ Getter
    public int getId() { return id; }
    public String getName() { return name; }
    public BigDecimal getPrice() { return price; }
    public BigDecimal getWeight() { return weight; }
    public String getCategory() { return category; }
    public String getDescription() { return productDescription; }
    public String getProductDescription() { return productDescription; }
    public String getCategoryName() { return category; }

    // ✅ Thêm Setter (rất quan trọng để DAO có thể gọi setId(), setName()…)
    public void setId(int id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setPrice(BigDecimal d) { this.price = d; }
    public void setWeight(BigDecimal d) { this.weight = d; }
    public void setCategory(String category) { this.category = category; }
    public void setProductDescription(String productDescription) { this.productDescription = productDescription; }
    public void setCategoryName(String categoryName) { this.category = categoryName; }
}
