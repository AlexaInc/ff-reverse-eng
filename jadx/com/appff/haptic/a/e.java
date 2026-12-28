package com.appff.haptic.a;

import java.util.Arrays;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class e {

    /* renamed from: a, reason: collision with root package name */
    int f9842a;

    /* renamed from: b, reason: collision with root package name */
    c[] f9843b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ a f9844c;

    e(a aVar) {
        this.f9844c = aVar;
    }

    int a() {
        int i5 = 0;
        for (c cVar : this.f9843b) {
            int i6 = cVar.f9831d;
            if (i6 == 4096) {
                i5 += (((b) cVar).f9828a * 3) + 8;
            } else if (i6 == 4097) {
                i5 += 7;
            }
        }
        return i5;
    }

    int b() {
        return a() + 3;
    }

    int[] a(int i5) {
        int[] iArr = new int[b()];
        Arrays.fill(iArr, 0);
        iArr[0] = i5;
        iArr[1] = this.f9842a;
        c[] cVarArr = this.f9843b;
        iArr[2] = cVarArr.length;
        int i6 = 3;
        for (c cVar : cVarArr) {
            int[] a5 = cVar.a();
            System.arraycopy(a5, 0, iArr, i6, a5.length);
            i6 += a5.length;
        }
        return iArr;
    }
}
