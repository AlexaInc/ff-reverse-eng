package p8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class e {
    public static final int a(int[] iArr, int i9, int i10, int i11) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iArr, "<this>");
        int i12 = i11 - 1;
        while (i10 <= i12) {
            int i13 = (i10 + i12) >>> 1;
            int i14 = iArr[i13];
            if (i14 < i9) {
                i10 = i13 + 1;
            } else {
                if (i14 <= i9) {
                    return i13;
                }
                i12 = i13 - 1;
            }
        }
        return (-i10) - 1;
    }

    public static final int b(o8.W w9, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(w9, "<this>");
        int a9 = a(w9.K(), i9 + 1, 0, w9.L().length);
        return a9 >= 0 ? a9 : ~a9;
    }
}
