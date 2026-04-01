package org.example.enums;

public enum AccountType {
    DEBIT("Дебетовый"),
    CREDIT("Кредитный");

    private final String displayName;

    AccountType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}