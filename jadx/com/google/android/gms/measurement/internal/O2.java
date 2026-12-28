package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.InterfaceC1003k7;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class O2 implements InterfaceC1003k7 {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ Q2 f15876a;

    O2(Q2 q22) {
        this.f15876a = q22;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1003k7
    public final void a(int i5, String str, List list, boolean z5, boolean z6) {
        int i6 = i5 - 1;
        C1367r2 u5 = i6 != 0 ? i6 != 1 ? i6 != 3 ? i6 != 4 ? this.f15876a.f16617a.b().u() : z5 ? this.f15876a.f16617a.b().y() : !z6 ? this.f15876a.f16617a.b().x() : this.f15876a.f16617a.b().w() : this.f15876a.f16617a.b().v() : z5 ? this.f15876a.f16617a.b().t() : !z6 ? this.f15876a.f16617a.b().s() : this.f15876a.f16617a.b().r() : this.f15876a.f16617a.b().q();
        int size = list.size();
        if (size == 1) {
            u5.b(str, list.get(0));
            return;
        }
        if (size == 2) {
            u5.c(str, list.get(0), list.get(1));
        } else if (size != 3) {
            u5.a(str);
        } else {
            u5.d(str, list.get(0), list.get(1), list.get(2));
        }
    }
}
