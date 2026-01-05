package org.Tyche.src.entity;

import java.util.ArrayDeque;
import java.util.ArrayList;

import org.Tyche.src.entity.Blocks.Candle;

public class CoreAPI {
    public static class BootRequest {
        public ArrayList<TickerHistory> history;
    }

    public static class RollRequest {
        public ArrayList<StockUpdate> update;
    }

    public static class TickerHistory {
        public String name;
        public ArrayList<Series> series;
    }

    public static class Series {
        public CandleSize size;
        public ArrayDeque<Candle> candles;

    }

    public static class StockUpdate {
        public String name;
        public ArrayList<LatestStockVal> val;
    }

    public static class LatestStockVal {
        public Candle candle;
        public CandleSize size;
    }
}
