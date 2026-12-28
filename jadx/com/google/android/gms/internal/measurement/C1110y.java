package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.measurement.y, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1110y {

    /* renamed from: a, reason: collision with root package name */
    final Map f14937a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    final L f14938b = new L();

    public C1110y() {
        b(new C1094w());
        b(new C1118z());
        b(new A());
        b(new E());
        b(new J());
        b(new K());
        b(new M());
    }

    public final InterfaceC1047q a(X1 x12, InterfaceC1047q interfaceC1047q) {
        AbstractC1113y2.c(x12);
        if (!(interfaceC1047q instanceof r)) {
            return interfaceC1047q;
        }
        r rVar = (r) interfaceC1047q;
        ArrayList b5 = rVar.b();
        String a5 = rVar.a();
        Map map = this.f14937a;
        return (map.containsKey(a5) ? (AbstractC1102x) map.get(a5) : this.f14938b).a(a5, x12, b5);
    }

    final void b(AbstractC1102x abstractC1102x) {
        Iterator it = abstractC1102x.f14929a.iterator();
        while (it.hasNext()) {
            this.f14937a.put(((N) it.next()).b().toString(), abstractC1102x);
        }
    }
}
