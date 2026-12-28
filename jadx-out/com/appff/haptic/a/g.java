package com.appff.haptic.a;

/* loaded from: /home/user/ff_apk/classes.dex */
class g extends com.appff.haptic.a.f {
    g(int i9, int i10, int i11, int i12, int i13) {
        super(i9, i10, i11);
        this.f12928a = i9;
        this.f12929b = i10;
        this.f12932e = i11;
        this.f12930c = i12;
        this.f12931d = i13;
    }

    @Override // com.appff.haptic.a.f
    public int[] a() {
        int[] iArr = new int[17];
        java.util.Arrays.fill(iArr, 0);
        iArr[0] = this.f12928a;
        iArr[1] = this.f12929b;
        iArr[2] = this.f12930c;
        iArr[3] = this.f12931d;
        iArr[4] = this.f12932e;
        return iArr;
    }

    @Override // com.appff.haptic.a.f
    public java.lang.String toString() {
        return "PatternHeEventPreBaked{mEventType=" + this.f12928a + ", mRelativeTime=" + this.f12929b + ", mDuration=" + this.f12932e + ", mIntensity=" + this.f12930c + ", mFrequency=" + this.f12931d + '}';
    }
}
