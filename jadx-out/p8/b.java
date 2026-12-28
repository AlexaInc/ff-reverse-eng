package p8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    private static final char[] f30177a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x01ae, code lost:
    
        return r6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int c(byte[] r19, int r20) {
        /*
            Method dump skipped, instructions count: 431
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p8.b.c(byte[], int):int");
    }

    public static final void d(o8.C3068h c3068h, o8.C3065e buffer, int i9, int i10) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(c3068h, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(buffer, "buffer");
        buffer.a1(c3068h.f(), i9, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int e(char c9) {
        if ('0' <= c9 && c9 < ':') {
            return c9 - '0';
        }
        if ('a' <= c9 && c9 < 'g') {
            return c9 - 'W';
        }
        if ('A' <= c9 && c9 < 'G') {
            return c9 - '7';
        }
        throw new java.lang.IllegalArgumentException("Unexpected hex digit: " + c9);
    }

    public static final char[] f() {
        return f30177a;
    }
}
