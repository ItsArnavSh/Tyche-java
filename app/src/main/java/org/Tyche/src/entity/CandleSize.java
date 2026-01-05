package org.Tyche.src.entity;

public enum CandleSize {
    Sec5(5 * 1000L),
    Sec30(30 * 1000L),
    Min1(60 * 1000L),
    Min15(60 * 15 * 1000L),
    Hour1(60 * 60 * 1000L);

    private final long durationInMillis;

    CandleSize(long durationInMillis) {
        this.durationInMillis = durationInMillis;
    }

    public long get_duration_millis() {
        return durationInMillis;
    }
}