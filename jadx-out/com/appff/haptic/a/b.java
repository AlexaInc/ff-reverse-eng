package com.appff.haptic.a;

/* loaded from: /home/user/ff_apk/classes.dex */
class b extends com.appff.haptic.a.c {

    /* renamed from: a, reason: collision with root package name */
    int f12911a;

    /* renamed from: b, reason: collision with root package name */
    com.appff.haptic.a.h[] f12912b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ com.appff.haptic.a.a f12913c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    b(com.appff.haptic.a.a aVar) {
        super(aVar);
        this.f12913c = aVar;
    }

    @Override // com.appff.haptic.a.c
    int[] a() {
        int i9 = 8;
        int[] iArr = new int[(this.f12911a * 3) + 8];
        java.util.Arrays.fill(iArr, 0);
        iArr[0] = this.f12914d;
        int i10 = this.f12911a;
        iArr[1] = (i10 * 3) + 6;
        iArr[2] = this.f12916f;
        iArr[3] = this.f12917g;
        iArr[4] = this.f12918h;
        iArr[5] = this.f12919i;
        iArr[6] = this.f12920j;
        iArr[7] = i10;
        for (int i11 = 0; i11 < this.f12911a; i11++) {
            com.appff.haptic.a.h hVar = this.f12912b[i11];
            iArr[i9] = hVar.f12933a;
            iArr[i9 + 1] = hVar.f12934b;
            iArr[i9 + 2] = hVar.f12935c;
            i9 += 3;
        }
        return iArr;
    }

    @Override // com.appff.haptic.a.c
    public java.lang.String toString() {
        return "Continuous{mPointNum=" + this.f12911a + ", mPoint=" + java.util.Arrays.toString(this.f12912b) + '}';
    }
}
