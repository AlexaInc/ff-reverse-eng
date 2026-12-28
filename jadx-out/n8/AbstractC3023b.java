package n8;

/* renamed from: n8.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class AbstractC3023b {
    public static final boolean a(o8.C3065e c3065e) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(c3065e, "<this>");
        try {
            o8.C3065e c3065e2 = new o8.C3065e();
            c3065e.f(c3065e2, 0L, kotlin.ranges.d.e(c3065e.O(), 64L));
            for (int i9 = 0; i9 < 16; i9++) {
                if (c3065e2.m0()) {
                    return true;
                }
                int L9 = c3065e2.L();
                if (java.lang.Character.isISOControl(L9) && !java.lang.Character.isWhitespace(L9)) {
                    return false;
                }
            }
            return true;
        } catch (java.io.EOFException unused) {
            return false;
        }
    }
}
