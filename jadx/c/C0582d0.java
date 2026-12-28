package c;

import a.C0430c;
import android.app.Activity;
import android.widget.FrameLayout;
import com.garena.unity.webview.UnityWebViewActivity;

/* renamed from: c.d0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0582d0 extends T0 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ UnityWebViewActivity f9198b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0582d0(UnityWebViewActivity unityWebViewActivity, int i5) {
        super(i5);
        this.f9198b = unityWebViewActivity;
    }

    @Override // c.T0
    public final a.e1 a() {
        return this.f9198b.a(this.f9156a);
    }

    @Override // c.T0
    public final void b(int i5, a.Z0 z02) {
        String json = this.f9198b.f12377f.toJson(z02);
        UnityWebViewActivity unityWebViewActivity = this.f9198b;
        unityWebViewActivity.o(unityWebViewActivity.c(i5, "OnReceivedError", json));
    }

    @Override // c.T0
    public final void c(int i5, a.b1 b1Var) {
        String json = this.f9198b.f12377f.toJson(b1Var);
        UnityWebViewActivity unityWebViewActivity = this.f9198b;
        unityWebViewActivity.o(unityWebViewActivity.c(i5, "OnReceivedHttpError", json));
    }

    @Override // c.T0
    public final void d(C0430c c0430c) {
        UnityWebViewActivity unityWebViewActivity = this.f9198b;
        boolean z5 = UnityWebViewActivity.f12369w;
        unityWebViewActivity.d(c0430c);
    }

    @Override // c.T0
    public final void e(a.e1 e1Var) {
        UnityWebViewActivity unityWebViewActivity = this.f9198b;
        int i5 = this.f9156a;
        boolean z5 = UnityWebViewActivity.f12369w;
        unityWebViewActivity.i(i5, e1Var);
    }

    @Override // c.T0
    public final void f(String str) {
        UnityWebViewActivity unityWebViewActivity = this.f9198b;
        int i5 = this.f9156a;
        boolean z5 = UnityWebViewActivity.f12369w;
        unityWebViewActivity.o(unityWebViewActivity.c(i5, "OnWebViewMessage_Android", str));
    }

    @Override // c.T0
    public final void g(String str, Throwable th) {
        UnityWebViewActivity unityWebViewActivity = this.f9198b;
        int i5 = this.f9156a;
        boolean z5 = UnityWebViewActivity.f12369w;
        unityWebViewActivity.l(i5, str, th);
    }

    @Override // c.T0
    public final Activity h() {
        return this.f9198b;
    }

    @Override // c.T0
    public final void i(String str) {
        UnityWebViewActivity unityWebViewActivity = this.f9198b;
        int i5 = this.f9156a;
        boolean z5 = UnityWebViewActivity.f12369w;
        unityWebViewActivity.k(i5, str);
    }

    @Override // c.T0
    public final void j(String str, Throwable th) {
        UnityWebViewActivity unityWebViewActivity = this.f9198b;
        int i5 = this.f9156a;
        boolean z5 = UnityWebViewActivity.f12369w;
        a.e1 a5 = unityWebViewActivity.a(i5);
        if (a5 != null && a5.f3708j) {
            unityWebViewActivity.l(i5, str, th);
        }
    }

    @Override // c.T0
    public final FrameLayout k() {
        return (FrameLayout) this.f9198b.getWindow().getDecorView().getRootView();
    }
}
