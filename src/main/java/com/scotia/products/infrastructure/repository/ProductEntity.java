package com.scotia.products.infrastructure.repository;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Table("products")
public class ProductEntity {

    @Id
    private Integer id;
    private String code;
    private String name;
    private String description;
    private BigDecimal price;
    private String category;
    private LocalDateTime reg_date;
    private LocalDateTime mod_date;
    private Boolean state;

    // Getters y setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public LocalDateTime getRegDate() {
        return reg_date;
    }

    public void setRegDate(LocalDateTime reg_date) {
        this.reg_date = reg_date;
    }

    public LocalDateTime getModDate() {
        return mod_date;
    }

    public void setModDate(LocalDateTime mod_date) {
        this.mod_date = mod_date;
    }

    public Boolean getState() {
        return state;
    }

    public void setState(Boolean state) {
        this.state = state;
    }
}
