package com.example.edumarket.models;

import java.util.UUID;

public class Book {
    private String id;
    private String title;
    private String seller;
    private String sellerEmail;
    private double price;
    private int copies;
    private String bank;
    private String imageUri;
    private String fileUri;
    private boolean isDigital;

    public Book(String title, String seller, String sellerEmail, double price, int copies, String bank, String imageUri, String fileUri, boolean isDigital) {
        this.id = UUID.randomUUID().toString();
        this.title = title;
        this.seller = seller;
        this.sellerEmail = sellerEmail;
        this.price = price;
        this.copies = copies;
        this.bank = bank;
        this.imageUri = imageUri;
        this.fileUri = fileUri;
        this.isDigital = isDigital;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getSeller() { return seller; }
    public void setSeller(String seller) { this.seller = seller; }
    public String getSellerEmail() { return sellerEmail; }
    public void setSellerEmail(String sellerEmail) { this.sellerEmail = sellerEmail; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public int getCopies() { return copies; }
    public void setCopies(int copies) { this.copies = copies; }
    public String getBank() { return bank; }
    public void setBank(String bank) { this.bank = bank; }
    public String getImageUri() { return imageUri; }
    public void setImageUri(String imageUri) { this.imageUri = imageUri; }
    public String getFileUri() { return fileUri; }
    public void setFileUri(String fileUri) { this.fileUri = fileUri; }
    public boolean isDigital() { return isDigital; }
    public void setDigital(boolean digital) { isDigital = digital; }
}