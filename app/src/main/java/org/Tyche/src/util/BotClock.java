package org.Tyche.src.util;

public class BotClock {
    long start;

    BotClock() {
        this.start = System.currentTimeMillis();
    }

    long time_elapsed() {
        return System.currentTimeMillis() - this.start;
    }
}
