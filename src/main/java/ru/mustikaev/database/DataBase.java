package ru.mustikaev.database;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DataBase {
    private List<String> data;
    private Map<Class, Convertable> converters;

    private DataBase() {}

    private DataBase(Map<Class, Convertable> converters) {
        this.data = new ArrayList<>();
        this.converters = new HashMap<>(converters);
    }

    public static DataBaseBuilder builder() {
        return new DataBaseBuilder();
    }

    public <T> void add(T t) {
        data.add(t.toString());
    }

    public <T> T get(Class<T> clz, int idx) {
        Convertable converter = converters.get(clz);
        if (converter == null) {
            throw new IllegalArgumentException("конвертор не найден для " + clz.getName());
        }
        return (T) converter.convert(data.get(idx));
    }

    public static class DataBaseBuilder {
        private final Map<Class, Convertable> converters = new HashMap<>();
        private boolean loggerEnabled;

        public <T> DataBaseBuilder addConverter(Class<T> clz, Convertable<T> converter) {
            converters.put(clz, converter);
            return this;
        }

        public DataBaseBuilder addConverter(Convertable<String> converter) {
            converters.put(String.class, converter);
            return this;
        }

        public DataBaseBuilder addLogger() {
            this.loggerEnabled = true;
            return this;
        }

        public DataBase build() {
            DataBase db = new DataBase(converters);
            return loggerEnabled ? new LoggingDataBase(db) : db;
        }
    }

    private static class LoggingDataBase extends DataBase {
        private static final Logger logger = LoggerFactory.getLogger(LoggingDataBase.class);
        private final DataBase dataBase;

        private LoggingDataBase(DataBase dataBase) {
            this.dataBase = dataBase;
        }

        @Override
        public <T> void add(T t) {
            dataBase.add(t);
        }

        @Override
        public <T> T get(Class<T> clz, int idx) {
            LocalDateTime before = LocalDateTime.now();
            T t = dataBase.get(clz, idx);
            LocalDateTime after = LocalDateTime.now();

            logger.atInfo()
                    .addArgument(()->after.getNano() - before.getNano())
                    .log("время выполнения метода гет составило {}");

            return t;
        }
    }
}
