package ru.mustikaev.main;

import ru.mustikaev.animals.cats.Cat;
import ru.mustikaev.animals.cats.MeowCounter;
import ru.mustikaev.animals.cats.Meowable;


public class Main {
    public static void main(String[] args) {
        Cat cat = new Cat("собака");
        // здесь он декоратор
        MeowCounter catCounter = new MeowCounter(cat);

        test(catCounter);

        System.out.println(catCounter.getCount());
    }

    public static void test(Meowable meowable) {
        // здесь он прокси
        meowable.meow();
        meowable.meow();
        meowable.meow();
    }

    // но глобально он прост обертка
}