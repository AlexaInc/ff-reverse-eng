package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_apk/classes.dex */
final class C implements java.util.Comparator {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.internal.measurement.AbstractC1346j f17325a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.internal.measurement.X1 f17326b;

    C(com.google.android.gms.internal.measurement.AbstractC1346j abstractC1346j, com.google.android.gms.internal.measurement.X1 x12) {
        this.f17325a = abstractC1346j;
        this.f17326b = x12;
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(java.lang.Object obj, java.lang.Object obj2) {
        com.google.android.gms.internal.measurement.InterfaceC1407q interfaceC1407q = (com.google.android.gms.internal.measurement.InterfaceC1407q) obj;
        com.google.android.gms.internal.measurement.InterfaceC1407q interfaceC1407q2 = (com.google.android.gms.internal.measurement.InterfaceC1407q) obj2;
        if (interfaceC1407q instanceof com.google.android.gms.internal.measurement.C1446v) {
            return !(interfaceC1407q2 instanceof com.google.android.gms.internal.measurement.C1446v) ? 1 : 0;
        }
        if (interfaceC1407q2 instanceof com.google.android.gms.internal.measurement.C1446v) {
            return -1;
        }
        com.google.android.gms.internal.measurement.AbstractC1346j abstractC1346j = this.f17325a;
        return abstractC1346j == null ? interfaceC1407q.g().compareTo(interfaceC1407q2.g()) : (int) com.google.android.gms.internal.measurement.AbstractC1473y2.a(abstractC1346j.a(this.f17326b, java.util.Arrays.asList(interfaceC1407q, interfaceC1407q2)).d().doubleValue());
    }
}
