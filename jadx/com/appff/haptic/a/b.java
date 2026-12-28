package com.appff.haptic.a;

import java.util.Arrays;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class b extends c {

    /* renamed from: a, reason: collision with root package name */
    int f9828a;

    /* renamed from: b, reason: collision with root package name */
    h[] f9829b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ a f9830c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    b(a aVar) {
        super(aVar);
        this.f9830c = aVar;
    }

    @Override // com.appff.haptic.a.c
    int[] a() {
        int i5 = 8;
        int[] iArr = new int[(this.f9828a * 3) + 8];
        Arrays.fill(iArr, 0);
        iArr[0] = this.f9831d;
        int i6 = this.f9828a;
        iArr[1] = (i6 * 3) + 6;
        iArr[2] = this.f9833f;
        iArr[3] = this.f9834g;
        iArr[4] = this.f9835h;
        iArr[5] = this.f9836i;
        iArr[6] = this.f9837j;
        iArr[7] = i6;
        for (int i7 = 0; i7 < this.f9828a; i7++) {
            h hVar = this.f9829b[i7];
            iArr[i5] = hVar.f9850a;
            iArr[i5 + 1] = hVar.f9851b;
            iArr[i5 + 2] = hVar.f9852c;
            i5 += 3;
        }
        return iArr;
    }

    @Override // com.appff.haptic.a.c
    public String toString() {
        return "Continuous{mPointNum=" + this.f9828a + ", mPoint=" + Arrays.toString(this.f9829b) + '}';
    }
}
