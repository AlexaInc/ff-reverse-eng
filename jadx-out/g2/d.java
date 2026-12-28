package g2;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    private final g2.e f24061a;

    public d(g2.e tokenSource) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(tokenSource, "tokenSource");
        this.f24061a = tokenSource;
    }

    public final boolean a() {
        return this.f24061a.d();
    }

    public java.lang.String toString() {
        G7.G g9 = G7.G.f1234a;
        java.lang.String format = java.lang.String.format(java.util.Locale.US, "%s@%s[cancellationRequested=%s]", java.util.Arrays.copyOf(new java.lang.Object[]{g2.d.class.getName(), java.lang.Integer.toHexString(hashCode()), java.lang.Boolean.toString(this.f24061a.d())}, 3));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(format, "java.lang.String.format(locale, format, *args)");
        return format;
    }
}
