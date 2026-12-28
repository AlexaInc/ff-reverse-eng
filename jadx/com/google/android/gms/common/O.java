package com.google.android.gms.common;

import java.util.concurrent.Callable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class O extends P {

    /* renamed from: f, reason: collision with root package name */
    private final Callable f12674f;

    /* synthetic */ O(Callable callable, byte[] bArr) {
        super(false, 1, 5, null, null, -1L, null);
        this.f12674f = callable;
    }

    @Override // com.google.android.gms.common.P
    final String a() {
        try {
            return (String) this.f12674f.call();
        } catch (Exception e5) {
            throw new RuntimeException(e5);
        }
    }
}
