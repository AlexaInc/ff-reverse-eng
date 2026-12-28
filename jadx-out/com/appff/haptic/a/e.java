package com.appff.haptic.a;

/* loaded from: /home/user/ff_apk/classes.dex */
class e {

    /* renamed from: a, reason: collision with root package name */
    int f12925a;

    /* renamed from: b, reason: collision with root package name */
    com.appff.haptic.a.c[] f12926b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ com.appff.haptic.a.a f12927c;

    e(com.appff.haptic.a.a aVar) {
        this.f12927c = aVar;
    }

    int a() {
        int i9 = 0;
        for (com.appff.haptic.a.c cVar : this.f12926b) {
            int i10 = cVar.f12914d;
            if (i10 == 4096) {
                i9 += (((com.appff.haptic.a.b) cVar).f12911a * 3) + 8;
            } else if (i10 == 4097) {
                i9 += 7;
            }
        }
        return i9;
    }

    int b() {
        return a() + 3;
    }

    int[] a(int i9) {
        int[] iArr = new int[b()];
        java.util.Arrays.fill(iArr, 0);
        iArr[0] = i9;
        iArr[1] = this.f12925a;
        com.appff.haptic.a.c[] cVarArr = this.f12926b;
        iArr[2] = cVarArr.length;
        int i10 = 3;
        for (com.appff.haptic.a.c cVar : cVarArr) {
            int[] a9 = cVar.a();
            java.lang.System.arraycopy(a9, 0, iArr, i10, a9.length);
            i10 += a9.length;
        }
        return iArr;
    }
}
