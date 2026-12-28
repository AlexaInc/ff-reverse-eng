package kotlin.text;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class x extends kotlin.text.w {
    public static final java.lang.String P0(java.lang.String str, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "<this>");
        if (i9 >= 0) {
            java.lang.String substring = str.substring(kotlin.ranges.d.d(i9, str.length()));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
            return substring;
        }
        throw new java.lang.IllegalArgumentException(("Requested character count " + i9 + " is less than zero.").toString());
    }

    public static char Q0(java.lang.CharSequence charSequence) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(charSequence, "<this>");
        if (charSequence.length() != 0) {
            return charSequence.charAt(kotlin.text.StringsKt__StringsKt.T(charSequence));
        }
        throw new java.util.NoSuchElementException("Char sequence is empty.");
    }

    public static java.lang.String R0(java.lang.String str, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "<this>");
        if (i9 >= 0) {
            java.lang.String substring = str.substring(0, kotlin.ranges.d.d(i9, str.length()));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
            return substring;
        }
        throw new java.lang.IllegalArgumentException(("Requested character count " + i9 + " is less than zero.").toString());
    }
}
