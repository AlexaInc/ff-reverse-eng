package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.l, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C1364l implements java.util.Iterator {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ java.util.Iterator f17793a;

    C1364l(java.util.Iterator it) {
        this.f17793a = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f17793a.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ java.lang.Object next() {
        return new com.google.android.gms.internal.measurement.C1438u((java.lang.String) this.f17793a.next());
    }
}
