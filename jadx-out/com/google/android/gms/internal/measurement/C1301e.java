package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.e, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C1301e implements java.util.Iterator {

    /* renamed from: a, reason: collision with root package name */
    private int f17698a = 0;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.internal.measurement.C1310f f17699b;

    C1301e(com.google.android.gms.internal.measurement.C1310f c1310f) {
        this.f17699b = c1310f;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f17698a < this.f17699b.m();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ java.lang.Object next() {
        com.google.android.gms.internal.measurement.C1310f c1310f = this.f17699b;
        if (this.f17698a < c1310f.m()) {
            int i9 = this.f17698a;
            this.f17698a = i9 + 1;
            return c1310f.n(i9);
        }
        throw new java.util.NoSuchElementException("Out of bounds index: " + this.f17698a);
    }
}
