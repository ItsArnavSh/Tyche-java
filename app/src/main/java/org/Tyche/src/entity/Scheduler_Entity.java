package org.Tyche.src.entity;

public class Scheduler_Entity {
    public static class PriorityBlock {
        public CandleSize size;
        public String name;

        public PriorityBlock(CandleSize size, String name) {
            this.size = size;
            this.name = name;
        }
    }

    public static class PriorityMapVal {
        String name;
        CandleSize size;

        public PriorityMapVal(String name, CandleSize size) {
            this.name = name;
            this.size = size;
        }
    }

}
