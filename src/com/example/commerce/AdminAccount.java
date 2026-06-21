package com.example.commerce;

public class AdminAccount {
    private final String id;
    private final String password;

    public AdminAccount(String id, String password) {
        this.id = id;
        this.password = password;
    }

    public boolean matches(AdminAccount admin) {
        if (admin == null) return false;
        return this.id.equals(admin.id) &&this.password.equals(admin.password);
    }

    public String getId() {
        return id;
    }

    public String getPassword() {
        return password;
    }
}
