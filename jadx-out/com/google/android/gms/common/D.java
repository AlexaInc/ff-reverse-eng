package com.google.android.gms.common;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class D extends z3.K {

    /* renamed from: g, reason: collision with root package name */
    private final int f15727g;

    protected D(byte[] bArr) {
        z3.AbstractC3519k.a(bArr.length == 25);
        this.f15727g = java.util.Arrays.hashCode(bArr);
    }

    protected static byte[] M1(java.lang.String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (java.io.UnsupportedEncodingException e9) {
            throw new java.lang.AssertionError(e9);
        }
    }

    @Override // z3.L
    public final int b() {
        return this.f15727g;
    }

    @Override // z3.L
    public final P3.a c() {
        return P3.b.M1(k());
    }

    public final boolean equals(java.lang.Object obj) {
        P3.a c9;
        if (!(obj instanceof z3.L)) {
            return false;
        }
        try {
            z3.L l9 = (z3.L) obj;
            if (l9.b() == this.f15727g && (c9 = l9.c()) != null) {
                return java.util.Arrays.equals(k(), (byte[]) P3.b.k(c9));
            }
            return false;
        } catch (android.os.RemoteException e9) {
            android.util.Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e9);
            return false;
        }
    }

    public final int hashCode() {
        return this.f15727g;
    }

    abstract byte[] k();
}
