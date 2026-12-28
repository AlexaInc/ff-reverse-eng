package com.google.android.gms.internal.play_billing;

/* loaded from: /home/user/ff_apk/classes.dex */
final class W extends com.google.android.gms.internal.play_billing.J {

    /* renamed from: d, reason: collision with root package name */
    private final transient java.lang.Object[] f18510d;

    /* renamed from: e, reason: collision with root package name */
    private final transient int f18511e;

    /* renamed from: f, reason: collision with root package name */
    private final transient int f18512f;

    W(java.lang.Object[] objArr, int i9, int i10) {
        this.f18510d = objArr;
        this.f18511e = i9;
        this.f18512f = i10;
    }

    @Override // com.google.android.gms.internal.play_billing.G
    final boolean f() {
        return true;
    }

    @Override // java.util.List
    public final java.lang.Object get(int i9) {
        com.google.android.gms.internal.play_billing.AbstractC1590w.a(i9, this.f18512f, "index");
        java.lang.Object obj = this.f18510d[i9 + i9 + this.f18511e];
        j$.util.Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f18512f;
    }
}
