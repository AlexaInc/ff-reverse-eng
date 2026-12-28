package com.google.android.gms.internal.drive;

import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Comparator;
import java.util.Iterator;

/* renamed from: com.google.android.gms.internal.drive.p0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC0874p0 implements Serializable, Iterable {

    /* renamed from: b, reason: collision with root package name */
    public static final AbstractC0874p0 f14029b = new C0900y0(U0.f13913c);

    /* renamed from: c, reason: collision with root package name */
    private static final InterfaceC0891v0 f14030c;

    /* renamed from: d, reason: collision with root package name */
    private static final Comparator f14031d;

    /* renamed from: a, reason: collision with root package name */
    private int f14032a = 0;

    static {
        C0877q0 c0877q0 = null;
        f14030c = AbstractC0868n0.a() ? new C0903z0(c0877q0) : new C0885t0(c0877q0);
        f14031d = new C0879r0();
    }

    AbstractC0874p0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int b(byte b5) {
        return b5 & 255;
    }

    static int h(int i5, int i6, int i7) {
        int i8 = i6 - i5;
        if ((i5 | i6 | i8 | (i7 - i6)) >= 0) {
            return i8;
        }
        if (i5 < 0) {
            StringBuilder sb = new StringBuilder(32);
            sb.append("Beginning index: ");
            sb.append(i5);
            sb.append(" < 0");
            throw new IndexOutOfBoundsException(sb.toString());
        }
        if (i6 < i5) {
            StringBuilder sb2 = new StringBuilder(66);
            sb2.append("Beginning index larger than ending index: ");
            sb2.append(i5);
            sb2.append(", ");
            sb2.append(i6);
            throw new IndexOutOfBoundsException(sb2.toString());
        }
        StringBuilder sb3 = new StringBuilder(37);
        sb3.append("End index: ");
        sb3.append(i6);
        sb3.append(" >= ");
        sb3.append(i7);
        throw new IndexOutOfBoundsException(sb3.toString());
    }

    public static AbstractC0874p0 m(String str) {
        return new C0900y0(str.getBytes(U0.f13911a));
    }

    protected abstract int c(int i5, int i6, int i7);

    public abstract AbstractC0874p0 d(int i5, int i6);

    protected abstract String e(Charset charset);

    public abstract boolean equals(Object obj);

    abstract void f(AbstractC0871o0 abstractC0871o0);

    public final int hashCode() {
        int i5 = this.f14032a;
        if (i5 == 0) {
            int size = size();
            i5 = c(size, 0, size);
            if (i5 == 0) {
                i5 = 1;
            }
            this.f14032a = i5;
        }
        return i5;
    }

    @Override // java.lang.Iterable
    public /* synthetic */ Iterator iterator() {
        return new C0877q0(this);
    }

    public final String j() {
        return size() == 0 ? "" : e(U0.f13911a);
    }

    public abstract boolean k();

    protected final int l() {
        return this.f14032a;
    }

    public abstract byte n(int i5);

    abstract byte p(int i5);

    public abstract int size();

    public final String toString() {
        return String.format("<ByteString@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()));
    }
}
