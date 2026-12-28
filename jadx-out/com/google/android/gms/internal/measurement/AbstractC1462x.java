package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.x, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC1462x {

    /* renamed from: a, reason: collision with root package name */
    final java.util.List f18012a = new java.util.ArrayList();

    protected AbstractC1462x() {
    }

    public abstract com.google.android.gms.internal.measurement.InterfaceC1407q a(java.lang.String str, com.google.android.gms.internal.measurement.X1 x12, java.util.List list);

    final com.google.android.gms.internal.measurement.InterfaceC1407q b(java.lang.String str) {
        if (this.f18012a.contains(com.google.android.gms.internal.measurement.AbstractC1473y2.e(str))) {
            throw new java.lang.UnsupportedOperationException("Command not implemented: ".concat(java.lang.String.valueOf(str)));
        }
        throw new java.lang.IllegalArgumentException("Command not supported");
    }
}
