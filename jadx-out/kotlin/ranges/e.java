package kotlin.ranges;

/* loaded from: /home/user/ff_apk/classes3.dex */
class e {
    public static final void a(boolean z9, java.lang.Number step) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(step, "step");
        if (z9) {
            return;
        }
        throw new java.lang.IllegalArgumentException("Step must be positive, was: " + step + io.jsonwebtoken.JwtParser.SEPARATOR_CHAR);
    }
}
