package com.google.android.gms.internal.drive;

/* loaded from: /home/user/ff_apk/classes.dex */
final class Z0 implements java.util.Iterator {

    /* renamed from: a, reason: collision with root package name */
    private java.util.Iterator f17025a;

    public Z0(java.util.Iterator it) {
        this.f17025a = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f17025a.hasNext();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ java.lang.Object next() {
        java.util.Map.Entry entry = (java.util.Map.Entry) this.f17025a.next();
        entry.getValue();
        return entry;
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f17025a.remove();
    }
}
