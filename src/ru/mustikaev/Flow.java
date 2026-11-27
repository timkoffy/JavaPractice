package ru.mustikaev;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public class Flow<E> {
    private List<E> lst;
    private List<Node<E, E>> actions;

    public Flow(List<E> lst) {
        this.lst = lst;
        actions = new ArrayList<>();
    }

    public Flow<E> filter(Predicate<E> predicate) {
        actions.add(new FilterNode<>(predicate));
        return this;
    }

    public <R> Flow<R> map(Function<E, R> fun) {
        actions.add(new MapNode(fun));
        return (Flow<R>) this;
    }

    public Flow<E> peek(Consumer<E> consumer){
        actions.add(new PeekNode<>(consumer));
        return this;
    }

    public E reduce(E initValue, BinaryOperator<E> fun) {
        E res = initValue;
        up: for (E elem : lst) {
            for (Node<E, E> action : actions) {
                elem = action.action(elem);
                if (!action.isAlive()) continue up;
            }
            res = fun.apply(res, elem);
        }
        return res;
    }

    private interface Node<T, R> {
        boolean isAlive();
        R action(T value);
    }

    private class FilterNode<T> implements Node<T, T> {
        Predicate<T> predicate;
        boolean isAlive;

        public FilterNode(Predicate<T> predicate) {
            this.predicate = predicate;
        }

        @Override
        public boolean isAlive() {
            return isAlive;
        }

        @Override
        public T action(T value) {
            if (predicate.test(value)) {
                isAlive = true;
                return value;
            }
            isAlive=false;
            return null;
        }
    }

    private class MapNode<T, R> implements Node<T, R> {
        private Function<T, R> fun;

        public MapNode(Function<T, R> fun) {
            this.fun = fun;
        }

        @Override
        public boolean isAlive() {
            return true;
        }

        @Override
        public R action(T value) {
            return fun.apply(value);
        }
    }

    private class PeekNode<T> implements Node<T, T> {
        Consumer<T> consumer;

        public PeekNode(Consumer<T> consumer) {
            this.consumer = consumer;
        }

        @Override
        public boolean isAlive() {
            return true;
        }

        @Override
        public T action(T value) {
            consumer.accept(value);
            return value;
        }
    }
}
