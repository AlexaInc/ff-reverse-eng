package com.appff.haptic.base;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    String f9863a;

    /* renamed from: b, reason: collision with root package name */
    int f9864b;

    /* renamed from: c, reason: collision with root package name */
    int f9865c;

    /* renamed from: d, reason: collision with root package name */
    int f9866d;

    /* renamed from: e, reason: collision with root package name */
    int f9867e;

    /* renamed from: f, reason: collision with root package name */
    public long f9868f;

    /* renamed from: h, reason: collision with root package name */
    int f9870h;

    /* renamed from: g, reason: collision with root package name */
    public boolean f9869g = true;

    /* renamed from: i, reason: collision with root package name */
    public int f9871i = 0;

    public b(String str, int i5, int i6, int i7, int i8) {
        this.f9863a = str;
        this.f9864b = i5;
        this.f9865c = i6;
        this.f9866d = i7;
        this.f9867e = i8;
    }

    public int a() {
        return this.f9870h;
    }

    public String b() {
        return this.f9863a;
    }

    public int c() {
        return this.f9864b;
    }

    public int d() {
        return this.f9865c;
    }

    public int e() {
        return this.f9866d;
    }

    public int f() {
        return this.f9867e;
    }

    public String toString() {
        return "NonFFLooperInfo{mPattern='" + this.f9863a + "', mLooper=" + this.f9864b + ", mInterval=" + this.f9865c + ", mAmplitude=" + this.f9866d + ", mFreq=" + this.f9867e + ", mWhen=" + this.f9868f + ", mValid=" + this.f9869g + ", mPatternLastTime=" + this.f9870h + ", mHasVibNum=" + this.f9871i + '}';
    }

    public void a(int i5) {
        this.f9870h = i5;
    }

    public void b(int i5) {
        this.f9865c = i5;
    }

    public void c(int i5) {
        this.f9866d = i5;
    }

    public void d(int i5) {
        this.f9867e = i5;
    }
}
