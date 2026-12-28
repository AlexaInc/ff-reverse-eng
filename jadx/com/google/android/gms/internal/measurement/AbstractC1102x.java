package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.x, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC1102x {

    /* renamed from: a, reason: collision with root package name */
    final List f14929a = new ArrayList();

    protected AbstractC1102x() {
    }

    public abstract InterfaceC1047q a(String str, X1 x12, List list);

    final InterfaceC1047q b(String str) {
        if (this.f14929a.contains(AbstractC1113y2.e(str))) {
            throw new UnsupportedOperationException("Command not implemented: ".concat(String.valueOf(str)));
        }
        throw new IllegalArgumentException("Command not supported");
    }
}
