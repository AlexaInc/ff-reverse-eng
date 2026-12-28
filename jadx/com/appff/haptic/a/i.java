package com.appff.haptic.a;

import java.util.Arrays;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class i extends c {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ a f9854a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    i(a aVar) {
        super(aVar);
        this.f9854a = aVar;
        this.f9832e = 7;
    }

    @Override // com.appff.haptic.a.c
    int[] a() {
        int[] iArr = new int[this.f9832e];
        Arrays.fill(iArr, 0);
        iArr[0] = this.f9831d;
        iArr[1] = this.f9832e - 2;
        iArr[2] = this.f9833f;
        iArr[3] = this.f9834g;
        iArr[4] = this.f9835h;
        iArr[5] = this.f9836i;
        iArr[6] = this.f9837j;
        return iArr;
    }
}
