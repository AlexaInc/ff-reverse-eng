package com.google.android.gms.internal.measurement;

import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class L4 extends AbstractC1091v4 {

    /* renamed from: b, reason: collision with root package name */
    private static final Logger f14317b = Logger.getLogger(L4.class.getName());

    /* renamed from: c, reason: collision with root package name */
    private static final boolean f14318c = V5.C();

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f14319d = 0;

    /* renamed from: a, reason: collision with root package name */
    M4 f14320a;

    /* synthetic */ L4(K4 k42) {
    }

    public static int a(long j5) {
        return (640 - (Long.numberOfLeadingZeros(j5) * 9)) >>> 6;
    }

    static int w(int i5, InterfaceC1108x5 interfaceC1108x5, I5 i52) {
        int z5 = z(i5 << 3);
        return z5 + z5 + ((AbstractC1052q4) interfaceC1108x5).e(i52);
    }

    static int x(InterfaceC1108x5 interfaceC1108x5, I5 i5) {
        int e5 = ((AbstractC1052q4) interfaceC1108x5).e(i5);
        return z(e5) + e5;
    }

    public static int y(String str) {
        int length;
        try {
            length = Y5.c(str);
        } catch (X5 unused) {
            length = str.getBytes(AbstractC0965g5.f14633a).length;
        }
        return z(length) + length;
    }

    public static int z(int i5) {
        return (352 - (Integer.numberOfLeadingZeros(i5) * 9)) >>> 6;
    }

    public final void b() {
        if (e() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    final void c(String str, X5 x5) {
        f14317b.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) x5);
        byte[] bytes = str.getBytes(AbstractC0965g5.f14633a);
        try {
            int length = bytes.length;
            t(length);
            o(bytes, 0, length);
        } catch (IndexOutOfBoundsException e5) {
            throw new J4(e5);
        }
    }

    public abstract int e();

    public abstract void f(byte b5);

    public abstract void g(int i5, boolean z5);

    public abstract void h(int i5, E4 e42);

    public abstract void i(int i5, int i6);

    public abstract void j(int i5);

    public abstract void k(int i5, long j5);

    public abstract void l(long j5);

    public abstract void m(int i5, int i6);

    public abstract void n(int i5);

    public abstract void o(byte[] bArr, int i5, int i6);

    abstract void p(int i5, InterfaceC1108x5 interfaceC1108x5, I5 i52);

    public abstract void q(int i5, String str);

    public abstract void r(int i5, int i6);

    public abstract void s(int i5, int i6);

    public abstract void t(int i5);

    public abstract void u(int i5, long j5);

    public abstract void v(long j5);
}
