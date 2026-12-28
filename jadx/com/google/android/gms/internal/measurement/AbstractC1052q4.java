package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.q4, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC1052q4 implements InterfaceC1108x5 {
    protected int zza = 0;

    protected static void f(Iterable iterable, List list) {
        AbstractC1044p4.j(iterable, list);
    }

    abstract int e(I5 i5);

    public final byte[] g() {
        try {
            int c5 = c();
            byte[] bArr = new byte[c5];
            int i5 = L4.f14319d;
            I4 i42 = new I4(bArr, 0, c5);
            b(i42);
            i42.b();
            return bArr;
        } catch (IOException e5) {
            throw new RuntimeException("Serializing " + getClass().getName() + " to a byte array threw an IOException (should never happen).", e5);
        }
    }
}
