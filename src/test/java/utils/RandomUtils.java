package utils;

import java.util.Random;

public class RandomUtils {  // генератор случайных данных
    private static final Random RANDOM = new Random();

    public static String getRandomUserName() {
        return "user_" + Math.abs(RANDOM.nextInt(1_000_000));
    }
}
