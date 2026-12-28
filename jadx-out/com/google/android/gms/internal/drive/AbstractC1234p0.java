package com.google.android.gms.internal.drive;

/* renamed from: com.google.android.gms.internal.drive.p0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC1234p0 implements java.io.Serializable, java.lang.Iterable {

    /* renamed from: b, reason: collision with root package name */
    public static final com.google.android.gms.internal.drive.AbstractC1234p0 f17112b = new com.google.android.gms.internal.drive.C1260y0(com.google.android.gms.internal.drive.U0.f16996c);

    /* renamed from: c, reason: collision with root package name */
    private static final com.google.android.gms.internal.drive.InterfaceC1251v0 f17113c;

    /* renamed from: d, reason: collision with root package name */
    private static final java.util.Comparator f17114d;

    /* renamed from: a, reason: collision with root package name */
    private int f17115a = 0;

    static {
        com.google.android.gms.internal.drive.C1237q0 c1237q0 = null;
        f17113c = com.google.android.gms.internal.drive.AbstractC1228n0.a() ? new com.google.android.gms.internal.drive.C1263z0(c1237q0) : new com.google.android.gms.internal.drive.C1245t0(c1237q0);
        f17114d = new com.google.android.gms.internal.drive.C1239r0();
    }

    AbstractC1234p0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int b(byte b9) {
        return b9 & 255;
    }

    static int h(int i9, int i10, int i11) {
        int i12 = i10 - i9;
        if ((i9 | i10 | i12 | (i11 - i10)) >= 0) {
            return i12;
        }
        if (i9 < 0) {
            java.lang.StringBuilder sb = new java.lang.StringBuilder(32);
            sb.append("Beginning index: ");
            sb.append(i9);
            sb.append(" < 0");
            throw new java.lang.IndexOutOfBoundsException(sb.toString());
        }
        if (i10 < i9) {
            java.lang.StringBuilder sb2 = new java.lang.StringBuilder(66);
            sb2.append("Beginning index larger than ending index: ");
            sb2.append(i9);
            sb2.append(", ");
            sb2.append(i10);
            throw new java.lang.IndexOutOfBoundsException(sb2.toString());
        }
        java.lang.StringBuilder sb3 = new java.lang.StringBuilder(37);
        sb3.append("End index: ");
        sb3.append(i10);
        sb3.append(" >= ");
        sb3.append(i11);
        throw new java.lang.IndexOutOfBoundsException(sb3.toString());
    }

    public static com.google.android.gms.internal.drive.AbstractC1234p0 m(java.lang.String str) {
        return new com.google.android.gms.internal.drive.C1260y0(str.getBytes(com.google.android.gms.internal.drive.U0.f16994a));
    }

    protected abstract int c(int i9, int i10, int i11);

    public abstract com.google.android.gms.internal.drive.AbstractC1234p0 d(int i9, int i10);

    protected abstract java.lang.String e(java.nio.charset.Charset charset);

    public abstract boolean equals(java.lang.Object obj);

    abstract void f(com.google.android.gms.internal.drive.AbstractC1231o0 abstractC1231o0);

    public final int hashCode() {
        int i9 = this.f17115a;
        if (i9 == 0) {
            int size = size();
            i9 = c(size, 0, size);
            if (i9 == 0) {
                i9 = 1;
            }
            this.f17115a = i9;
        }
        return i9;
    }

    @Override // java.lang.Iterable
    public /* synthetic */ java.util.Iterator iterator() {
        return new com.google.android.gms.internal.drive.C1237q0(this);
    }

    public final java.lang.String j() {
        return size() == 0 ? "" : e(com.google.android.gms.internal.drive.U0.f16994a);
    }

    public abstract boolean k();

    protected final int l() {
        return this.f17115a;
    }

    public abstract byte n(int i9);

    abstract byte p(int i9);

    public abstract int size();

    public final java.lang.String toString() {
        return java.lang.String.format("<ByteString@%s size=%d>", java.lang.Integer.toHexString(java.lang.System.identityHashCode(this)), java.lang.Integer.valueOf(size()));
    }
}
