package com.google.android.gms.internal.measurement;

import java.util.NoSuchElementException;

/* renamed from: com.google.android.gms.internal.measurement.w4, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C1099w4 extends AbstractC1107x4 {

    /* renamed from: a, reason: collision with root package name */
    private int f14916a = 0;

    /* renamed from: b, reason: collision with root package name */
    private final int f14917b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ E4 f14918c;

    C1099w4(E4 e42) {
        this.f14918c = e42;
        this.f14917b = e42.d();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f14916a < this.f14917b;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1123z4
    public final byte zza() {
        int i5 = this.f14916a;
        if (i5 >= this.f14917b) {
            throw new NoSuchElementException();
        }
        this.f14916a = i5 + 1;
        return this.f14918c.c(i5);
    }
}
