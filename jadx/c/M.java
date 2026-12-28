package c;

import android.content.Intent;
import com.garena.unity.webview.UnityWebViewActivity;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class M implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Intent f9120a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O f9121b;

    public M(O o5, Intent intent) {
        this.f9121b = o5;
        this.f9120a = intent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        UnityWebViewActivity unityWebViewActivity = this.f9121b.f9125a;
        Intent intent = this.f9120a;
        boolean z5 = UnityWebViewActivity.f12369w;
        unityWebViewActivity.z(intent);
    }
}
