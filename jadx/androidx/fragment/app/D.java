package androidx.fragment.app;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import androidx.lifecycle.AbstractC0515k;
import androidx.lifecycle.C0523t;
import androidx.lifecycle.InterfaceC0513i;
import androidx.lifecycle.M;
import androidx.lifecycle.P;
import androidx.lifecycle.X;
import androidx.lifecycle.a0;
import androidx.lifecycle.b0;
import t0.AbstractC2364a;
import t0.C2365b;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class D implements F0.f, b0, InterfaceC0513i {

    /* renamed from: a, reason: collision with root package name */
    private final Fragment f6882a;

    /* renamed from: b, reason: collision with root package name */
    private final a0 f6883b;

    /* renamed from: c, reason: collision with root package name */
    private X.c f6884c;

    /* renamed from: d, reason: collision with root package name */
    private C0523t f6885d = null;

    /* renamed from: e, reason: collision with root package name */
    private F0.e f6886e = null;

    D(Fragment fragment, a0 a0Var) {
        this.f6882a = fragment;
        this.f6883b = a0Var;
    }

    void a(AbstractC0515k.a aVar) {
        this.f6885d.i(aVar);
    }

    void c() {
        if (this.f6885d == null) {
            this.f6885d = new C0523t(this);
            F0.e a5 = F0.e.a(this);
            this.f6886e = a5;
            a5.c();
        }
    }

    boolean d() {
        return this.f6885d != null;
    }

    void e(Bundle bundle) {
        this.f6886e.d(bundle);
    }

    @Override // androidx.lifecycle.InterfaceC0513i
    public X.c f() {
        Application application;
        X.c f5 = this.f6882a.f();
        if (!f5.equals(this.f6882a.f6972z1)) {
            this.f6884c = f5;
            return f5;
        }
        if (this.f6884c == null) {
            Context applicationContext = this.f6882a.t1().getApplicationContext();
            while (true) {
                if (!(applicationContext instanceof ContextWrapper)) {
                    application = null;
                    break;
                }
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            }
            Fragment fragment = this.f6882a;
            this.f6884c = new P(application, fragment, fragment.s());
        }
        return this.f6884c;
    }

    @Override // androidx.lifecycle.InterfaceC0513i
    public AbstractC2364a g() {
        Application application;
        Context applicationContext = this.f6882a.t1().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        C2365b c2365b = new C2365b();
        if (application != null) {
            c2365b.c(X.a.f7314g, application);
        }
        c2365b.c(M.f7282a, this.f6882a);
        c2365b.c(M.f7283b, this);
        if (this.f6882a.s() != null) {
            c2365b.c(M.f7284c, this.f6882a.s());
        }
        return c2365b;
    }

    @Override // androidx.lifecycle.r
    public AbstractC0515k getLifecycle() {
        c();
        return this.f6885d;
    }

    void h(Bundle bundle) {
        this.f6886e.e(bundle);
    }

    void i(AbstractC0515k.b bVar) {
        this.f6885d.n(bVar);
    }

    @Override // androidx.lifecycle.b0
    public a0 m() {
        c();
        return this.f6883b;
    }

    @Override // F0.f
    public F0.d r() {
        c();
        return this.f6886e.b();
    }
}
