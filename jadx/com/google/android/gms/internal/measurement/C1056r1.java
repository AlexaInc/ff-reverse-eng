package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import z3.AbstractC2546k;

/* renamed from: com.google.android.gms.internal.measurement.r1, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C1056r1 extends AbstractRunnableC1064s1 {

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ Long f14864e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ String f14865f;

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ String f14866g;

    /* renamed from: h, reason: collision with root package name */
    final /* synthetic */ Bundle f14867h;

    /* renamed from: i, reason: collision with root package name */
    final /* synthetic */ boolean f14868i;

    /* renamed from: j, reason: collision with root package name */
    final /* synthetic */ boolean f14869j;

    /* renamed from: k, reason: collision with root package name */
    final /* synthetic */ zzff f14870k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C1056r1(zzff zzffVar, Long l5, String str, String str2, Bundle bundle, boolean z5, boolean z6) {
        super(zzffVar, true);
        this.f14864e = l5;
        this.f14865f = str;
        this.f14866g = str2;
        this.f14867h = bundle;
        this.f14868i = z5;
        this.f14869j = z6;
        this.f14870k = zzffVar;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC1064s1
    final void a() {
        InterfaceC1111y0 interfaceC1111y0;
        Long l5 = this.f14864e;
        long longValue = l5 == null ? this.f14878a : l5.longValue();
        interfaceC1111y0 = this.f14870k.f14971i;
        ((InterfaceC1111y0) AbstractC2546k.l(interfaceC1111y0)).logEvent(this.f14865f, this.f14866g, this.f14867h, this.f14868i, this.f14869j, longValue);
    }
}
