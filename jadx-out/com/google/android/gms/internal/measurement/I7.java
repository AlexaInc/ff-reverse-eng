package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class I7 extends com.google.android.gms.internal.measurement.AbstractC1346j {

    /* renamed from: c, reason: collision with root package name */
    private final java.util.concurrent.Callable f17389c;

    public I7(java.lang.String str, java.util.concurrent.Callable callable) {
        super("internal.appMetadata");
        this.f17389c = callable;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1346j
    public final com.google.android.gms.internal.measurement.InterfaceC1407q a(com.google.android.gms.internal.measurement.X1 x12, java.util.List list) {
        try {
            return com.google.android.gms.internal.measurement.Z2.b(this.f17389c.call());
        } catch (java.lang.Exception unused) {
            return com.google.android.gms.internal.measurement.InterfaceC1407q.f17935r;
        }
    }
}
