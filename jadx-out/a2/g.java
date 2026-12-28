package a2;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public static final a2.g f6552a = new a2.g();

    private g() {
    }

    public static final java.lang.String c(byte[] bytes) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bytes, "bytes");
        java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer();
        for (byte b9 : bytes) {
            G7.G g9 = G7.G.f1234a;
            java.lang.String format = java.lang.String.format("%02x", java.util.Arrays.copyOf(new java.lang.Object[]{java.lang.Byte.valueOf(b9)}, 1));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(format, "format(format, *args)");
            stringBuffer.append(format);
        }
        java.lang.String stringBuffer2 = stringBuffer.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(stringBuffer2, "toString(...)");
        return stringBuffer2;
    }

    public static final java.lang.String d() {
        android.content.Context l9 = com.facebook.e.l();
        try {
            java.lang.String str = l9.getPackageManager().getPackageInfo(l9.getPackageName(), 0).versionName;
            return str == null ? "" : str;
        } catch (android.content.pm.PackageManager.NameNotFoundException unused) {
            return "";
        }
    }

    public static final android.view.View e(android.app.Activity activity) {
        if (activity == null) {
            return null;
        }
        try {
            android.view.Window window = activity.getWindow();
            if (window == null) {
                return null;
            }
            return window.getDecorView().getRootView();
        } catch (java.lang.Exception unused) {
            return null;
        }
    }

    public static final boolean f() {
        java.lang.String FINGERPRINT = android.os.Build.FINGERPRINT;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(FINGERPRINT, "FINGERPRINT");
        if (kotlin.text.StringsKt.J(FINGERPRINT, "generic", false, 2, null)) {
            return true;
        }
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(FINGERPRINT, "FINGERPRINT");
        if (kotlin.text.StringsKt.J(FINGERPRINT, "unknown", false, 2, null)) {
            return true;
        }
        java.lang.String MODEL = android.os.Build.MODEL;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
        if (kotlin.text.StringsKt.P(MODEL, "google_sdk", false, 2, null)) {
            return true;
        }
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
        if (kotlin.text.StringsKt.P(MODEL, "Emulator", false, 2, null)) {
            return true;
        }
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
        if (kotlin.text.StringsKt.P(MODEL, "Android SDK built for x86", false, 2, null)) {
            return true;
        }
        java.lang.String MANUFACTURER = android.os.Build.MANUFACTURER;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(MANUFACTURER, "MANUFACTURER");
        if (kotlin.text.StringsKt.P(MANUFACTURER, "Genymotion", false, 2, null)) {
            return true;
        }
        java.lang.String BRAND = android.os.Build.BRAND;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(BRAND, "BRAND");
        if (kotlin.text.StringsKt.J(BRAND, "generic", false, 2, null)) {
            java.lang.String DEVICE = android.os.Build.DEVICE;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(DEVICE, "DEVICE");
            if (kotlin.text.StringsKt.J(DEVICE, "generic", false, 2, null)) {
                return true;
            }
        }
        return kotlin.jvm.internal.Intrinsics.a("google_sdk", android.os.Build.PRODUCT);
    }

    public static final double g(java.lang.String str) {
        try {
            java.util.regex.Matcher matcher = java.util.regex.Pattern.compile("[-+]*\\d+([.,]\\d+)*([.,]\\d+)?", 8).matcher(str);
            if (!matcher.find()) {
                return 0.0d;
            }
            return java.text.NumberFormat.getNumberInstance(n2.W.A()).parse(matcher.group(0)).doubleValue();
        } catch (java.text.ParseException unused) {
            return 0.0d;
        }
    }

    public static final void a() {
    }

    public static final void b() {
    }
}
