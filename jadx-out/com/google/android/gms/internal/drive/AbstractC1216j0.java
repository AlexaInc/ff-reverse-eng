package com.google.android.gms.internal.drive;

/* renamed from: com.google.android.gms.internal.drive.j0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC1216j0 implements com.google.android.gms.internal.drive.InterfaceC1238q1 {
    private static boolean zznf;
    protected int zzne = 0;

    public final byte[] e() {
        try {
            byte[] bArr = new byte[c()];
            com.google.android.gms.internal.drive.D0 E9 = com.google.android.gms.internal.drive.D0.E(bArr);
            b(E9);
            E9.U();
            return bArr;
        } catch (java.io.IOException e9) {
            java.lang.String name = getClass().getName();
            java.lang.StringBuilder sb = new java.lang.StringBuilder(name.length() + 62 + "byte array".length());
            sb.append("Serializing ");
            sb.append(name);
            sb.append(" to a ");
            sb.append("byte array");
            sb.append(" threw an IOException (should never happen).");
            throw new java.lang.RuntimeException(sb.toString(), e9);
        }
    }

    abstract int f();

    abstract void g(int i9);
}
