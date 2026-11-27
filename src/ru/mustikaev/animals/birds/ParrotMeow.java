package ru.mustikaev.animals.birds;

import ru.mustikaev.animals.cats.Meowable;

public class ParrotMeow implements Meowable {
    private Parrot parrot;

    public ParrotMeow(Parrot parrot) {
        this.parrot = parrot;
    }

    @Override
    public void meow() {
        parrot.sing();
    }
    
}
