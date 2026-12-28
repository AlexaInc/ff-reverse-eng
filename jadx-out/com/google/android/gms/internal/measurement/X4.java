package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_apk/classes.dex */
final class X4 extends com.google.android.gms.internal.measurement.AbstractC1346j {

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.internal.measurement.L5 f17634c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    X4(com.google.android.gms.internal.measurement.C1413q5 c1413q5, java.lang.String str, com.google.android.gms.internal.measurement.L5 l52) {
        super("getValue");
        this.f17634c = l52;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1346j
    public final com.google.android.gms.internal.measurement.InterfaceC1407q a(com.google.android.gms.internal.measurement.X1 x12, java.util.List list) {
        com.google.android.gms.internal.measurement.AbstractC1473y2.h("getValue", 2, list);
        com.google.android.gms.internal.measurement.InterfaceC1407q b9 = x12.b((com.google.android.gms.internal.measurement.InterfaceC1407q) list.get(0));
        com.google.android.gms.internal.measurement.InterfaceC1407q b10 = x12.b((com.google.android.gms.internal.measurement.InterfaceC1407q) list.get(1));
        java.lang.String a9 = this.f17634c.a(b9.g());
        return a9 != null ? new com.google.android.gms.internal.measurement.C1438u(a9) : b10;
    }
}
