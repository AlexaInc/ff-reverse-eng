package c;

import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.garena.unity.webview.UnityWebViewActivity;

/* renamed from: c.A, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC0563A implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f9071a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ UnityWebViewActivity f9072b;

    public ViewTreeObserverOnGlobalLayoutListenerC0563A(UnityWebViewActivity unityWebViewActivity, FrameLayout frameLayout) {
        this.f9072b = unityWebViewActivity;
        this.f9071a = frameLayout;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        this.f9071a.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        UnityWebViewActivity unityWebViewActivity = this.f9072b;
        boolean z5 = UnityWebViewActivity.f12369w;
        unityWebViewActivity.C();
    }
}
