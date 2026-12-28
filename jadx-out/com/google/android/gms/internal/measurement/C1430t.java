package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.t, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C1430t implements java.util.Iterator {

    /* renamed from: a, reason: collision with root package name */
    private int f17969a = 0;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.internal.measurement.C1438u f17970b;

    C1430t(com.google.android.gms.internal.measurement.C1438u c1438u) {
        this.f17970b = c1438u;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        java.lang.String str;
        com.google.android.gms.internal.measurement.C1438u c1438u = this.f17970b;
        int i9 = this.f17969a;
        str = c1438u.f17983a;
        return i9 < str.length();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ java.lang.Object next() {
        java.lang.String str;
        java.lang.String str2;
        com.google.android.gms.internal.measurement.C1438u c1438u = this.f17970b;
        int i9 = this.f17969a;
        str = c1438u.f17983a;
        if (i9 >= str.length()) {
            throw new java.util.NoSuchElementException();
        }
        str2 = c1438u.f17983a;
        this.f17969a = i9 + 1;
        return new com.google.android.gms.internal.measurement.C1438u(java.lang.String.valueOf(str2.charAt(i9)));
    }
}
