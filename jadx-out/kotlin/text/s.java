package kotlin.text;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class s extends kotlin.text.r {
    public static java.math.BigInteger m(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "<this>");
        return n(str, 10);
    }

    public static final java.math.BigInteger n(java.lang.String str, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "<this>");
        kotlin.text.CharsKt__CharJVMKt.checkRadix(i9);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        if (length != 1) {
            for (int i10 = str.charAt(0) == '-' ? 1 : 0; i10 < length; i10++) {
                if (kotlin.text.CharsKt__CharJVMKt.a(str.charAt(i10), i9) < 0) {
                    return null;
                }
            }
        } else if (kotlin.text.CharsKt__CharJVMKt.a(str.charAt(0), i9) < 0) {
            return null;
        }
        return new java.math.BigInteger(str, kotlin.text.CharsKt__CharJVMKt.checkRadix(i9));
    }

    public static java.lang.Double o(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            if (kotlin.text.j.f27447b.h(str)) {
                return java.lang.Double.valueOf(java.lang.Double.parseDouble(str));
            }
        } catch (java.lang.NumberFormatException unused) {
        }
        return null;
    }

    public static java.lang.Float p(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            if (kotlin.text.j.f27447b.h(str)) {
                return java.lang.Float.valueOf(java.lang.Float.parseFloat(str));
            }
        } catch (java.lang.NumberFormatException unused) {
        }
        return null;
    }
}
