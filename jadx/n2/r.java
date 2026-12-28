package n2;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.webkit.WebView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class r extends b0 {

    /* renamed from: X, reason: collision with root package name */
    public static final a f22573X = new a(null);

    /* renamed from: Y, reason: collision with root package name */
    private static final String f22574Y = r.class.getName();

    /* renamed from: y, reason: collision with root package name */
    private boolean f22575y;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final r a(Context context, String str, String str2) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(str, "url");
            Intrinsics.checkNotNullParameter(str2, "expectedRedirectUrl");
            b0.s(context);
            return new r(context, str, str2, null);
        }

        private a() {
        }
    }

    public /* synthetic */ r(Context context, String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F(r rVar) {
        Intrinsics.checkNotNullParameter(rVar, "this$0");
        super.cancel();
    }

    @Override // n2.b0, android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        WebView r5 = r();
        if (!u() || t() || r5 == null || !r5.isShown()) {
            super.cancel();
            return;
        }
        if (this.f22575y) {
            return;
        }
        this.f22575y = true;
        r5.loadUrl("javascript:(function() {  var event = document.createEvent('Event');  event.initEvent('fbPlatformDialogMustClose',true,true);  document.dispatchEvent(event);})();");
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: n2.q
            @Override // java.lang.Runnable
            public final void run() {
                r.F(r.this);
            }
        }, 1500L);
    }

    @Override // n2.b0
    public Bundle w(String str) {
        Bundle p02 = W.p0(Uri.parse(str).getQuery());
        String string = p02.getString("bridge_args");
        p02.remove("bridge_args");
        if (!W.d0(string)) {
            try {
                p02.putBundle("com.facebook.platform.protocol.BRIDGE_ARGS", C2217d.a(new JSONObject(string)));
            } catch (JSONException e5) {
                W.l0(f22574Y, "Unable to parse bridge_args JSON", e5);
            }
        }
        String string2 = p02.getString("method_results");
        p02.remove("method_results");
        if (!W.d0(string2)) {
            try {
                p02.putBundle("com.facebook.platform.protocol.RESULT_ARGS", C2217d.a(new JSONObject(string2)));
            } catch (JSONException e6) {
                W.l0(f22574Y, "Unable to parse bridge_args JSON", e6);
            }
        }
        p02.remove("version");
        p02.putInt("com.facebook.platform.protocol.PROTOCOL_VERSION", C2210K.x());
        return p02;
    }

    private r(Context context, String str, String str2) {
        super(context, str);
        A(str2);
    }
}
