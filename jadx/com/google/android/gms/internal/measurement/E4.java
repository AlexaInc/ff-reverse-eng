package com.google.android.gms.internal.measurement;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class E4 implements Serializable, Iterable {

    /* renamed from: b, reason: collision with root package name */
    public static final E4 f14257b = new C4(AbstractC0965g5.f14634b);

    /* renamed from: a, reason: collision with root package name */
    private int f14258a = 0;

    static {
        int i5 = AbstractC1067s4.f14882a;
    }

    E4() {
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

    public static E4 k(byte[] bArr, int i5, int i6) {
        h(i5, i5 + i6, bArr.length);
        byte[] bArr2 = new byte[i6];
        System.arraycopy(bArr, i5, bArr2, 0, i6);
        return new C4(bArr2);
    }

    public abstract byte b(int i5);

    abstract byte c(int i5);

    public abstract int d();

    protected abstract int e(int i5, int i6, int i7);

    public abstract boolean equals(Object obj);

    public abstract E4 f(int i5, int i6);

    abstract void g(AbstractC1091v4 abstractC1091v4);

    public final int hashCode() {
        int i5 = this.f14258a;
        if (i5 == 0) {
            int d5 = d();
            i5 = e(d5, 0, d5);
            if (i5 == 0) {
                i5 = 1;
            }
            this.f14258a = i5;
        }
        return i5;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new C1099w4(this);
    }

    protected final int j() {
        return this.f14258a;
    }

    public final String toString() {
        return String.format(Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(d()), d() <= 50 ? M5.a(this) : M5.a(f(0, 47)).concat("..."));
    }
}
