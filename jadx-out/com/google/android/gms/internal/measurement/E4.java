package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class E4 implements java.io.Serializable, java.lang.Iterable {

    /* renamed from: b, reason: collision with root package name */
    public static final com.google.android.gms.internal.measurement.E4 f17340b = new com.google.android.gms.internal.measurement.C4(com.google.android.gms.internal.measurement.AbstractC1325g5.f17717b);

    /* renamed from: a, reason: collision with root package name */
    private int f17341a = 0;

    static {
        int i9 = com.google.android.gms.internal.measurement.AbstractC1427s4.f17965a;
    }

    E4() {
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

    public static com.google.android.gms.internal.measurement.E4 k(byte[] bArr, int i9, int i10) {
        h(i9, i9 + i10, bArr.length);
        byte[] bArr2 = new byte[i10];
        java.lang.System.arraycopy(bArr, i9, bArr2, 0, i10);
        return new com.google.android.gms.internal.measurement.C4(bArr2);
    }

    public abstract byte b(int i9);

    abstract byte c(int i9);

    public abstract int d();

    protected abstract int e(int i9, int i10, int i11);

    public abstract boolean equals(java.lang.Object obj);

    public abstract com.google.android.gms.internal.measurement.E4 f(int i9, int i10);

    abstract void g(com.google.android.gms.internal.measurement.AbstractC1451v4 abstractC1451v4);

    public final int hashCode() {
        int i9 = this.f17341a;
        if (i9 == 0) {
            int d9 = d();
            i9 = e(d9, 0, d9);
            if (i9 == 0) {
                i9 = 1;
            }
            this.f17341a = i9;
        }
        return i9;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ java.util.Iterator iterator() {
        return new com.google.android.gms.internal.measurement.C1459w4(this);
    }

    protected final int j() {
        return this.f17341a;
    }

    public final java.lang.String toString() {
        return java.lang.String.format(java.util.Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", java.lang.Integer.toHexString(java.lang.System.identityHashCode(this)), java.lang.Integer.valueOf(d()), d() <= 50 ? com.google.android.gms.internal.measurement.M5.a(this) : com.google.android.gms.internal.measurement.M5.a(f(0, 47)).concat("..."));
    }
}
