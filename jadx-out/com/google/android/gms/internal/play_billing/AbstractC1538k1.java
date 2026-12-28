package com.google.android.gms.internal.play_billing;

/* renamed from: com.google.android.gms.internal.play_billing.k1, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC1538k1 implements java.io.Serializable, java.lang.Iterable {

    /* renamed from: b, reason: collision with root package name */
    public static final com.google.android.gms.internal.play_billing.AbstractC1538k1 f18597b = new com.google.android.gms.internal.play_billing.C1528i1(com.google.android.gms.internal.play_billing.L1.f18324b);

    /* renamed from: a, reason: collision with root package name */
    private int f18598a = 0;

    static {
        int i9 = com.google.android.gms.internal.play_billing.Y0.f18520a;
    }

    AbstractC1538k1() {
    }

    static int h(int i9, int i10, int i11) {
        int i12 = i10 - i9;
        if ((i9 | i10 | i12 | (i11 - i10)) >= 0) {
            return i12;
        }
        if (i9 < 0) {
            throw new java.lang.IndexOutOfBoundsException("Beginning index: " + i9 + " < 0");
        }
        if (i10 < i9) {
            throw new java.lang.IndexOutOfBoundsException("Beginning index larger than ending index: " + i9 + ", " + i10);
        }
        throw new java.lang.IndexOutOfBoundsException("End index: " + i10 + " >= " + i11);
    }

    public static com.google.android.gms.internal.play_billing.AbstractC1538k1 k(byte[] bArr, int i9, int i10) {
        h(i9, i9 + i10, bArr.length);
        byte[] bArr2 = new byte[i10];
        java.lang.System.arraycopy(bArr, i9, bArr2, 0, i10);
        return new com.google.android.gms.internal.play_billing.C1528i1(bArr2);
    }

    public abstract byte b(int i9);

    abstract byte c(int i9);

    public abstract int d();

    protected abstract int e(int i9, int i10, int i11);

    public abstract boolean equals(java.lang.Object obj);

    public abstract com.google.android.gms.internal.play_billing.AbstractC1538k1 f(int i9, int i10);

    abstract void g(com.google.android.gms.internal.play_billing.AbstractC1493b1 abstractC1493b1);

    public final int hashCode() {
        int i9 = this.f18598a;
        if (i9 == 0) {
            int d9 = d();
            i9 = e(d9, 0, d9);
            if (i9 == 0) {
                i9 = 1;
            }
            this.f18598a = i9;
        }
        return i9;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ java.util.Iterator iterator() {
        return new com.google.android.gms.internal.play_billing.C1503d1(this);
    }

    protected final int j() {
        return this.f18598a;
    }

    public final java.lang.String toString() {
        return java.lang.String.format(java.util.Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", java.lang.Integer.toHexString(java.lang.System.identityHashCode(this)), java.lang.Integer.valueOf(d()), d() <= 50 ? com.google.android.gms.internal.play_billing.AbstractC1564p2.a(this) : com.google.android.gms.internal.play_billing.AbstractC1564p2.a(f(0, 47)).concat("..."));
    }
}
