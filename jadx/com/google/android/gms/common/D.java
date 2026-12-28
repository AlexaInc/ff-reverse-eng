package com.google.android.gms.common;

import android.os.RemoteException;
import android.util.Log;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class D extends z3.K {

    /* renamed from: g, reason: collision with root package name */
    private final int f12644g;

    protected D(byte[] bArr) {
        AbstractC2546k.a(bArr.length == 25);
        this.f12644g = Arrays.hashCode(bArr);
    }

    protected static byte[] M1(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e5) {
            throw new AssertionError(e5);
        }
    }

    @Override // z3.L
    public final int b() {
        return this.f12644g;
    }

    @Override // z3.L
    public final P3.a c() {
        return P3.b.M1(k());
    }

    public final boolean equals(Object obj) {
        P3.a c5;
        if (!(obj instanceof z3.L)) {
            return false;
        }
        try {
            z3.L l5 = (z3.L) obj;
            if (l5.b() == this.f12644g && (c5 = l5.c()) != null) {
                return Arrays.equals(k(), (byte[]) P3.b.k(c5));
            }
            return false;
        } catch (RemoteException e5) {
            Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e5);
            return false;
        }
    }

    public final int hashCode() {
        return this.f12644g;
    }

    abstract byte[] k();
}
