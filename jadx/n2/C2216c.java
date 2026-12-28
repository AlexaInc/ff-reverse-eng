package n2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import w0.C2433a;

/* renamed from: n2.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C2216c extends BroadcastReceiver {

    /* renamed from: c, reason: collision with root package name */
    private static C2216c f22509c;

    /* renamed from: a, reason: collision with root package name */
    private final Context f22511a;

    /* renamed from: b, reason: collision with root package name */
    public static final a f22508b = new a(null);

    /* renamed from: d, reason: collision with root package name */
    private static final String f22510d = "com.parse.bolts.measurement_event";

    /* renamed from: n2.c$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final C2216c a(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (C2216c.f22509c != null) {
                return C2216c.f22509c;
            }
            C2216c c2216c = new C2216c(context, null);
            c2216c.e();
            C2216c.f22509c = c2216c;
            return C2216c.f22509c;
        }

        private a() {
        }
    }

    public /* synthetic */ C2216c(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    private final void d() {
        C2433a b5 = C2433a.b(this.f22511a);
        Intrinsics.checkNotNullExpressionValue(b5, "getInstance(...)");
        b5.e(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e() {
        C2433a b5 = C2433a.b(this.f22511a);
        Intrinsics.checkNotNullExpressionValue(b5, "getInstance(...)");
        b5.c(this, new IntentFilter(f22510d));
    }

    public final void finalize() {
        d();
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        S1.F f5 = new S1.F(context);
        String str = "bf_" + (intent != null ? intent.getStringExtra("event_name") : null);
        Bundle bundleExtra = intent != null ? intent.getBundleExtra("event_args") : null;
        Bundle bundle = new Bundle();
        Set<String> keySet = bundleExtra != null ? bundleExtra.keySet() : null;
        if (keySet != null) {
            for (String str2 : keySet) {
                Intrinsics.c(str2);
                bundle.putString(new Regex("[ -]*$").replace(new Regex("^[ -]*").replace(new Regex("[^0-9a-zA-Z _-]").replace(str2, "-"), ""), ""), (String) bundleExtra.get(str2));
            }
        }
        f5.d(str, bundle);
    }

    private C2216c(Context context) {
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        this.f22511a = applicationContext;
    }
}
