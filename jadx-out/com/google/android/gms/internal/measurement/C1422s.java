package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.s, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C1422s implements java.util.Iterator {

    /* renamed from: a, reason: collision with root package name */
    private int f17959a = 0;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.internal.measurement.C1438u f17960b;

    C1422s(com.google.android.gms.internal.measurement.C1438u c1438u) {
        this.f17960b = c1438u;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        java.lang.String str;
        com.google.android.gms.internal.measurement.C1438u c1438u = this.f17960b;
        int i9 = this.f17959a;
        str = c1438u.f17983a;
        return i9 < str.length();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ java.lang.Object next() {
        java.lang.String str;
        com.google.android.gms.internal.measurement.C1438u c1438u = this.f17960b;
        int i9 = this.f17959a;
        str = c1438u.f17983a;
        if (i9 >= str.length()) {
            throw new java.util.NoSuchElementException();
        }
        this.f17959a = i9 + 1;
        return new com.google.android.gms.internal.measurement.C1438u(java.lang.String.valueOf(i9));
    }
}
