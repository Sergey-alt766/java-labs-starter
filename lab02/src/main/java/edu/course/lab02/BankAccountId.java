package edu.course.lab02;

public record BankAccountId(String value) {

    public BankAccountId {
        if (value == null || value.isEmpty()) {
            throw new IllegalArgumentException("Идентификатор не должен быть null или пустым");
        }
    }

    @Override
    public String toString() {
        return "BankAccountId{" + value + "}";
    }
}