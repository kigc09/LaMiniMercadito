package com.example.laminimercadito.domain;

import jakarta.validation.constraints.NotBlank;

import java.util.UUID;

public class Item {
    private UUID id = UUID.randomUUID();
    @NotBlank(message = "A name is required!")
    private String name;
    private String description;
    private String sku;
    private String barcode;
    private double price;
    private int quantity;
    private int lowInventory;
    private ItemType itemType;
    private Image image;

    public Item(UUID id, String name, String description, String sku, String barcode, double price, int quantity, int lowInventory, ItemType itemType, Image image){
        this.id = id;
        this.name = name;
        this.description = description;
        this.sku = sku;
        this.barcode = barcode;
        this.price = price;
        this.quantity = quantity;
        this.lowInventory = lowInventory;
        this.itemType = itemType;
        this.image = image;
    }
    public Item(){}

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public ItemType getItemType() {
        return itemType;
    }

    public void setItemType(ItemType itemType) {
        this.itemType = itemType;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public Image getImage() {
        return image;
    }

    public void setImage(Image image) {
        this.image = image;
    }


    public boolean hasImage() {
        return image != null && image.getContents().length > 0;
    }
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }
}
