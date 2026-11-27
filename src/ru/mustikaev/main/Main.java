package ru.mustikaev.main;

import ru.mustikaev.animals.cats.Cat;
import ru.mustikaev.animals.cats.MeowWarner;
import ru.mustikaev.animals.cats.Meowable;


public class Main {
    public static void main(String[] args) {
        Cat cat = new Cat("собака");
        MeowWarner catWarner = new MeowWarner(cat);

        test(catWarner);
    }

    public static void test(Meowable meowable) {
        meowable.meow();
        meowable.meow();
        meowable.meow();
    }
}