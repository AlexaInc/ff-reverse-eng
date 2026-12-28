package com.google.android.gms.internal.play_billing;

import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: com.google.android.gms.internal.play_billing.r1, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC1212r1 extends AbstractC1133b1 {

    /* renamed from: b, reason: collision with root package name */
    private static final Logger f15565b = Logger.getLogger(AbstractC1212r1.class.getName());

    /* renamed from: c, reason: collision with root package name */
    private static final boolean f15566c = AbstractC1241y2.C();

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f15567d = 0;

    /* renamed from: a, reason: collision with root package name */
    C1216s1 f15568a;

    /* synthetic */ AbstractC1212r1(AbstractC1208q1 abstractC1208q1) {
    }

    static int a(InterfaceC1134b2 interfaceC1134b2, InterfaceC1184l2 interfaceC1184l2) {
        int c5 = ((W0) interfaceC1134b2).c(interfaceC1184l2);
        return c(c5) + c5;
    }

    public static int b(String str) {
        int length;
        try {
            length = B2.c(str);
        } catch (A2 unused) {
            length = str.getBytes(L1.f15240a).length;
        }
        return c(length) + length;
    }

    public static int c(int i5) {
        return (352 - (Integer.numberOfLeadingZeros(i5) * 9)) >>> 6;
    }

    public static int d(long j5) {
        return (640 - (Long.numberOfLeadingZeros(j5) * 9)) >>> 6;
    }

    static int z(int i5, InterfaceC1134b2 interfaceC1134b2, InterfaceC1184l2 interfaceC1184l2) {
        int c5 = c(i5 << 3);
        return c5 + c5 + ((W0) interfaceC1134b2).c(interfaceC1184l2);
    }

    public final void e() {
        if (h() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    final void f(String str, A2 a22) {
        f15565b.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) a22);
        byte[] bytes = str.getBytes(L1.f15240a);
        try {
            int length = bytes.length;
            w(length);
            r(bytes, 0, length);
        } catch (IndexOutOfBoundsException e5) {
            throw new C1203p1(e5);
        }
    }

    public abstract int h();

    public abstract void i(byte b5);

    public abstract void j(int i5, boolean z5);

    public abstract void k(int i5, AbstractC1178k1 abstractC1178k1);

    public abstract void l(int i5, int i6);

    public abstract void m(int i5);

    public abstract void n(int i5, long j5);

    public abstract void o(long j5);

    public abstract void p(int i5, int i6);

    public abstract void q(int i5);

    public abstract void r(byte[] bArr, int i5, int i6);

    abstract void s(int i5, InterfaceC1134b2 interfaceC1134b2, InterfaceC1184l2 interfaceC1184l2);

    public abstract void t(int i5, String str);

    public abstract void u(int i5, int i6);

    public abstract void v(int i5, int i6);

    public abstract void w(int i5);

    public abstract void x(int i5, long j5);

    public abstract void y(long j5);
}
