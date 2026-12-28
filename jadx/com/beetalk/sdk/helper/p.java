package com.beetalk.sdk.helper;

import android.webkit.CookieManager;
import androidx.lifecycle.AbstractC0508d;
import androidx.lifecycle.InterfaceC0509e;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class p implements InterfaceC0509e {

    /* renamed from: a, reason: collision with root package name */
    public static final p f10298a = new p();

    @Metadata
    public static final class a implements InterfaceC0509e {
        @Override // androidx.lifecycle.InterfaceC0509e
        public void a(androidx.lifecycle.r rVar) {
            Intrinsics.checkNotNullParameter(rVar, "owner");
            p.f10298a.j();
        }

        @Override // androidx.lifecycle.InterfaceC0509e
        public /* synthetic */ void b(androidx.lifecycle.r rVar) {
            AbstractC0508d.a(this, rVar);
        }

        @Override // androidx.lifecycle.InterfaceC0509e
        public /* synthetic */ void e(androidx.lifecycle.r rVar) {
            AbstractC0508d.c(this, rVar);
        }

        @Override // androidx.lifecycle.InterfaceC0509e
        public /* synthetic */ void f(androidx.lifecycle.r rVar) {
            AbstractC0508d.f(this, rVar);
        }

        @Override // androidx.lifecycle.InterfaceC0509e
        public /* synthetic */ void g(androidx.lifecycle.r rVar) {
            AbstractC0508d.b(this, rVar);
        }

        @Override // androidx.lifecycle.InterfaceC0509e
        public /* synthetic */ void h(androidx.lifecycle.r rVar) {
            AbstractC0508d.e(this, rVar);
        }
    }

    private p() {
    }

    private final CookieManager c() {
        try {
            return CookieManager.getInstance();
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // androidx.lifecycle.InterfaceC0509e
    public /* synthetic */ void a(androidx.lifecycle.r rVar) {
        AbstractC0508d.d(this, rVar);
    }

    @Override // androidx.lifecycle.InterfaceC0509e
    public /* synthetic */ void b(androidx.lifecycle.r rVar) {
        AbstractC0508d.a(this, rVar);
    }

    @Override // androidx.lifecycle.InterfaceC0509e
    public /* synthetic */ void e(androidx.lifecycle.r rVar) {
        AbstractC0508d.c(this, rVar);
    }

    @Override // androidx.lifecycle.InterfaceC0509e
    public /* synthetic */ void f(androidx.lifecycle.r rVar) {
        AbstractC0508d.f(this, rVar);
    }

    @Override // androidx.lifecycle.InterfaceC0509e
    public /* synthetic */ void g(androidx.lifecycle.r rVar) {
        AbstractC0508d.b(this, rVar);
    }

    @Override // androidx.lifecycle.InterfaceC0509e
    public /* synthetic */ void h(androidx.lifecycle.r rVar) {
        AbstractC0508d.e(this, rVar);
    }

    public final boolean i() {
        return c() != null;
    }

    public final void j() {
        CookieManager c5 = c();
        if (c5 != null) {
            c5.flush();
        }
    }
}
