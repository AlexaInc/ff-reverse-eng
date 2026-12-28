package c;

import android.view.View;
import com.garena.unity.webview.UnityWebViewActivity;

/* renamed from: c.C, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class ViewOnSystemUiVisibilityChangeListenerC0565C implements View.OnSystemUiVisibilityChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ UnityWebViewActivity f9074a;

    public ViewOnSystemUiVisibilityChangeListenerC0565C(UnityWebViewActivity unityWebViewActivity) {
        this.f9074a = unityWebViewActivity;
    }

    @Override // android.view.View.OnSystemUiVisibilityChangeListener
    public final void onSystemUiVisibilityChange(int i5) {
        if ((i5 & 4) == 0) {
            this.f9074a.getWindow().getDecorView().setSystemUiVisibility(UnityWebViewActivity.f12368Y);
        }
    }
}
