package ru.mustikaev.bank;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.MethodSources;
import ru.mustikaev.bank.DB;
import ru.mustikaev.bank.EVENT_TYPE;
import ru.mustikaev.bank.Kafka;
import ru.mustikaev.bank.MyBankService;

import java.util.List;

// Test Suit
@TestInstance(TestInstance.Lifecycle.PER_METHOD)
public class MyBankServiceTest {
    @BeforeEach
    void before() {}
    @AfterEach
    void after() {}

    @BeforeAll
    static void befores() {}
    @AfterAll
    static void afters() {}

    @Test
    public void test1() {
        MyBankService service = new MyBankService();
        int testMoney = 5;

        DB db = new DB() {
            @Override
            public int getMoney(String id) {
                return 2;
            }

            @Override
            public void putMoney(String id, int money) {
                Assertions.assertEquals(testMoney + 2, money);
            }
        };

        Kafka kafkaTemplate = new Kafka() {
            public void publish(String id, int money, EVENT_TYPE eventType) {}
        };

        service.db = db;
        service.kafkaTemplate = kafkaTemplate;

        service.addMoney("0", testMoney);
    }

    @RepeatedTest(5)
    public void test2(RepetitionInfo info) {
        System.out.println("Q " + info.getCurrentRepetition());
    }

    @ParameterizedTest
    @MethodSources({
            @MethodSource("testStrs1"),
            @MethodSource("testStrs2")
    })
    @Disabled
    public void test3(String str) {
        Assertions.assertTrue(() ->
                Character.isLetter(str.charAt(0))
                && str.length() == 1
        );
    }

    public static List<String> testStrs1() {
        return List.of("A", "B", "C");
    }

    public static List<String> testStrs2() {
        return List.of("AA", "32", "A3");
    }
}
