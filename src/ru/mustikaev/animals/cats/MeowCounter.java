package ru.mustikaev.animals.cats;

public class MeowCounter implements Meowable {
    private Meowable meowable;
    private int meowCount;

    public MeowCounter(Meowable meowable) {
        this.meowable = meowable;
    }

    public int getCount() {
        return meowCount;
    }

    @Override
    public void meow() {
        meowCount++;
        meowable.meow();
    }
}

