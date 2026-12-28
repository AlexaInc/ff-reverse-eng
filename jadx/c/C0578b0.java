package c;

import android.app.Activity;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.garena.unity.webview.UnityWebViewActivity;

/* renamed from: c.b0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0578b0 extends D0 {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ UnityWebViewActivity f9192k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0578b0(UnityWebViewActivity unityWebViewActivity, int i5) {
        super(i5);
        this.f9192k = unityWebViewActivity;
    }

    @Override // c.D0
    public final void b(a.e1 e1Var) {
        UnityWebViewActivity unityWebViewActivity = this.f9192k;
        int i5 = this.f9079a;
        boolean z5 = UnityWebViewActivity.f12369w;
        unityWebViewActivity.i(i5, e1Var);
    }

    @Override // c.D0
    public final a.e1 f() {
        return this.f9192k.a(this.f9079a);
    }

    @Override // c.D0
    public final void g(String str) {
        UnityWebViewActivity unityWebViewActivity = this.f9192k;
        int i5 = this.f9079a;
        boolean z5 = UnityWebViewActivity.f12369w;
        unityWebViewActivity.o(unityWebViewActivity.c(i5, "OnConsoleMessage_Android", str));
    }

    @Override // c.D0
    public final WebView h() {
        return (WebView) this.f9192k.f12373b.get(Integer.valueOf(this.f9079a));
    }

    @Override // c.D0
    public final Activity i() {
        return this.f9192k;
    }

    @Override // c.D0
    public final FrameLayout j() {
        return (FrameLayout) this.f9192k.getWindow().getDecorView().getRootView();
    }
}
