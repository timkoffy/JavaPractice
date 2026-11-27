package ru.mustikaev.animals.cats;

public class MeowCounter implements Meowable {
    private Meowable meowable;
    private int count;

    public MeowCounter(Meowable meowable) {
        this.meowable = meowable;
    }

    public int getCount() {
        return count;
    }

    @Override
    public void meow() {
        meowable.meow();
        count++;
    }
}

