package com.google.android.gms.internal.drive;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class A0 {

    /* renamed from: a, reason: collision with root package name */
    private int f16801a;

    /* renamed from: b, reason: collision with root package name */
    private int f16802b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f16803c;

    private A0() {
        this.f16801a = 100;
        this.f16802b = com.google.protobuf.Reader.READ_DONE;
        this.f16803c = false;
    }

    static com.google.android.gms.internal.drive.A0 a(byte[] bArr, int i9, int i10, boolean z9) {
        com.google.android.gms.internal.drive.C0 c02 = new com.google.android.gms.internal.drive.C0(bArr, 0, i10, false);
        try {
            c02.c(i10);
            return c02;
        } catch (com.google.android.gms.internal.drive.W0 e9) {
            throw new java.lang.IllegalArgumentException(e9);
        }
    }

    public abstract int b();

    public abstract int c(int i9);
}
