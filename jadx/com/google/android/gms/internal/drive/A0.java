package com.google.android.gms.internal.drive;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class A0 {

    /* renamed from: a, reason: collision with root package name */
    private int f13718a;

    /* renamed from: b, reason: collision with root package name */
    private int f13719b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f13720c;

    private A0() {
        this.f13718a = 100;
        this.f13719b = Integer.MAX_VALUE;
        this.f13720c = false;
    }

    static A0 a(byte[] bArr, int i5, int i6, boolean z5) {
        C0 c02 = new C0(bArr, 0, i6, false);
        try {
            c02.c(i6);
            return c02;
        } catch (W0 e5) {
            throw new IllegalArgumentException(e5);
        }
    }

    public abstract int b();

    public abstract int c(int i5);
}
