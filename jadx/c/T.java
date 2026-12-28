package c;

import a.C0430c;
import android.app.Activity;
import android.widget.FrameLayout;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class T extends T0 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0576a0 f9155b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T(C0576a0 c0576a0, int i5) {
        super(i5);
        this.f9155b = c0576a0;
    }

    @Override // c.T0
    public final a.e1 a() {
        a.e1 e1Var;
        C0576a0 c0576a0 = this.f9155b;
        int i5 = this.f9156a;
        synchronized (c0576a0) {
            e1Var = (a.e1) c0576a0.f9185e.get(Integer.valueOf(i5));
        }
        return e1Var;
    }

    @Override // c.T0
    public final void b(int i5, a.Z0 z02) {
        this.f9155b.f(i5, "OnReceivedError", this.f9155b.f9183c.toJson(z02));
    }

    @Override // c.T0
    public final void c(int i5, a.b1 b1Var) {
        this.f9155b.f(i5, "OnReceivedHttpError", this.f9155b.f9183c.toJson(b1Var));
    }

    @Override // c.T0
    public final void d(C0430c c0430c) {
        C0576a0.H(this.f9155b, this.f9156a, c0430c.code, c0430c.callback, c0430c.id);
    }

    @Override // c.T0
    public final void e(a.e1 e1Var) {
        this.f9155b.f9185e.put(Integer.valueOf(this.f9156a), e1Var);
    }

    @Override // c.T0
    public final void f(String str) {
        this.f9155b.f(this.f9156a, "OnWebViewMessage_Android", str);
    }

    @Override // c.T0
    public final void g(String str, Throwable th) {
        this.f9155b.E(this.f9156a, str, th);
    }

    @Override // c.T0
    public final Activity h() {
        return this.f9155b.f9181a;
    }

    @Override // c.T0
    public final void i(String str) {
        this.f9155b.M(this.f9156a, str);
    }

    @Override // c.T0
    public final void j(String str, Throwable th) {
        this.f9155b.J(this.f9156a, str, th);
    }

    @Override // c.T0
    public final FrameLayout k() {
        return this.f9155b.f9182b;
    }
}
