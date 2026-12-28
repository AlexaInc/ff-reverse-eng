package a2;

import G7.G;
import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.view.View;
import android.view.Window;
import java.text.NumberFormat;
import java.text.ParseException;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import n2.W;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public static final g f3753a = new g();

    private g() {
    }

    public static final String c(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "bytes");
        StringBuffer stringBuffer = new StringBuffer();
        for (byte b5 : bArr) {
            G g5 = G.a;
            String format = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b5)}, 1));
            Intrinsics.checkNotNullExpressionValue(format, "format(format, *args)");
            stringBuffer.append(format);
        }
        String stringBuffer2 = stringBuffer.toString();
        Intrinsics.checkNotNullExpressionValue(stringBuffer2, "toString(...)");
        return stringBuffer2;
    }

    public static final String d() {
        Context l5 = com.facebook.e.l();
        try {
            String str = l5.getPackageManager().getPackageInfo(l5.getPackageName(), 0).versionName;
            return str == null ? "" : str;
        } catch (PackageManager.NameNotFoundException unused) {
            return "";
        }
    }

    public static final View e(Activity activity) {
        if (activity == null) {
            return null;
        }
        try {
            Window window = activity.getWindow();
            if (window == null) {
                return null;
            }
            return window.getDecorView().getRootView();
        } catch (Exception unused) {
            return null;
        }
    }

    public static final boolean f() {
        String str = Build.FINGERPRINT;
        Intrinsics.checkNotNullExpressionValue(str, "FINGERPRINT");
        if (StringsKt.J(str, "generic", false, 2, (Object) null)) {
            return true;
        }
        Intrinsics.checkNotNullExpressionValue(str, "FINGERPRINT");
        if (StringsKt.J(str, "unknown", false, 2, (Object) null)) {
            return true;
        }
        String str2 = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(str2, "MODEL");
        if (StringsKt.P(str2, "google_sdk", false, 2, (Object) null)) {
            return true;
        }
        Intrinsics.checkNotNullExpressionValue(str2, "MODEL");
        if (StringsKt.P(str2, "Emulator", false, 2, (Object) null)) {
            return true;
        }
        Intrinsics.checkNotNullExpressionValue(str2, "MODEL");
        if (StringsKt.P(str2, "Android SDK built for x86", false, 2, (Object) null)) {
            return true;
        }
        String str3 = Build.MANUFACTURER;
        Intrinsics.checkNotNullExpressionValue(str3, "MANUFACTURER");
        if (StringsKt.P(str3, "Genymotion", false, 2, (Object) null)) {
            return true;
        }
        String str4 = Build.BRAND;
        Intrinsics.checkNotNullExpressionValue(str4, "BRAND");
        if (StringsKt.J(str4, "generic", false, 2, (Object) null)) {
            String str5 = Build.DEVICE;
            Intrinsics.checkNotNullExpressionValue(str5, "DEVICE");
            if (StringsKt.J(str5, "generic", false, 2, (Object) null)) {
                return true;
            }
        }
        return Intrinsics.a("google_sdk", Build.PRODUCT);
    }

    public static final double g(String str) {
        try {
            Matcher matcher = Pattern.compile("[-+]*\\d+([.,]\\d+)*([.,]\\d+)?", 8).matcher(str);
            if (!matcher.find()) {
                return 0.0d;
            }
            return NumberFormat.getNumberInstance(W.A()).parse(matcher.group(0)).doubleValue();
        } catch (ParseException unused) {
            return 0.0d;
        }
    }

    public static final void a() {
    }

    public static final void b() {
    }
}
