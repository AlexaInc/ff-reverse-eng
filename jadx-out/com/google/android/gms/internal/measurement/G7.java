package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_apk/classes.dex */
final class G7 extends com.google.android.gms.internal.measurement.AbstractC1346j {

    /* renamed from: c, reason: collision with root package name */
    final boolean f17363c;

    /* renamed from: d, reason: collision with root package name */
    final boolean f17364d;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.internal.measurement.H7 f17365e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G7(com.google.android.gms.internal.measurement.H7 h72, boolean z9, boolean z10) {
        super("log");
        this.f17365e = h72;
        this.f17363c = z9;
        this.f17364d = z10;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1346j
    public final com.google.android.gms.internal.measurement.InterfaceC1407q a(com.google.android.gms.internal.measurement.X1 x12, java.util.List list) {
        com.google.android.gms.internal.measurement.InterfaceC1363k7 interfaceC1363k7;
        com.google.android.gms.internal.measurement.InterfaceC1363k7 interfaceC1363k72;
        com.google.android.gms.internal.measurement.InterfaceC1363k7 interfaceC1363k73;
        com.google.android.gms.internal.measurement.AbstractC1473y2.i("log", 1, list);
        if (list.size() == 1) {
            interfaceC1363k73 = this.f17365e.f17372c;
            interfaceC1363k73.a(3, x12.b((com.google.android.gms.internal.measurement.InterfaceC1407q) list.get(0)).g(), java.util.Collections.EMPTY_LIST, this.f17363c, this.f17364d);
            return com.google.android.gms.internal.measurement.InterfaceC1407q.f17935r;
        }
        int b9 = com.google.android.gms.internal.measurement.AbstractC1473y2.b(x12.b((com.google.android.gms.internal.measurement.InterfaceC1407q) list.get(0)).d().doubleValue());
        int i9 = b9 != 2 ? b9 != 3 ? b9 != 5 ? b9 != 6 ? 3 : 2 : 5 : 1 : 4;
        java.lang.String g9 = x12.b((com.google.android.gms.internal.measurement.InterfaceC1407q) list.get(1)).g();
        if (list.size() == 2) {
            com.google.android.gms.internal.measurement.H7 h72 = this.f17365e;
            boolean z9 = this.f17363c;
            boolean z10 = this.f17364d;
            interfaceC1363k72 = h72.f17372c;
            interfaceC1363k72.a(i9, g9, java.util.Collections.EMPTY_LIST, z9, z10);
            return com.google.android.gms.internal.measurement.InterfaceC1407q.f17935r;
        }
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (int i10 = 2; i10 < java.lang.Math.min(list.size(), 5); i10++) {
            arrayList.add(x12.b((com.google.android.gms.internal.measurement.InterfaceC1407q) list.get(i10)).g());
        }
        com.google.android.gms.internal.measurement.H7 h73 = this.f17365e;
        boolean z11 = this.f17363c;
        boolean z12 = this.f17364d;
        interfaceC1363k7 = h73.f17372c;
        interfaceC1363k7.a(i9, g9, arrayList, z11, z12);
        return com.google.android.gms.internal.measurement.InterfaceC1407q.f17935r;
    }
}
