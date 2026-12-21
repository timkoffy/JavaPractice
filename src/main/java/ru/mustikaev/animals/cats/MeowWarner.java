package ru.mustikaev.animals.cats;

public class MeowWarner implements Meowable {
    private Meowable meowable;

    public MeowWarner(Meowable meowable) {
        this.meowable = meowable;
    }

    @Override
    public void meow() {
        System.out.print("ВНИМАНИЕ! ");
        meowable.meow();
    }
}

