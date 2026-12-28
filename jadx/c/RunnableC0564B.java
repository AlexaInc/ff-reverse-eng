package c;

import android.webkit.WebView;
import java.util.Iterator;
import java.util.Map;

/* renamed from: c.B, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class RunnableC0564B implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0576a0 f9073a;

    public RunnableC0564B(C0576a0 c0576a0) {
        this.f9073a = c0576a0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Iterator it = this.f9073a.f9184d.entrySet().iterator();
        while (it.hasNext()) {
            WebView webView = (WebView) ((Map.Entry) it.next()).getValue();
            if (webView != null) {
                try {
                    webView.destroy();
                } catch (Throwable unused) {
                }
            }
        }
        this.f9073a.f9184d.clear();
        this.f9073a.f9185e.clear();
        this.f9073a.f9186f.clear();
        C0576a0 c0576a0 = this.f9073a;
        c0576a0.f9182b = null;
        c0576a0.f9181a = null;
        c0576a0.f9189i = null;
    }
}
