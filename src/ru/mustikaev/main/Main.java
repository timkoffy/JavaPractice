package ru.mustikaev.main;

import ru.mustikaev.animals.birds.Parrot;
import ru.mustikaev.animals.birds.ParrotMeow;
import ru.mustikaev.animals.cats.Cat;
import ru.mustikaev.animals.cats.MeowCounter;
import ru.mustikaev.animals.cats.MeowWarner;
import ru.mustikaev.animals.cats.Meowable;


public class Main {
    public static void main(String[] args) {
        // адаптер тк не добавили функциональность, но как бы переходничок
        ParrotMeow parrotMeow = new ParrotMeow(new Parrot("мяу"));

        test(parrotMeow);

        System.out.println();

        Parrot parrot = new Parrot("мяу");

        test(parrot::sing);
    }

    public static void test(Meowable meowable) {
        meowable.meow();
        meowable.meow();
        meowable.meow();
    }
}