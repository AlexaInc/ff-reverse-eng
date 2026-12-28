package com.garena.android.vodka.model;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public enum VodkaConnectState {
    CHECKING(1),
    CONNECTED(3),
    DISCONNECTED(4),
    FAILED(6);

    private final int value;

    VodkaConnectState(int i5) {
        this.value = i5;
    }

    public int getValue() {
        return this.value;
    }
}
