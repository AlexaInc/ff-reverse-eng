package com.google.android.gms.internal.drive;

import java.util.Iterator;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.drive.v1, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C0892v1 implements C1 {

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC0878q1 f14057a;

    /* renamed from: b, reason: collision with root package name */
    private final T1 f14058b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f14059c;

    /* renamed from: d, reason: collision with root package name */
    private final I0 f14060d;

    private C0892v1(T1 t12, I0 i02, InterfaceC0878q1 interfaceC0878q1) {
        this.f14058b = t12;
        this.f14059c = i02.f(interfaceC0878q1);
        this.f14060d = i02;
        this.f14057a = interfaceC0878q1;
    }

    static C0892v1 f(T1 t12, I0 i02, InterfaceC0878q1 interfaceC0878q1) {
        return new C0892v1(t12, i02, interfaceC0878q1);
    }

    @Override // com.google.android.gms.internal.drive.C1
    public final int a(Object obj) {
        T1 t12 = this.f14058b;
        int h5 = t12.h(t12.g(obj));
        return this.f14059c ? h5 + this.f14060d.c(obj).m() : h5;
    }

    @Override // com.google.android.gms.internal.drive.C1
    public final void b(Object obj, o2 o2Var) {
        Iterator c5 = this.f14060d.c(obj).c();
        if (c5.hasNext()) {
            android.support.v4.media.session.b.a(((Map.Entry) c5.next()).getKey());
            throw null;
        }
        T1 t12 = this.f14058b;
        t12.b(t12.g(obj), o2Var);
    }

    @Override // com.google.android.gms.internal.drive.C1
    public final void c(Object obj, Object obj2) {
        E1.g(this.f14058b, obj, obj2);
        if (this.f14059c) {
            E1.e(this.f14060d, obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.drive.C1
    public final void d(Object obj) {
        this.f14058b.c(obj);
        this.f14060d.e(obj);
    }

    @Override // com.google.android.gms.internal.drive.C1
    public final boolean e(Object obj) {
        return this.f14060d.c(obj).b();
    }

    @Override // com.google.android.gms.internal.drive.C1
    public final boolean equals(Object obj, Object obj2) {
        if (!this.f14058b.g(obj).equals(this.f14058b.g(obj2))) {
            return false;
        }
        if (this.f14059c) {
            return this.f14060d.c(obj).equals(this.f14060d.c(obj2));
        }
        return true;
    }

    @Override // com.google.android.gms.internal.drive.C1
    public final int hashCode(Object obj) {
        int hashCode = this.f14058b.g(obj).hashCode();
        return this.f14059c ? (hashCode * 53) + this.f14060d.c(obj).hashCode() : hashCode;
    }
}
