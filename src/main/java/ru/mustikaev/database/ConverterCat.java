package ru.mustikaev.database;

import ru.mustikaev.animals.cats.Cat;

public class ConverterCat implements Convertable<Cat>{
    @Override
    public Cat convert(String s) {
        return new Cat(s);
    }
}