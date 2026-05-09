
package com.rodex.rodex.features.adress.domain;

public class Address {
    private Long id;
    private String addressLine;
    private String city;
    private double latitude;
    private double longitude;
    private boolean isDefault;
    private Long userId;

    public Address() {}
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getAddressLine() { return addressLine; }
    public void setAddressLine(String addressLine) { this.addressLine = addressLine; }
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    public double getLatitude() { return latitude; }
    public void setLatitude(double latitude) { this.latitude = latitude; }
    public double getLongitude() { return longitude; }
    public void setLongitude(double longitude) { this.longitude = longitude; }
    public boolean isDefault() { return isDefault; }
    public void setDefault(boolean aDefault) { isDefault = aDefault; }
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
}