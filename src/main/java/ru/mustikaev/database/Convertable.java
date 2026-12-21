package ru.mustikaev.database;

public interface Convertable<T> {
    T convert(String s);
}