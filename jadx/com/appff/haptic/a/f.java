package com.appff.haptic.a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class f {

    /* renamed from: a, reason: collision with root package name */
    int f9845a;

    /* renamed from: b, reason: collision with root package name */
    int f9846b;

    /* renamed from: c, reason: collision with root package name */
    int f9847c;

    /* renamed from: d, reason: collision with root package name */
    int f9848d;

    /* renamed from: e, reason: collision with root package name */
    int f9849e;

    public f(int i5, int i6, int i7) {
        this.f9845a = i5;
        this.f9846b = i6;
        this.f9849e = i7;
    }

    abstract int[] a();

    public String toString() {
        return "PatternHeEventBase{mEventType=" + this.f9845a + ", mRelativeTime=" + this.f9846b + ", mDuration=" + this.f9849e + '}';
    }
}
