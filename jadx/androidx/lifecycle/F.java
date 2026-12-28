package androidx.lifecycle;

import androidx.lifecycle.AbstractC0515k;
import androidx.lifecycle.C0506b;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class F implements InterfaceC0519o {

    /* renamed from: a, reason: collision with root package name */
    private final Object f7266a;

    /* renamed from: b, reason: collision with root package name */
    private final C0506b.a f7267b;

    F(Object obj) {
        this.f7266a = obj;
        this.f7267b = C0506b.f7320c.c(obj.getClass());
    }

    @Override // androidx.lifecycle.InterfaceC0519o
    public void d(r rVar, AbstractC0515k.a aVar) {
        this.f7267b.a(rVar, aVar, this.f7266a);
    }
}
