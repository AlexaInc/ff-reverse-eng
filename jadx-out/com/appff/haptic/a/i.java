package com.appff.haptic.a;

/* loaded from: /home/user/ff_apk/classes.dex */
class i extends com.appff.haptic.a.c {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.appff.haptic.a.a f12937a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    i(com.appff.haptic.a.a aVar) {
        super(aVar);
        this.f12937a = aVar;
        this.f12915e = 7;
    }

    @Override // com.appff.haptic.a.c
    int[] a() {
        int[] iArr = new int[this.f12915e];
        java.util.Arrays.fill(iArr, 0);
        iArr[0] = this.f12914d;
        iArr[1] = this.f12915e - 2;
        iArr[2] = this.f12916f;
        iArr[3] = this.f12917g;
        iArr[4] = this.f12918h;
        iArr[5] = this.f12919i;
        iArr[6] = this.f12920j;
        return iArr;
    }
}
