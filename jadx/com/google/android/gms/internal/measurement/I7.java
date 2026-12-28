package com.google.android.gms.internal.measurement;

import java.util.List;
import java.util.concurrent.Callable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class I7 extends AbstractC0986j {

    /* renamed from: c, reason: collision with root package name */
    private final Callable f14306c;

    public I7(String str, Callable callable) {
        super("internal.appMetadata");
        this.f14306c = callable;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0986j
    public final InterfaceC1047q a(X1 x12, List list) {
        try {
            return Z2.b(this.f14306c.call());
        } catch (Exception unused) {
            return InterfaceC1047q.f14852r;
        }
    }
}
