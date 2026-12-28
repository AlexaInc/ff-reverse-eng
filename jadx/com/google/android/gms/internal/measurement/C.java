package com.google.android.gms.internal.measurement;

import java.util.Arrays;
import java.util.Comparator;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C implements Comparator {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ AbstractC0986j f14242a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ X1 f14243b;

    C(AbstractC0986j abstractC0986j, X1 x12) {
        this.f14242a = abstractC0986j;
        this.f14243b = x12;
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        InterfaceC1047q interfaceC1047q = (InterfaceC1047q) obj;
        InterfaceC1047q interfaceC1047q2 = (InterfaceC1047q) obj2;
        if (interfaceC1047q instanceof C1086v) {
            return !(interfaceC1047q2 instanceof C1086v) ? 1 : 0;
        }
        if (interfaceC1047q2 instanceof C1086v) {
            return -1;
        }
        AbstractC0986j abstractC0986j = this.f14242a;
        return abstractC0986j == null ? interfaceC1047q.g().compareTo(interfaceC1047q2.g()) : (int) AbstractC1113y2.a(abstractC0986j.a(this.f14243b, Arrays.asList(interfaceC1047q, interfaceC1047q2)).d().doubleValue());
    }
}
