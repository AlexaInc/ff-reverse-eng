package com.appff.haptic.a;

import java.util.Arrays;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class g extends f {
    g(int i5, int i6, int i7, int i8, int i9) {
        super(i5, i6, i7);
        this.f9845a = i5;
        this.f9846b = i6;
        this.f9849e = i7;
        this.f9847c = i8;
        this.f9848d = i9;
    }

    @Override // com.appff.haptic.a.f
    public int[] a() {
        int[] iArr = new int[17];
        Arrays.fill(iArr, 0);
        iArr[0] = this.f9845a;
        iArr[1] = this.f9846b;
        iArr[2] = this.f9847c;
        iArr[3] = this.f9848d;
        iArr[4] = this.f9849e;
        return iArr;
    }

    @Override // com.appff.haptic.a.f
    public String toString() {
        return "PatternHeEventPreBaked{mEventType=" + this.f9845a + ", mRelativeTime=" + this.f9846b + ", mDuration=" + this.f9849e + ", mIntensity=" + this.f9847c + ", mFrequency=" + this.f9848d + '}';
    }
}
