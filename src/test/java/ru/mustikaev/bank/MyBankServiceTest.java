package ru.mustikaev.bank;

import ru.mustikaev.bank.DB;
import ru.mustikaev.bank.EVENT_TYPE;
import ru.mustikaev.bank.Kafka;
import ru.mustikaev.bank.MyBankService;

public class MyBankServiceTest {
    public void test1() {
        MyBankService service = new MyBankService();
        int testMoney = 5;

        DB db = new DB(){
            public int getMoney(String id) {
                return 2;
            }
            public void putMoney(String id, int money) {
                if (money != testMoney + 2) {
                    throw new AssertionError();
                }
            }
        };

        Kafka kafkaTemplate = new Kafka() {
            public void publish(String id, int money, EVENT_TYPE eventType) {}
        };

        service.db = db;
        service.kafkaTemplate = kafkaTemplate;

        service.addMoney("0", testMoney);
    }
}
