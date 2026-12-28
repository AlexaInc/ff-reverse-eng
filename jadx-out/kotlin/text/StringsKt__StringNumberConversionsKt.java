package kotlin.text;

/* JADX INFO: Access modifiers changed from: package-private */
@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public class StringsKt__StringNumberConversionsKt extends kotlin.text.s {
    public static final java.lang.Integer q(java.lang.String str, int i9) {
        boolean z9;
        int i10;
        int i11;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "<this>");
        kotlin.text.CharsKt__CharJVMKt.checkRadix(i9);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i12 = 0;
        char charAt = str.charAt(0);
        int i13 = -2147483647;
        if (kotlin.jvm.internal.Intrinsics.f(charAt, 48) < 0) {
            i10 = 1;
            if (length == 1) {
                return null;
            }
            if (charAt == '+') {
                z9 = false;
            } else {
                if (charAt != '-') {
                    return null;
                }
                i13 = Integer.MIN_VALUE;
                z9 = true;
            }
        } else {
            z9 = false;
            i10 = 0;
        }
        int i14 = -59652323;
        while (i10 < length) {
            int a9 = kotlin.text.CharsKt__CharJVMKt.a(str.charAt(i10), i9);
            if (a9 < 0) {
                return null;
            }
            if ((i12 < i14 && (i14 != -59652323 || i12 < (i14 = i13 / i9))) || (i11 = i12 * i9) < i13 + a9) {
                return null;
            }
            i12 = i11 - a9;
            i10++;
        }
        return z9 ? java.lang.Integer.valueOf(i12) : java.lang.Integer.valueOf(-i12);
    }

    public static java.lang.Long r(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "<this>");
        return s(str, 10);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Long s(java.lang.String r19, int r20) {
        /*
            r0 = r19
            r1 = r20
            java.lang.String r2 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r2)
            kotlin.text.CharsKt__CharJVMKt.checkRadix(r1)
            int r2 = r0.length()
            r3 = 0
            if (r2 != 0) goto L14
            return r3
        L14:
            r4 = 0
            char r5 = r0.charAt(r4)
            r6 = 48
            int r6 = kotlin.jvm.internal.Intrinsics.f(r5, r6)
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r6 >= 0) goto L38
            r6 = 1
            if (r2 != r6) goto L2a
            return r3
        L2a:
            r9 = 43
            if (r5 == r9) goto L37
            r4 = 45
            if (r5 == r4) goto L33
            return r3
        L33:
            r7 = -9223372036854775808
            r4 = 1
            goto L39
        L37:
            r4 = 1
        L38:
            r6 = 0
        L39:
            r9 = -256204778801521550(0xfc71c71c71c71c72, double:-2.772000429909333E291)
            r11 = 0
            r13 = r9
        L41:
            if (r4 >= r2) goto L73
            char r5 = r0.charAt(r4)
            int r5 = kotlin.text.CharsKt__CharJVMKt.a(r5, r1)
            if (r5 >= 0) goto L4e
            return r3
        L4e:
            int r15 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r15 >= 0) goto L5e
            int r15 = (r13 > r9 ? 1 : (r13 == r9 ? 0 : -1))
            if (r15 != 0) goto L62
            long r13 = (long) r1
            long r13 = r7 / r13
            int r15 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r15 >= 0) goto L5e
            return r3
        L5e:
            r15 = r3
            r16 = r4
            goto L63
        L62:
            return r3
        L63:
            long r3 = (long) r1
            long r11 = r11 * r3
            long r3 = (long) r5
            long r17 = r7 + r3
            int r5 = (r11 > r17 ? 1 : (r11 == r17 ? 0 : -1))
            if (r5 >= 0) goto L6e
            return r15
        L6e:
            long r11 = r11 - r3
            int r4 = r16 + 1
            r3 = r15
            goto L41
        L73:
            if (r6 == 0) goto L7a
            java.lang.Long r0 = java.lang.Long.valueOf(r11)
            return r0
        L7a:
            long r0 = -r11
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.text.StringsKt__StringNumberConversionsKt.s(java.lang.String, int):java.lang.Long");
    }

    public static java.lang.Integer toIntOrNull(@org.jetbrains.annotations.NotNull java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "<this>");
        return q(str, 10);
    }
}
