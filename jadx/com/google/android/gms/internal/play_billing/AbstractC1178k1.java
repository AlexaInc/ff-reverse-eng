package com.google.android.gms.internal.play_billing;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* renamed from: com.google.android.gms.internal.play_billing.k1, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC1178k1 implements Serializable, Iterable {

    /* renamed from: b, reason: collision with root package name */
    public static final AbstractC1178k1 f15514b = new C1168i1(L1.f15241b);

    /* renamed from: a, reason: collision with root package name */
    private int f15515a = 0;

    static {
        int i5 = Y0.f15437a;
    }

    AbstractC1178k1() {
    }

    static int h(int i5, int i6, int i7) {
        int i8 = i6 - i5;
        if ((i5 | i6 | i8 | (i7 - i6)) >= 0) {
            return i8;
        }
        if (i5 < 0) {
            throw new IndexOutOfBoundsException("Beginning index: " + i5 + " < 0");
        }
        if (i6 < i5) {
            throw new IndexOutOfBoundsException("Beginning index larger than ending index: " + i5 + ", " + i6);
        }
        throw new IndexOutOfBoundsException("End index: " + i6 + " >= " + i7);
    }

    public static AbstractC1178k1 k(byte[] bArr, int i5, int i6) {
        h(i5, i5 + i6, bArr.length);
        byte[] bArr2 = new byte[i6];
        System.arraycopy(bArr, i5, bArr2, 0, i6);
        return new C1168i1(bArr2);
    }

    public abstract byte b(int i5);

    abstract byte c(int i5);

    public abstract int d();

    protected abstract int e(int i5, int i6, int i7);

    public abstract boolean equals(Object obj);

    public abstract AbstractC1178k1 f(int i5, int i6);

    abstract void g(AbstractC1133b1 abstractC1133b1);

    public final int hashCode() {
        int i5 = this.f15515a;
        if (i5 == 0) {
            int d5 = d();
            i5 = e(d5, 0, d5);
            if (i5 == 0) {
                i5 = 1;
            }
            this.f15515a = i5;
        }
        return i5;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new C1143d1(this);
    }

    protected final int j() {
        return this.f15515a;
    }

    public final String toString() {
        return String.format(Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(d()), d() <= 50 ? AbstractC1204p2.a(this) : AbstractC1204p2.a(f(0, 47)).concat("..."));
    }
}
