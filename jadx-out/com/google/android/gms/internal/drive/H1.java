package com.google.android.gms.internal.drive;

/* loaded from: /home/user/ff_apk/classes.dex */
final class H1 implements java.util.Iterator {

    /* renamed from: a, reason: collision with root package name */
    private int f16841a;

    /* renamed from: b, reason: collision with root package name */
    private java.util.Iterator f16842b;

    /* renamed from: c, reason: collision with root package name */
    private final /* synthetic */ com.google.android.gms.internal.drive.F1 f16843c;

    private H1(com.google.android.gms.internal.drive.F1 f12) {
        java.util.List list;
        this.f16843c = f12;
        list = f12.f16831b;
        this.f16841a = list.size();
    }

    private final java.util.Iterator a() {
        java.util.Map map;
        if (this.f16842b == null) {
            map = this.f16843c.f16835f;
            this.f16842b = map.entrySet().iterator();
        }
        return this.f16842b;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        java.util.List list;
        int i9 = this.f16841a;
        if (i9 > 0) {
            list = this.f16843c.f16831b;
            if (i9 <= list.size()) {
                return true;
            }
        }
        return a().hasNext();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ java.lang.Object next() {
        java.util.List list;
        if (a().hasNext()) {
            return (java.util.Map.Entry) a().next();
        }
        list = this.f16843c.f16831b;
        int i9 = this.f16841a - 1;
        this.f16841a = i9;
        return (java.util.Map.Entry) list.get(i9);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new java.lang.UnsupportedOperationException();
    }

    /* synthetic */ H1(com.google.android.gms.internal.drive.F1 f12, com.google.android.gms.internal.drive.G1 g12) {
        this(f12);
    }
}
