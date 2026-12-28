package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.f1, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C1312f1 extends com.google.android.gms.internal.measurement.AbstractRunnableC1424s1 {

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.internal.measurement.BinderC1447v0 f17706e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.internal.measurement.zzff f17707f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C1312f1(com.google.android.gms.internal.measurement.zzff zzffVar, com.google.android.gms.internal.measurement.BinderC1447v0 binderC1447v0) {
        super(zzffVar, true);
        this.f17706e = binderC1447v0;
        this.f17707f = zzffVar;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC1424s1
    final void a() {
        com.google.android.gms.internal.measurement.InterfaceC1471y0 interfaceC1471y0;
        interfaceC1471y0 = this.f17707f.f18054i;
        ((com.google.android.gms.internal.measurement.InterfaceC1471y0) z3.AbstractC3519k.l(interfaceC1471y0)).generateEventId(this.f17706e);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC1424s1
    protected final void b() {
        this.f17706e.d(null);
    }
}
