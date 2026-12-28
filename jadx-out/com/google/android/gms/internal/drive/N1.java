package com.google.android.gms.internal.drive;

/* loaded from: /home/user/ff_apk/classes.dex */
final class N1 implements java.util.Iterator {

    /* renamed from: a, reason: collision with root package name */
    private int f16901a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f16902b;

    /* renamed from: c, reason: collision with root package name */
    private java.util.Iterator f16903c;

    /* renamed from: d, reason: collision with root package name */
    private final /* synthetic */ com.google.android.gms.internal.drive.F1 f16904d;

    private N1(com.google.android.gms.internal.drive.F1 f12) {
        this.f16904d = f12;
        this.f16901a = -1;
    }

    private final java.util.Iterator a() {
        java.util.Map map;
        if (this.f16903c == null) {
            map = this.f16904d.f16832c;
            this.f16903c = map.entrySet().iterator();
        }
        return this.f16903c;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        java.util.List list;
        java.util.Map map;
        int i9 = this.f16901a + 1;
        list = this.f16904d.f16831b;
        if (i9 >= list.size()) {
            map = this.f16904d.f16832c;
            if (map.isEmpty() || !a().hasNext()) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Iterator
    public final /* synthetic */ java.lang.Object next() {
        java.util.List list;
        java.util.List list2;
        this.f16902b = true;
        int i9 = this.f16901a + 1;
        this.f16901a = i9;
        list = this.f16904d.f16831b;
        if (i9 >= list.size()) {
            return (java.util.Map.Entry) a().next();
        }
        list2 = this.f16904d.f16831b;
        return (java.util.Map.Entry) list2.get(this.f16901a);
    }

    @Override // java.util.Iterator
    public final void remove() {
        java.util.List list;
        if (!this.f16902b) {
            throw new java.lang.IllegalStateException("remove() was called before next()");
        }
        this.f16902b = false;
        this.f16904d.r();
        int i9 = this.f16901a;
        list = this.f16904d.f16831b;
        if (i9 >= list.size()) {
            a().remove();
            return;
        }
        com.google.android.gms.internal.drive.F1 f12 = this.f16904d;
        int i10 = this.f16901a;
        this.f16901a = i10 - 1;
        f12.j(i10);
    }

    /* synthetic */ N1(com.google.android.gms.internal.drive.F1 f12, com.google.android.gms.internal.drive.G1 g12) {
        this(f12);
    }
}
