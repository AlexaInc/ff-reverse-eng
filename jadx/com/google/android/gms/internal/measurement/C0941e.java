package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: com.google.android.gms.internal.measurement.e, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C0941e implements Iterator {

    /* renamed from: a, reason: collision with root package name */
    private int f14615a = 0;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ C0950f f14616b;

    C0941e(C0950f c0950f) {
        this.f14616b = c0950f;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f14615a < this.f14616b.m();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        C0950f c0950f = this.f14616b;
        if (this.f14615a < c0950f.m()) {
            int i5 = this.f14615a;
            this.f14615a = i5 + 1;
            return c0950f.n(i5);
        }
        throw new NoSuchElementException("Out of bounds index: " + this.f14615a);
    }
}
