package com.example.arslan;

public class AddressManager {
    private static AddressManager instance;
    private String savedAddress;

    private AddressManager() {}

    public static synchronized AddressManager getInstance() {
        if (instance == null) {
            instance = new AddressManager();
        }
        return instance;
    }

    public void setAddress(String address) {
        this.savedAddress = address;
    }

    public String getAddress() {
        return savedAddress;
    }

    public boolean hasAddress() {
        return savedAddress != null && !savedAddress.isEmpty();
    }
}