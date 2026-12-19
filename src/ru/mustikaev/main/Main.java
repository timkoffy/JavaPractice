package ru.mustikaev.main;

import ru.mustikaev.animals.cats.Cat;
import ru.mustikaev.database.ConverterCat;
import ru.mustikaev.database.DataBase;

public class Main {
    public static void main(String[] args) {
        DataBase db = DataBase.builder()
                .addConverter(x -> x)
                .addConverter(Cat.class, new ConverterCat())
                .addLogger()
                .build();

        db.add("Hello");
        db.add(new Cat("Барсик"));

        System.out.println(db.get(String.class, 0));
        Cat cat = db.get(Cat.class, 1);
        cat.meow();
        cat.meow();
    }
}
