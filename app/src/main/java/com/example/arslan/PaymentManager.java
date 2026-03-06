package com.example.arslan;

import java.util.ArrayList;
import java.util.List;

public class PaymentManager {
    private static PaymentManager instance;
    private final List<String> boundMethods = new ArrayList<>();

    private PaymentManager() {}

    public static synchronized PaymentManager getInstance() {
        if (instance == null) {
            instance = new PaymentManager();
        }
        return instance;
    }

    public void addMethod(String method) {
        if (!isMethodBound(method)) {
            boundMethods.add(method);
        }
    }

    public void removeMethod(String exchangeName) {
        boundMethods.removeIf(method -> method.startsWith(exchangeName));
    }

    public boolean isMethodBound(String exchangeName) {
        for (String method : boundMethods) {
            if (method.startsWith(exchangeName)) {
                return true;
            }
        }
        return false;
    }

    public List<String> getBoundMethods() {
        return boundMethods;
    }
}