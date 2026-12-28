package c;

import a.C0431e;
import android.webkit.ValueCallback;
import com.google.gson.Gson;

/* renamed from: c.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0575a implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f9174a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f9175b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f9176c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0576a0 f9177d;

    public C0575a(C0576a0 c0576a0, String str, int i5, String str2) {
        this.f9177d = c0576a0;
        this.f9174a = str;
        this.f9175b = i5;
        this.f9176c = str2;
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        String str = (String) obj;
        try {
            String str2 = this.f9174a;
            if (str2 == null || str2.length() <= 0) {
                return;
            }
            this.f9177d.M(this.f9175b, "@evaluateJavascript.ValueCallback(): " + str);
            C0576a0 c0576a0 = this.f9177d;
            int i5 = this.f9175b;
            String str3 = this.f9174a;
            String str4 = this.f9176c;
            c0576a0.getClass();
            c0576a0.M(i5, "@sendJavaScriptResultToUnity: " + str);
            Gson gson = c0576a0.f9183c;
            C0431e c0431e = new C0431e();
            c0431e.value = str;
            c0431e.callback = str3;
            c0431e.id = str4;
            c0576a0.f(i5, "OnJavaScriptResult", gson.toJson(c0431e));
        } catch (Throwable th) {
            this.f9177d.J(this.f9175b, "@evaluateJavascript.ValueCallback()", th);
            this.f9177d.I(this.f9175b, th.getMessage(), this.f9174a, this.f9176c);
        }
    }
}
