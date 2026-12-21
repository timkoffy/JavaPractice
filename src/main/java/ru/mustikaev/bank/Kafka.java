package ru.mustikaev.bank;

public interface Kafka {
    void publish(String id, int money, EVENT_TYPE eventType);
}
