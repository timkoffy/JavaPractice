package ru.mustikaev.main;

import ru.mustikaev.animals.birds.Parrot;
import ru.mustikaev.animals.birds.ParrotCat;
import ru.mustikaev.animals.cats.Cat;
import ru.mustikaev.animals.cats.Meowable;


public class Main {
    public static void main(String[] args) {
        Cat cat = new Cat("вася");

        ParrotCat parrotCat = new ParrotCat(cat);


        test2(parrotCat);
    }

    public static void test2(Parrot parrot) {
        parrot.sing();
    }

    public static void test(Meowable meowable) {
        meowable.meow();
        meowable.meow();
        meowable.meow();
    }
}