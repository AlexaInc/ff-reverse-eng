package com.garena.android.vodka.model;

/* loaded from: /home/user/ff_apk/classes.dex */
public enum VodkaConnectState {
    CHECKING(1),
    CONNECTED(3),
    DISCONNECTED(4),
    FAILED(6);

    private final int value;

    VodkaConnectState(int i9) {
        this.value = i9;
    }

    public int getValue() {
        return this.value;
    }
}
