package com.google.android.gms.internal.play_billing;

/* renamed from: com.google.android.gms.internal.play_billing.r1, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC1572r1 extends com.google.android.gms.internal.play_billing.AbstractC1493b1 {

    /* renamed from: b, reason: collision with root package name */
    private static final java.util.logging.Logger f18648b = java.util.logging.Logger.getLogger(com.google.android.gms.internal.play_billing.AbstractC1572r1.class.getName());

    /* renamed from: c, reason: collision with root package name */
    private static final boolean f18649c = com.google.android.gms.internal.play_billing.AbstractC1601y2.C();

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f18650d = 0;

    /* renamed from: a, reason: collision with root package name */
    com.google.android.gms.internal.play_billing.C1576s1 f18651a;

    /* synthetic */ AbstractC1572r1(com.google.android.gms.internal.play_billing.AbstractC1568q1 abstractC1568q1) {
    }

    static int a(com.google.android.gms.internal.play_billing.InterfaceC1494b2 interfaceC1494b2, com.google.android.gms.internal.play_billing.InterfaceC1544l2 interfaceC1544l2) {
        int c9 = ((com.google.android.gms.internal.play_billing.W0) interfaceC1494b2).c(interfaceC1544l2);
        return c(c9) + c9;
    }

    public static int b(java.lang.String str) {
        int length;
        try {
            length = com.google.android.gms.internal.play_billing.B2.c(str);
        } catch (com.google.android.gms.internal.play_billing.A2 unused) {
            length = str.getBytes(com.google.android.gms.internal.play_billing.L1.f18323a).length;
        }
        return c(length) + length;
    }

    public static int c(int i9) {
        return (352 - (java.lang.Integer.numberOfLeadingZeros(i9) * 9)) >>> 6;
    }

    public static int d(long j9) {
        return (640 - (java.lang.Long.numberOfLeadingZeros(j9) * 9)) >>> 6;
    }

    static int z(int i9, com.google.android.gms.internal.play_billing.InterfaceC1494b2 interfaceC1494b2, com.google.android.gms.internal.play_billing.InterfaceC1544l2 interfaceC1544l2) {
        int c9 = c(i9 << 3);
        return c9 + c9 + ((com.google.android.gms.internal.play_billing.W0) interfaceC1494b2).c(interfaceC1544l2);
    }

    public final void e() {
        if (h() != 0) {
            throw new java.lang.IllegalStateException("Did not write as much data as expected.");
        }
    }

    final void f(java.lang.String str, com.google.android.gms.internal.play_billing.A2 a22) {
        f18648b.logp(java.util.logging.Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (java.lang.Throwable) a22);
        byte[] bytes = str.getBytes(com.google.android.gms.internal.play_billing.L1.f18323a);
        try {
            int length = bytes.length;
            w(length);
            r(bytes, 0, length);
        } catch (java.lang.IndexOutOfBoundsException e9) {
            throw new com.google.android.gms.internal.play_billing.C1563p1(e9);
        }
    }

    public abstract int h();

    public abstract void i(byte b9);

    public abstract void j(int i9, boolean z9);

    public abstract void k(int i9, com.google.android.gms.internal.play_billing.AbstractC1538k1 abstractC1538k1);

    public abstract void l(int i9, int i10);

    public abstract void m(int i9);

    public abstract void n(int i9, long j9);

    public abstract void o(long j9);

    public abstract void p(int i9, int i10);

    public abstract void q(int i9);

    public abstract void r(byte[] bArr, int i9, int i10);

    abstract void s(int i9, com.google.android.gms.internal.play_billing.InterfaceC1494b2 interfaceC1494b2, com.google.android.gms.internal.play_billing.InterfaceC1544l2 interfaceC1544l2);

    public abstract void t(int i9, java.lang.String str);

    public abstract void u(int i9, int i10);

    public abstract void v(int i9, int i10);

    public abstract void w(int i9);

    public abstract void x(int i9, long j9);

    public abstract void y(long j9);
}
