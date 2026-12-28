package c;

import com.garena.unity.webview.UnityWebViewActivity;

/* renamed from: c.G, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class RunnableC0569G implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9091a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f9092b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Y f9093c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ UnityWebViewActivity f9094d;

    public RunnableC0569G(UnityWebViewActivity unityWebViewActivity, int i5, String str, Y y5) {
        this.f9094d = unityWebViewActivity;
        this.f9091a = i5;
        this.f9092b = str;
        this.f9093c = y5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        UnityWebViewActivity unityWebViewActivity = this.f9094d;
        int i5 = this.f9091a;
        String str = this.f9092b;
        Y y5 = this.f9093c;
        UnityWebViewActivity.q(unityWebViewActivity, i5, str, y5.f9169a, y5.f9170b);
    }
}
