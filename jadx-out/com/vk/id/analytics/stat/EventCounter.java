package com.vk.id.analytics.stat;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class EventCounter {
    private volatile int eventId;
    private volatile int prevEventId;
    private final int startId;

    public EventCounter() {
        int seconds = (int) java.util.concurrent.TimeUnit.MILLISECONDS.toSeconds(java.lang.System.currentTimeMillis());
        this.startId = seconds;
        this.eventId = seconds;
    }

    public final int getEventId() {
        return this.eventId;
    }

    public final int getPrevEventId() {
        return this.prevEventId;
    }

    public final synchronized void increment() {
        this.prevEventId = this.eventId;
        this.eventId++;
    }
}
