package Y1;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import n2.C2231s;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public static final k f3571a = new k();

    /* renamed from: b, reason: collision with root package name */
    private static final AtomicBoolean f3572b = new AtomicBoolean(false);

    private k() {
    }

    public static final void a() {
        f3572b.set(true);
        b();
    }

    public static final void b() {
        if (f3572b.get()) {
            if (f3571a.c() && C2231s.g(C2231s.b.f22578W0)) {
                f.d(com.facebook.e.l());
            } else {
                a.g();
            }
        }
    }

    private final boolean c() {
        try {
            Context l5 = com.facebook.e.l();
            ApplicationInfo applicationInfo = l5.getPackageManager().getApplicationInfo(l5.getPackageName(), 128);
            Intrinsics.checkNotNullExpressionValue(applicationInfo, "getApplicationInfo(...)");
            String string = applicationInfo.metaData.getString("com.google.android.play.billingclient.version");
            if (string == null) {
                return false;
            }
            return Integer.parseInt((String) StringsKt.split$default(string, new String[]{"."}, false, 3, 2, (Object) null).get(0)) >= 2;
        } catch (Exception unused) {
            return false;
        }
    }
}
