package com.example.kpphotoapp.models;

import java.util.List;

public class User {
    private String uid;
    private String name;
    private String email;
    private String phone;
    private String role; // "Customer" or "Photographer"
    private String profileImageUrl;
    
    // Photographer specific fields
    private String bio;
    private String experience;
    private String location;
    private String age;
    private String basePrice;
    private String standardPrice;
    private String premiumPrice;
    private List<String> portfolioUrls;
    private float rating = 0;
    private int reviewCount = 0;

    public User() {
        // Required for Firestore
    }

    public User(String uid, String name, String email, String phone, String role) {
        this.uid = uid;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.role = role;
    }

    // Getters and Setters
    public String getUid() { return uid; }
    public void setUid(String uid) { this.uid = uid; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public String getProfileImageUrl() { return profileImageUrl; }
    public void setProfileImageUrl(String profileImageUrl) { this.profileImageUrl = profileImageUrl; }

    public String getBio() { return bio; }
    public void setBio(String bio) { this.bio = bio; }

    public String getExperience() { return experience; }
    public void setExperience(String experience) { this.experience = experience; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getAge() { return age; }
    public void setAge(String age) { this.age = age; }

    public String getBasePrice() { return basePrice; }
    public void setBasePrice(String basePrice) { this.basePrice = basePrice; }

    public String getStandardPrice() { return standardPrice; }
    public void setStandardPrice(String standardPrice) { this.standardPrice = standardPrice; }

    public String getPremiumPrice() { return premiumPrice; }
    public void setPremiumPrice(String premiumPrice) { this.premiumPrice = premiumPrice; }

    public List<String> getPortfolioUrls() { return portfolioUrls; }
    public void setPortfolioUrls(List<String> portfolioUrls) { this.portfolioUrls = portfolioUrls; }

    public float getRating() { return rating; }
    public void setRating(float rating) { this.rating = rating; }

    public int getReviewCount() { return reviewCount; }
    public void setReviewCount(int reviewCount) { this.reviewCount = reviewCount; }
}
