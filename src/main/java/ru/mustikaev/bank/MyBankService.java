package ru.mustikaev.bank;

public class MyBankService {
    DB db;
    Kafka kafkaTemplate;

    public void addMoney(String id, int money) {
        if (money < 0)
            throw new RuntimeException("денег не может меньше нуля");

        int curMoney = db.getMoney(id);
        curMoney += money;
        db.putMoney(id, curMoney);

        kafkaTemplate.publish(id, curMoney, EVENT_TYPE.ADD_MONEY);

    }
}
