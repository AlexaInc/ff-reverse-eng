package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class L4 extends com.google.android.gms.internal.measurement.AbstractC1451v4 {

    /* renamed from: b, reason: collision with root package name */
    private static final java.util.logging.Logger f17400b = java.util.logging.Logger.getLogger(com.google.android.gms.internal.measurement.L4.class.getName());

    /* renamed from: c, reason: collision with root package name */
    private static final boolean f17401c = com.google.android.gms.internal.measurement.V5.C();

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f17402d = 0;

    /* renamed from: a, reason: collision with root package name */
    com.google.android.gms.internal.measurement.M4 f17403a;

    /* synthetic */ L4(com.google.android.gms.internal.measurement.K4 k42) {
    }

    public static int a(long j9) {
        return (640 - (java.lang.Long.numberOfLeadingZeros(j9) * 9)) >>> 6;
    }

    static int w(int i9, com.google.android.gms.internal.measurement.InterfaceC1468x5 interfaceC1468x5, com.google.android.gms.internal.measurement.I5 i52) {
        int z9 = z(i9 << 3);
        return z9 + z9 + ((com.google.android.gms.internal.measurement.AbstractC1412q4) interfaceC1468x5).e(i52);
    }

    static int x(com.google.android.gms.internal.measurement.InterfaceC1468x5 interfaceC1468x5, com.google.android.gms.internal.measurement.I5 i52) {
        int e9 = ((com.google.android.gms.internal.measurement.AbstractC1412q4) interfaceC1468x5).e(i52);
        return z(e9) + e9;
    }

    public static int y(java.lang.String str) {
        int length;
        try {
            length = com.google.android.gms.internal.measurement.Y5.c(str);
        } catch (com.google.android.gms.internal.measurement.X5 unused) {
            length = str.getBytes(com.google.android.gms.internal.measurement.AbstractC1325g5.f17716a).length;
        }
        return z(length) + length;
    }

    public static int z(int i9) {
        return (352 - (java.lang.Integer.numberOfLeadingZeros(i9) * 9)) >>> 6;
    }

    public final void b() {
        if (e() != 0) {
            throw new java.lang.IllegalStateException("Did not write as much data as expected.");
        }
    }

    final void c(java.lang.String str, com.google.android.gms.internal.measurement.X5 x52) {
        f17400b.logp(java.util.logging.Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (java.lang.Throwable) x52);
        byte[] bytes = str.getBytes(com.google.android.gms.internal.measurement.AbstractC1325g5.f17716a);
        try {
            int length = bytes.length;
            t(length);
            o(bytes, 0, length);
        } catch (java.lang.IndexOutOfBoundsException e9) {
            throw new com.google.android.gms.internal.measurement.J4(e9);
        }
    }

    public abstract int e();

    public abstract void f(byte b9);

    public abstract void g(int i9, boolean z9);

    public abstract void h(int i9, com.google.android.gms.internal.measurement.E4 e42);

    public abstract void i(int i9, int i10);

    public abstract void j(int i9);

    public abstract void k(int i9, long j9);

    public abstract void l(long j9);

    public abstract void m(int i9, int i10);

    public abstract void n(int i9);

    public abstract void o(byte[] bArr, int i9, int i10);

    abstract void p(int i9, com.google.android.gms.internal.measurement.InterfaceC1468x5 interfaceC1468x5, com.google.android.gms.internal.measurement.I5 i52);

    public abstract void q(int i9, java.lang.String str);

    public abstract void r(int i9, int i10);

    public abstract void s(int i9, int i10);

    public abstract void t(int i9);

    public abstract void u(int i9, long j9);

    public abstract void v(long j9);
}
