package ru.mustikaev.bank;

public interface DB {
    int getMoney(String id);
    void putMoney(String id, int money);
}
