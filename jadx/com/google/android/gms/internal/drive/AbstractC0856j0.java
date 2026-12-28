package com.google.android.gms.internal.drive;

import java.io.IOException;

/* renamed from: com.google.android.gms.internal.drive.j0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC0856j0 implements InterfaceC0878q1 {
    private static boolean zznf;
    protected int zzne = 0;

    public final byte[] e() {
        try {
            byte[] bArr = new byte[c()];
            D0 E5 = D0.E(bArr);
            b(E5);
            E5.U();
            return bArr;
        } catch (IOException e5) {
            String name = getClass().getName();
            StringBuilder sb = new StringBuilder(name.length() + 62 + "byte array".length());
            sb.append("Serializing ");
            sb.append(name);
            sb.append(" to a ");
            sb.append("byte array");
            sb.append(" threw an IOException (should never happen).");
            throw new RuntimeException(sb.toString(), e5);
        }
    }

    abstract int f();

    abstract void g(int i5);
}
