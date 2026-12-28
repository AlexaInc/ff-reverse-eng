package com.unity3d.player;

/* loaded from: /home/user/ff_apk/classes3.dex */
abstract class SoftInputProvider {
    public static int a() {
        int nativeGetSoftInputType = nativeGetSoftInputType();
        int[] b9 = G6.t.b(3);
        int length = b9.length;
        int i9 = 0;
        while (true) {
            int i10 = 1;
            if (i9 >= length) {
                return 1;
            }
            int i11 = b9[i9];
            if (i11 == 1) {
                i10 = -1;
            } else if (i11 == 2) {
                i10 = 0;
            } else if (i11 != 3) {
                throw null;
            }
            if (i10 == nativeGetSoftInputType) {
                return i11;
            }
            i9++;
        }
    }

    private static final native int nativeGetSoftInputType();
}
