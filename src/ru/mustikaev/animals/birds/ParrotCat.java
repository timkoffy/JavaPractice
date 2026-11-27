package ru.mustikaev.animals.birds;

import ru.mustikaev.animals.cats.Cat;

public class ParrotCat extends Parrot {
    private Cat cat;

    public ParrotCat(Cat cat) {
        super("cat");
        this.cat = cat;
    }

    @Override
    public void sing() {
        cat.meow();
    }
    
}
