package com.appff.haptic.a;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class f {

    /* renamed from: a, reason: collision with root package name */
    int f12928a;

    /* renamed from: b, reason: collision with root package name */
    int f12929b;

    /* renamed from: c, reason: collision with root package name */
    int f12930c;

    /* renamed from: d, reason: collision with root package name */
    int f12931d;

    /* renamed from: e, reason: collision with root package name */
    int f12932e;

    public f(int i9, int i10, int i11) {
        this.f12928a = i9;
        this.f12929b = i10;
        this.f12932e = i11;
    }

    abstract int[] a();

    public java.lang.String toString() {
        return "PatternHeEventBase{mEventType=" + this.f12928a + ", mRelativeTime=" + this.f12929b + ", mDuration=" + this.f12932e + '}';
    }
}
