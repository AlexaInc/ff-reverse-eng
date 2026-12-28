package kotlin.text;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class Charsets {

    @org.jetbrains.annotations.NotNull
    public static final java.nio.charset.Charset UTF_8;

    /* renamed from: a, reason: collision with root package name */
    @org.jetbrains.annotations.NotNull
    public static final kotlin.text.Charsets f27392a = new kotlin.text.Charsets();

    /* renamed from: b, reason: collision with root package name */
    public static final java.nio.charset.Charset f27393b;

    /* renamed from: c, reason: collision with root package name */
    public static final java.nio.charset.Charset f27394c;

    /* renamed from: d, reason: collision with root package name */
    public static final java.nio.charset.Charset f27395d;

    /* renamed from: e, reason: collision with root package name */
    public static final java.nio.charset.Charset f27396e;

    /* renamed from: f, reason: collision with root package name */
    public static final java.nio.charset.Charset f27397f;

    /* renamed from: g, reason: collision with root package name */
    private static volatile java.nio.charset.Charset f27398g;

    /* renamed from: h, reason: collision with root package name */
    private static volatile java.nio.charset.Charset f27399h;

    static {
        java.nio.charset.Charset forName = java.nio.charset.Charset.forName("UTF-8");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(forName, "forName(...)");
        UTF_8 = forName;
        java.nio.charset.Charset forName2 = java.nio.charset.Charset.forName("UTF-16");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(forName2, "forName(...)");
        f27393b = forName2;
        java.nio.charset.Charset forName3 = java.nio.charset.Charset.forName("UTF-16BE");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(forName3, "forName(...)");
        f27394c = forName3;
        java.nio.charset.Charset forName4 = java.nio.charset.Charset.forName("UTF-16LE");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(forName4, "forName(...)");
        f27395d = forName4;
        java.nio.charset.Charset forName5 = java.nio.charset.Charset.forName("US-ASCII");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(forName5, "forName(...)");
        f27396e = forName5;
        java.nio.charset.Charset forName6 = java.nio.charset.Charset.forName("ISO-8859-1");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(forName6, "forName(...)");
        f27397f = forName6;
    }

    private Charsets() {
    }

    public final java.nio.charset.Charset a() {
        java.nio.charset.Charset charset = f27399h;
        if (charset != null) {
            return charset;
        }
        java.nio.charset.Charset forName = java.nio.charset.Charset.forName("UTF-32BE");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(forName, "forName(...)");
        f27399h = forName;
        return forName;
    }

    public final java.nio.charset.Charset b() {
        java.nio.charset.Charset charset = f27398g;
        if (charset != null) {
            return charset;
        }
        java.nio.charset.Charset forName = java.nio.charset.Charset.forName("UTF-32LE");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(forName, "forName(...)");
        f27398g = forName;
        return forName;
    }
}
