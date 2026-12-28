package c2;

import S1.C0336e;
import android.content.Context;
import android.content.SharedPreferences;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.L;
import kotlin.jvm.internal.Intrinsics;
import n2.W;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final c f9343a = new c();

    /* renamed from: b, reason: collision with root package name */
    private static final Set f9344b = L.i(new String[]{"fb_mobile_purchase", "StartTrial", "Subscribe"});

    private c() {
    }

    private final boolean c(C0336e c0336e) {
        return !c0336e.h() || (c0336e.h() && f9344b.contains(c0336e.f()));
    }

    public static final boolean d() {
        return (com.facebook.e.z(com.facebook.e.l()) || W.a0() || !e.b()) ? false : true;
    }

    public static final void e(final String str, final C0336e c0336e) {
        Intrinsics.checkNotNullParameter(str, "applicationId");
        Intrinsics.checkNotNullParameter(c0336e, "event");
        if (f9343a.c(c0336e)) {
            com.facebook.e.t().execute(new Runnable() { // from class: c2.a
                @Override // java.lang.Runnable
                public final void run() {
                    c.f(str, c0336e);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(String str, C0336e c0336e) {
        Intrinsics.checkNotNullParameter(str, "$applicationId");
        Intrinsics.checkNotNullParameter(c0336e, "$event");
        e.c(str, CollectionsKt.e(c0336e));
    }

    public static final void g(final String str, final String str2) {
        final Context l5 = com.facebook.e.l();
        if (l5 == null || str == null || str2 == null) {
            return;
        }
        com.facebook.e.t().execute(new Runnable() { // from class: c2.b
            @Override // java.lang.Runnable
            public final void run() {
                c.h(l5, str2, str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(Context context, String str, String str2) {
        Intrinsics.checkNotNullParameter(context, "$context");
        SharedPreferences sharedPreferences = context.getSharedPreferences(str, 0);
        String str3 = str2 + "pingForOnDevice";
        if (sharedPreferences.getLong(str3, 0L) == 0) {
            e.e(str2);
            SharedPreferences.Editor edit = sharedPreferences.edit();
            edit.putLong(str3, System.currentTimeMillis());
            edit.apply();
        }
    }
}
