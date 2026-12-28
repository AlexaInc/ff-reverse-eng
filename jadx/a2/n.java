package a2;

import G7.G;
import R1.B;
import S1.F;
import S1.p;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.FF.voiceengine.FFVoiceConst;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import n2.C2207H;
import w2.C2435a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public static final n f3784a = new n();

    /* renamed from: b, reason: collision with root package name */
    private static final String f3785b = n.class.getCanonicalName();

    /* renamed from: c, reason: collision with root package name */
    private static final long[] f3786c = {300000, 900000, 1800000, 3600000, 21600000, 43200000, 86400000, 172800000, 259200000, 604800000, 1209600000, 1814400000, 2419200000L, 5184000000L, 7776000000L, 10368000000L, 12960000000L, 15552000000L, 31536000000L};

    private n() {
    }

    private final String a(Context context) {
        try {
            PackageManager packageManager = context.getPackageManager();
            String str = "PCKGCHKSUM;" + packageManager.getPackageInfo(context.getPackageName(), 0).versionName;
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.facebook.sdk.appEventPreferences", 0);
            String string = sharedPreferences.getString(str, null);
            if (string != null && string.length() == 32) {
                return string;
            }
            String c5 = l.c(context, null);
            if (c5 == null) {
                ApplicationInfo applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 0);
                Intrinsics.checkNotNullExpressionValue(applicationInfo, "getApplicationInfo(...)");
                c5 = l.b(applicationInfo.sourceDir);
            }
            sharedPreferences.edit().putString(str, c5).apply();
            return c5;
        } catch (Exception unused) {
            return null;
        }
    }

    public static final int b(long j5) {
        int i5 = 0;
        while (true) {
            long[] jArr = f3786c;
            if (i5 >= jArr.length || jArr[i5] >= j5) {
                break;
            }
            i5++;
        }
        return i5;
    }

    public static final void c(String str, o oVar, String str2, Context context) {
        String str3;
        Intrinsics.checkNotNullParameter(str, "activityName");
        Intrinsics.checkNotNullParameter(context, "context");
        if (oVar == null || (str3 = oVar.toString()) == null) {
            str3 = "Unclassified";
        }
        Bundle bundle = new Bundle();
        bundle.putString("fb_mobile_launch_source", str3);
        bundle.putString("fb_mobile_pckg_fp", f3784a.a(context));
        bundle.putString("fb_mobile_app_cert_hash", C2435a.a(context));
        F.a aVar = F.f2371b;
        F b5 = aVar.b(str, str2, null);
        b5.d("fb_mobile_activate_app", bundle);
        if (aVar.d() != p.b.f2443b) {
            b5.a();
        }
    }

    private final void d() {
        C2207H.a aVar = C2207H.f22397e;
        B b5 = B.f2210e;
        String str = f3785b;
        Intrinsics.c(str);
        aVar.b(b5, str, "Clock skew detected");
    }

    public static final void e(String str, m mVar, String str2) {
        long longValue;
        String str3;
        Intrinsics.checkNotNullParameter(str, "activityName");
        if (mVar == null) {
            return;
        }
        Long b5 = mVar.b();
        if (b5 != null) {
            longValue = b5.longValue();
        } else {
            Long e5 = mVar.e();
            longValue = 0 - (e5 != null ? e5.longValue() : 0L);
        }
        if (longValue < 0) {
            f3784a.d();
            longValue = 0;
        }
        long f5 = mVar.f();
        if (f5 < 0) {
            f3784a.d();
            f5 = 0;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("fb_mobile_app_interruptions", mVar.c());
        G g5 = G.a;
        String format = String.format(Locale.ROOT, "session_quanta_%d", Arrays.copyOf(new Object[]{Integer.valueOf(b(longValue))}, 1));
        Intrinsics.checkNotNullExpressionValue(format, "format(locale, format, *args)");
        bundle.putString("fb_mobile_time_between_sessions", format);
        o g6 = mVar.g();
        if (g6 == null || (str3 = g6.toString()) == null) {
            str3 = "Unclassified";
        }
        bundle.putString("fb_mobile_launch_source", str3);
        Long e6 = mVar.e();
        bundle.putLong("_logTime", (e6 != null ? e6.longValue() : 0L) / FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF);
        F.f2371b.b(str, str2, null).c("fb_mobile_deactivate_app", f5 / 1000, bundle);
    }
}
