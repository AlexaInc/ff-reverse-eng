package androidx.fragment.app;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class k {

    /* renamed from: a, reason: collision with root package name */
    private final m f7187a;

    private k(m mVar) {
        this.f7187a = mVar;
    }

    public static k b(m mVar) {
        return new k((m) V.g.h(mVar, "callbacks == null"));
    }

    public void a(Fragment fragment) {
        m mVar = this.f7187a;
        mVar.f7193e.l(mVar, mVar, fragment);
    }

    public void c() {
        this.f7187a.f7193e.w();
    }

    public boolean d(MenuItem menuItem) {
        return this.f7187a.f7193e.z(menuItem);
    }

    public void e() {
        this.f7187a.f7193e.A();
    }

    public void f() {
        this.f7187a.f7193e.C();
    }

    public void g() {
        this.f7187a.f7193e.L();
    }

    public void h() {
        this.f7187a.f7193e.P();
    }

    public void i() {
        this.f7187a.f7193e.Q();
    }

    public void j() {
        this.f7187a.f7193e.S();
    }

    public boolean k() {
        return this.f7187a.f7193e.Z(true);
    }

    public FragmentManager l() {
        return this.f7187a.f7193e;
    }

    public void m() {
        this.f7187a.f7193e.P0();
    }

    public View n(View view, String str, Context context, AttributeSet attributeSet) {
        return this.f7187a.f7193e.t0().onCreateView(view, str, context, attributeSet);
    }
}
