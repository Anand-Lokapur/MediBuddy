package com.airtribe.meditrack.util;

import java.util.concurrent.atomic.AtomicInteger;

public final class IdGenerator {
    private static final IdGenerator EAGER_INSTANCE = new IdGenerator();
    private static final AtomicInteger COUNTER = new AtomicInteger();

    static {
        COUNTER.set(1000);
    }

    private IdGenerator() {
    }

    public static IdGenerator getEagerInstance() {
        return EAGER_INSTANCE;
    }

    public static IdGenerator getLazyInstance() {
        return LazyHolder.INSTANCE;
    }

    public String nextId(String prefix) {
        return prefix + COUNTER.incrementAndGet();
    }

    private static class LazyHolder {
        private static final IdGenerator INSTANCE = new IdGenerator();
    }
}

