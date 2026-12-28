package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.measurement.n, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class C1022n implements InterfaceC1013m, InterfaceC1047q {

    /* renamed from: a, reason: collision with root package name */
    final Map f14804a = new HashMap();

    public final List a() {
        return new ArrayList(this.f14804a.keySet());
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1013m
    public final boolean b(String str) {
        return this.f14804a.containsKey(str);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1047q
    public final InterfaceC1047q c() {
        C1022n c1022n = new C1022n();
        for (Map.Entry entry : this.f14804a.entrySet()) {
            if (entry.getValue() instanceof InterfaceC1013m) {
                c1022n.f14804a.put((String) entry.getKey(), (InterfaceC1047q) entry.getValue());
            } else {
                c1022n.f14804a.put((String) entry.getKey(), ((InterfaceC1047q) entry.getValue()).c());
            }
        }
        return c1022n;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1047q
    public final Double d() {
        return Double.valueOf(Double.NaN);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1047q
    public final Boolean e() {
        return Boolean.TRUE;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1022n) {
            return this.f14804a.equals(((C1022n) obj).f14804a);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1013m
    public final void f(String str, InterfaceC1047q interfaceC1047q) {
        if (interfaceC1047q == null) {
            this.f14804a.remove(str);
        } else {
            this.f14804a.put(str, interfaceC1047q);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1047q
    public final String g() {
        return "[object Object]";
    }

    public InterfaceC1047q h(String str, X1 x12, List list) {
        return "toString".equals(str) ? new C1078u(toString()) : AbstractC0995k.a(this, new C1078u(str), x12, list);
    }

    public final int hashCode() {
        return this.f14804a.hashCode();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1013m
    public final InterfaceC1047q j(String str) {
        Map map = this.f14804a;
        return map.containsKey(str) ? (InterfaceC1047q) map.get(str) : InterfaceC1047q.f14852r;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1047q
    public final Iterator l() {
        return AbstractC0995k.b(this.f14804a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{");
        Map map = this.f14804a;
        if (!map.isEmpty()) {
            for (String str : map.keySet()) {
                sb.append(String.format("%s: %s,", str, map.get(str)));
            }
            sb.deleteCharAt(sb.lastIndexOf(","));
        }
        sb.append("}");
        return sb.toString();
    }
}
