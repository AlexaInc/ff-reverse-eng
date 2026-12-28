package com.google.android.gms.measurement.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
final class B implements java.util.Iterator {

    /* renamed from: a, reason: collision with root package name */
    final java.util.Iterator f18805a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.measurement.internal.zzbf f18806b;

    B(com.google.android.gms.measurement.internal.zzbf zzbfVar) {
        android.os.Bundle bundle;
        this.f18806b = zzbfVar;
        bundle = zzbfVar.f19801a;
        this.f18805a = bundle.keySet().iterator();
    }

    @Override // java.util.Iterator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final java.lang.String next() {
        return (java.lang.String) this.f18805a.next();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f18805a.hasNext();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new java.lang.UnsupportedOperationException("Remove not supported");
    }
}
