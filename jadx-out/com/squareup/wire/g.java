package com.squareup.wire;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    private final o8.InterfaceC3066f f22744a;

    public g(o8.InterfaceC3066f interfaceC3066f) {
        this.f22744a = interfaceC3066f;
    }

    static int a(int i9) {
        return (-(i9 & 1)) ^ (i9 >>> 1);
    }

    static long b(long j9) {
        return (-(j9 & 1)) ^ (j9 >>> 1);
    }

    static int c(int i9) {
        return (i9 >> 31) ^ (i9 << 1);
    }

    static long d(long j9) {
        return (j9 >> 63) ^ (j9 << 1);
    }

    public void e(o8.C3068h c3068h) {
        this.f22744a.u1(c3068h);
    }

    public void f(int i9) {
        this.f22744a.l0(i9);
    }

    public void g(long j9) {
        this.f22744a.W(j9);
    }

    void h(int i9) {
        if (i9 >= 0) {
            j(i9);
        } else {
            k(i9);
        }
    }

    public void i(java.lang.String str) {
        this.f22744a.O0(str);
    }

    public void j(int i9) {
        while ((i9 & (-128)) != 0) {
            this.f22744a.n0((i9 & 127) | 128);
            i9 >>>= 7;
        }
        this.f22744a.n0(i9);
    }

    public void k(long j9) {
        while (((-128) & j9) != 0) {
            this.f22744a.n0((((int) j9) & 127) | 128);
            j9 >>>= 7;
        }
        this.f22744a.n0((int) j9);
    }
}
