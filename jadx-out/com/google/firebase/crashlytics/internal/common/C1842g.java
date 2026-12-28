package com.google.firebase.crashlytics.internal.common;

/* renamed from: com.google.firebase.crashlytics.internal.common.g, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
class C1842g {

    /* renamed from: b, reason: collision with root package name */
    private static final java.lang.String f22065b = com.google.firebase.crashlytics.internal.common.AbstractC1843h.A(java.util.UUID.randomUUID().toString() + java.lang.System.currentTimeMillis());

    /* renamed from: c, reason: collision with root package name */
    private static final java.util.concurrent.atomic.AtomicLong f22066c = new java.util.concurrent.atomic.AtomicLong(0);

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f22067a;

    C1842g() {
        byte[] bArr = new byte[10];
        f(bArr);
        e(bArr);
        d(bArr);
        java.lang.String u9 = com.google.firebase.crashlytics.internal.common.AbstractC1843h.u(bArr);
        java.util.Locale locale = java.util.Locale.US;
        this.f22067a = java.lang.String.format(locale, "%s%s%s%s", u9.substring(0, 12), u9.substring(12, 16), u9.subSequence(16, 20), f22065b.substring(0, 12)).toUpperCase(locale);
    }

    private static byte[] a(long j9) {
        java.nio.ByteBuffer allocate = java.nio.ByteBuffer.allocate(4);
        allocate.putInt((int) j9);
        allocate.order(java.nio.ByteOrder.BIG_ENDIAN);
        allocate.position(0);
        return allocate.array();
    }

    private static byte[] b(long j9) {
        java.nio.ByteBuffer allocate = java.nio.ByteBuffer.allocate(2);
        allocate.putShort((short) j9);
        allocate.order(java.nio.ByteOrder.BIG_ENDIAN);
        allocate.position(0);
        return allocate.array();
    }

    private void d(byte[] bArr) {
        byte[] b9 = b(java.lang.Integer.valueOf(android.os.Process.myPid()).shortValue());
        bArr[8] = b9[0];
        bArr[9] = b9[1];
    }

    private void e(byte[] bArr) {
        byte[] b9 = b(f22066c.incrementAndGet());
        bArr[6] = b9[0];
        bArr[7] = b9[1];
    }

    private void f(byte[] bArr) {
        long time = new java.util.Date().getTime();
        byte[] a9 = a(time / 1000);
        bArr[0] = a9[0];
        bArr[1] = a9[1];
        bArr[2] = a9[2];
        bArr[3] = a9[3];
        byte[] b9 = b(time % 1000);
        bArr[4] = b9[0];
        bArr[5] = b9[1];
    }

    public java.lang.String c() {
        return this.f22067a;
    }

    public java.lang.String toString() {
        return this.f22067a;
    }
}
