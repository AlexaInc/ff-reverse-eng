package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.d, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C1292d implements java.util.Iterator {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ java.util.Iterator f17680a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ java.util.Iterator f17681b;

    C1292d(com.google.android.gms.internal.measurement.C1310f c1310f, java.util.Iterator it, java.util.Iterator it2) {
        this.f17680a = it;
        this.f17681b = it2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f17680a.hasNext()) {
            return true;
        }
        return this.f17681b.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ java.lang.Object next() {
        java.util.Iterator it = this.f17680a;
        if (it.hasNext()) {
            return new com.google.android.gms.internal.measurement.C1438u(((java.lang.Integer) it.next()).toString());
        }
        java.util.Iterator it2 = this.f17681b;
        if (it2.hasNext()) {
            return new com.google.android.gms.internal.measurement.C1438u((java.lang.String) it2.next());
        }
        throw new java.util.NoSuchElementException();
    }
}
