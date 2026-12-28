package com.appff.haptic.base;

/* loaded from: /home/user/ff_apk/classes.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    java.lang.String f12946a;

    /* renamed from: b, reason: collision with root package name */
    int f12947b;

    /* renamed from: c, reason: collision with root package name */
    int f12948c;

    /* renamed from: d, reason: collision with root package name */
    int f12949d;

    /* renamed from: e, reason: collision with root package name */
    int f12950e;

    /* renamed from: f, reason: collision with root package name */
    public long f12951f;

    /* renamed from: h, reason: collision with root package name */
    int f12953h;

    /* renamed from: g, reason: collision with root package name */
    public boolean f12952g = true;

    /* renamed from: i, reason: collision with root package name */
    public int f12954i = 0;

    public b(java.lang.String str, int i9, int i10, int i11, int i12) {
        this.f12946a = str;
        this.f12947b = i9;
        this.f12948c = i10;
        this.f12949d = i11;
        this.f12950e = i12;
    }

    public int a() {
        return this.f12953h;
    }

    public java.lang.String b() {
        return this.f12946a;
    }

    public int c() {
        return this.f12947b;
    }

    public int d() {
        return this.f12948c;
    }

    public int e() {
        return this.f12949d;
    }

    public int f() {
        return this.f12950e;
    }

    public java.lang.String toString() {
        return "NonFFLooperInfo{mPattern='" + this.f12946a + "', mLooper=" + this.f12947b + ", mInterval=" + this.f12948c + ", mAmplitude=" + this.f12949d + ", mFreq=" + this.f12950e + ", mWhen=" + this.f12951f + ", mValid=" + this.f12952g + ", mPatternLastTime=" + this.f12953h + ", mHasVibNum=" + this.f12954i + '}';
    }

    public void a(int i9) {
        this.f12953h = i9;
    }

    public void b(int i9) {
        this.f12948c = i9;
    }

    public void c(int i9) {
        this.f12949d = i9;
    }

    public void d(int i9) {
        this.f12950e = i9;
    }
}
