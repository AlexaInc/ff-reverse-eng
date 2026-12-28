package c;

import android.app.Activity;
import android.webkit.WebView;
import android.widget.FrameLayout;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class S extends D0 {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C0576a0 f9154k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S(C0576a0 c0576a0, int i5) {
        super(i5);
        this.f9154k = c0576a0;
    }

    @Override // c.D0
    public final void b(a.e1 e1Var) {
        this.f9154k.f9185e.put(Integer.valueOf(this.f9079a), e1Var);
    }

    @Override // c.D0
    public final a.e1 f() {
        a.e1 e1Var;
        C0576a0 c0576a0 = this.f9154k;
        int i5 = this.f9079a;
        synchronized (c0576a0) {
            e1Var = (a.e1) c0576a0.f9185e.get(Integer.valueOf(i5));
        }
        return e1Var;
    }

    @Override // c.D0
    public final void g(String str) {
        this.f9154k.f(this.f9079a, "OnConsoleMessage_Android", str);
    }

    @Override // c.D0
    public final WebView h() {
        WebView webView;
        C0576a0 c0576a0 = this.f9154k;
        int i5 = this.f9079a;
        synchronized (c0576a0) {
            webView = (WebView) c0576a0.f9184d.get(Integer.valueOf(i5));
        }
        return webView;
    }

    @Override // c.D0
    public final Activity i() {
        return this.f9154k.f9181a;
    }

    @Override // c.D0
    public final FrameLayout j() {
        return this.f9154k.f9182b;
    }
}
