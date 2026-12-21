package ru.mustikaev.edu;

public interface Grade<T> extends IsExcellentable, Averageable<T> {
    void addGrade(T grade);
    void removeLastGrade();
    T averageGrade();
    boolean isExcellent();
}