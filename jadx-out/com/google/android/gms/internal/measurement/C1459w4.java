package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.w4, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C1459w4 extends com.google.android.gms.internal.measurement.AbstractC1467x4 {

    /* renamed from: a, reason: collision with root package name */
    private int f17999a = 0;

    /* renamed from: b, reason: collision with root package name */
    private final int f18000b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.internal.measurement.E4 f18001c;

    C1459w4(com.google.android.gms.internal.measurement.E4 e42) {
        this.f18001c = e42;
        this.f18000b = e42.d();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f17999a < this.f18000b;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1483z4
    public final byte zza() {
        int i9 = this.f17999a;
        if (i9 >= this.f18000b) {
            throw new java.util.NoSuchElementException();
        }
        this.f17999a = i9 + 1;
        return this.f18001c.c(i9);
    }
}
