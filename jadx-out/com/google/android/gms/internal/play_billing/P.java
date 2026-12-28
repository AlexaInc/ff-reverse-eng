package com.google.android.gms.internal.play_billing;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class P {
    static java.lang.Object[] a(java.lang.Object[] objArr, int i9) {
        for (int i10 = 0; i10 < i9; i10++) {
            if (objArr[i10] == null) {
                throw new java.lang.NullPointerException("at index " + i10);
            }
        }
        return objArr;
    }
}
