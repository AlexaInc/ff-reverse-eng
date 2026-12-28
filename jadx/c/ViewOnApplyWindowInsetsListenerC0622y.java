package c;

import android.graphics.Insets;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import com.garena.unity.webview.UnityWebViewActivity;

/* renamed from: c.y, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class ViewOnApplyWindowInsetsListenerC0622y implements View.OnApplyWindowInsetsListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ UnityWebViewActivity f9257a;

    public ViewOnApplyWindowInsetsListenerC0622y(UnityWebViewActivity unityWebViewActivity) {
        this.f9257a = unityWebViewActivity;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        int ime;
        boolean isVisible;
        WindowInsets windowInsets2;
        int systemBars;
        Insets insets;
        int i5;
        int i6;
        int i7;
        int i8;
        ime = WindowInsets.Type.ime();
        isVisible = windowInsets.isVisible(ime);
        if (UnityWebViewActivity.f12371y) {
            Log.i("UWVActivity", "onApplyWindowInsets: insets.isVisible(ime): " + isVisible);
        }
        if (!isVisible) {
            UnityWebViewActivity unityWebViewActivity = this.f9257a;
            systemBars = WindowInsets.Type.systemBars();
            insets = windowInsets.getInsets(systemBars);
            unityWebViewActivity.f12378g = insets;
            if (UnityWebViewActivity.f12371y) {
                i5 = this.f9257a.f12378g.left;
                Integer valueOf = Integer.valueOf(i5);
                i6 = this.f9257a.f12378g.right;
                Integer valueOf2 = Integer.valueOf(i6);
                i7 = this.f9257a.f12378g.top;
                Integer valueOf3 = Integer.valueOf(i7);
                i8 = this.f9257a.f12378g.bottom;
                Log.i("UWVActivity", String.format("onApplyWindowInsets: _SystemBarsWindowInsets: <: %d, >: %d, ^: %d, _: %d", valueOf, valueOf2, valueOf3, Integer.valueOf(i8)));
            }
            if (this.f9257a.hasWindowFocus()) {
                this.f9257a.C();
            }
        }
        windowInsets2 = WindowInsets.CONSUMED;
        return windowInsets2;
    }
}
