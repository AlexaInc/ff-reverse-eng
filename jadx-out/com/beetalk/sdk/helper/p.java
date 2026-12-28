package com.beetalk.sdk.helper;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class p implements androidx.lifecycle.InterfaceC0847e {

    /* renamed from: a, reason: collision with root package name */
    public static final com.beetalk.sdk.helper.p f13381a = new com.beetalk.sdk.helper.p();

    @kotlin.Metadata
    public static final class a implements androidx.lifecycle.InterfaceC0847e {
        @Override // androidx.lifecycle.InterfaceC0847e
        public void a(androidx.lifecycle.r owner) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(owner, "owner");
            com.beetalk.sdk.helper.p.f13381a.j();
        }

        @Override // androidx.lifecycle.InterfaceC0847e
        public /* synthetic */ void b(androidx.lifecycle.r rVar) {
            androidx.lifecycle.AbstractC0846d.a(this, rVar);
        }

        @Override // androidx.lifecycle.InterfaceC0847e
        public /* synthetic */ void e(androidx.lifecycle.r rVar) {
            androidx.lifecycle.AbstractC0846d.c(this, rVar);
        }

        @Override // androidx.lifecycle.InterfaceC0847e
        public /* synthetic */ void f(androidx.lifecycle.r rVar) {
            androidx.lifecycle.AbstractC0846d.f(this, rVar);
        }

        @Override // androidx.lifecycle.InterfaceC0847e
        public /* synthetic */ void g(androidx.lifecycle.r rVar) {
            androidx.lifecycle.AbstractC0846d.b(this, rVar);
        }

        @Override // androidx.lifecycle.InterfaceC0847e
        public /* synthetic */ void h(androidx.lifecycle.r rVar) {
            androidx.lifecycle.AbstractC0846d.e(this, rVar);
        }
    }

    private p() {
    }

    private final android.webkit.CookieManager c() {
        try {
            return android.webkit.CookieManager.getInstance();
        } catch (java.lang.Exception unused) {
            return null;
        }
    }

    @Override // androidx.lifecycle.InterfaceC0847e
    public /* synthetic */ void a(androidx.lifecycle.r rVar) {
        androidx.lifecycle.AbstractC0846d.d(this, rVar);
    }

    @Override // androidx.lifecycle.InterfaceC0847e
    public /* synthetic */ void b(androidx.lifecycle.r rVar) {
        androidx.lifecycle.AbstractC0846d.a(this, rVar);
    }

    @Override // androidx.lifecycle.InterfaceC0847e
    public /* synthetic */ void e(androidx.lifecycle.r rVar) {
        androidx.lifecycle.AbstractC0846d.c(this, rVar);
    }

    @Override // androidx.lifecycle.InterfaceC0847e
    public /* synthetic */ void f(androidx.lifecycle.r rVar) {
        androidx.lifecycle.AbstractC0846d.f(this, rVar);
    }

    @Override // androidx.lifecycle.InterfaceC0847e
    public /* synthetic */ void g(androidx.lifecycle.r rVar) {
        androidx.lifecycle.AbstractC0846d.b(this, rVar);
    }

    @Override // androidx.lifecycle.InterfaceC0847e
    public /* synthetic */ void h(androidx.lifecycle.r rVar) {
        androidx.lifecycle.AbstractC0846d.e(this, rVar);
    }

    public final boolean i() {
        return c() != null;
    }

    public final void j() {
        android.webkit.CookieManager c9 = c();
        if (c9 != null) {
            c9.flush();
        }
    }
}
