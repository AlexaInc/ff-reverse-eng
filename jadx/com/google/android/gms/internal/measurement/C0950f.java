package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;

/* renamed from: com.google.android.gms.internal.measurement.f, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0950f implements InterfaceC1013m, InterfaceC1047q, Iterable {

    /* renamed from: a, reason: collision with root package name */
    final SortedMap f14621a;

    /* renamed from: b, reason: collision with root package name */
    final Map f14622b;

    public C0950f() {
        this.f14621a = new TreeMap();
        this.f14622b = new TreeMap();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1013m
    public final boolean b(String str) {
        return "length".equals(str) || this.f14622b.containsKey(str);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1047q
    public final InterfaceC1047q c() {
        C0950f c0950f = new C0950f();
        for (Map.Entry entry : this.f14621a.entrySet()) {
            if (entry.getValue() instanceof InterfaceC1013m) {
                c0950f.f14621a.put((Integer) entry.getKey(), (InterfaceC1047q) entry.getValue());
            } else {
                c0950f.f14621a.put((Integer) entry.getKey(), ((InterfaceC1047q) entry.getValue()).c());
            }
        }
        return c0950f;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1047q
    public final Double d() {
        SortedMap sortedMap = this.f14621a;
        return sortedMap.size() == 1 ? n(0).d() : sortedMap.size() <= 0 ? Double.valueOf(0.0d) : Double.valueOf(Double.NaN);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1047q
    public final Boolean e() {
        return Boolean.TRUE;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0950f)) {
            return false;
        }
        C0950f c0950f = (C0950f) obj;
        if (m() != c0950f.m()) {
            return false;
        }
        SortedMap sortedMap = this.f14621a;
        if (sortedMap.isEmpty()) {
            return c0950f.f14621a.isEmpty();
        }
        for (int intValue = ((Integer) sortedMap.firstKey()).intValue(); intValue <= ((Integer) sortedMap.lastKey()).intValue(); intValue++) {
            if (!n(intValue).equals(c0950f.n(intValue))) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1013m
    public final void f(String str, InterfaceC1047q interfaceC1047q) {
        if (interfaceC1047q == null) {
            this.f14622b.remove(str);
        } else {
            this.f14622b.put(str, interfaceC1047q);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1047q
    public final String g() {
        return p(",");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1047q
    public final InterfaceC1047q h(String str, X1 x12, List list) {
        return ("concat".equals(str) || "every".equals(str) || "filter".equals(str) || "forEach".equals(str) || "indexOf".equals(str) || "join".equals(str) || "lastIndexOf".equals(str) || "map".equals(str) || "pop".equals(str) || "push".equals(str) || "reduce".equals(str) || "reduceRight".equals(str) || "reverse".equals(str) || "shift".equals(str) || "slice".equals(str) || "some".equals(str) || "sort".equals(str) || "splice".equals(str) || "toString".equals(str) || "unshift".equals(str)) ? D.a(str, this, x12, list) : AbstractC0995k.a(this, new C1078u(str), x12, list);
    }

    public final int hashCode() {
        return this.f14621a.hashCode() * 31;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C0941e(this);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1013m
    public final InterfaceC1047q j(String str) {
        InterfaceC1047q interfaceC1047q;
        return "length".equals(str) ? new C0977i(Double.valueOf(m())) : (!b(str) || (interfaceC1047q = (InterfaceC1047q) this.f14622b.get(str)) == null) ? InterfaceC1047q.f14852r : interfaceC1047q;
    }

    public final int k() {
        return this.f14621a.size();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1047q
    public final Iterator l() {
        return new C0932d(this, this.f14621a.keySet().iterator(), this.f14622b.keySet().iterator());
    }

    public final int m() {
        SortedMap sortedMap = this.f14621a;
        if (sortedMap.isEmpty()) {
            return 0;
        }
        return ((Integer) sortedMap.lastKey()).intValue() + 1;
    }

    public final InterfaceC1047q n(int i5) {
        InterfaceC1047q interfaceC1047q;
        if (i5 < m()) {
            return (!w(i5) || (interfaceC1047q = (InterfaceC1047q) this.f14621a.get(Integer.valueOf(i5))) == null) ? InterfaceC1047q.f14852r : interfaceC1047q;
        }
        throw new IndexOutOfBoundsException("Attempting to get element outside of current array");
    }

    public final String p(String str) {
        String str2;
        StringBuilder sb = new StringBuilder();
        if (!this.f14621a.isEmpty()) {
            int i5 = 0;
            while (true) {
                str2 = str == null ? "" : str;
                if (i5 >= m()) {
                    break;
                }
                InterfaceC1047q n5 = n(i5);
                sb.append(str2);
                if (!(n5 instanceof C1086v) && !(n5 instanceof C1031o)) {
                    sb.append(n5.g());
                }
                i5++;
            }
            sb.delete(0, str2.length());
        }
        return sb.toString();
    }

    public final Iterator q() {
        return this.f14621a.keySet().iterator();
    }

    public final List r() {
        ArrayList arrayList = new ArrayList(m());
        for (int i5 = 0; i5 < m(); i5++) {
            arrayList.add(n(i5));
        }
        return arrayList;
    }

    public final void s() {
        this.f14621a.clear();
    }

    public final void t(int i5, InterfaceC1047q interfaceC1047q) {
        if (i5 < 0) {
            throw new IllegalArgumentException("Invalid value index: " + i5);
        }
        if (i5 >= m()) {
            v(i5, interfaceC1047q);
            return;
        }
        SortedMap sortedMap = this.f14621a;
        for (int intValue = ((Integer) sortedMap.lastKey()).intValue(); intValue >= i5; intValue--) {
            Integer valueOf = Integer.valueOf(intValue);
            InterfaceC1047q interfaceC1047q2 = (InterfaceC1047q) sortedMap.get(valueOf);
            if (interfaceC1047q2 != null) {
                v(intValue + 1, interfaceC1047q2);
                sortedMap.remove(valueOf);
            }
        }
        v(i5, interfaceC1047q);
    }

    public final String toString() {
        return p(",");
    }

    public final void u(int i5) {
        SortedMap sortedMap = this.f14621a;
        int intValue = ((Integer) sortedMap.lastKey()).intValue();
        if (i5 > intValue || i5 < 0) {
            return;
        }
        sortedMap.remove(Integer.valueOf(i5));
        if (i5 == intValue) {
            int i6 = i5 - 1;
            Integer valueOf = Integer.valueOf(i6);
            if (sortedMap.containsKey(valueOf) || i6 < 0) {
                return;
            }
            sortedMap.put(valueOf, InterfaceC1047q.f14852r);
            return;
        }
        while (true) {
            i5++;
            if (i5 > ((Integer) sortedMap.lastKey()).intValue()) {
                return;
            }
            Integer valueOf2 = Integer.valueOf(i5);
            InterfaceC1047q interfaceC1047q = (InterfaceC1047q) sortedMap.get(valueOf2);
            if (interfaceC1047q != null) {
                sortedMap.put(Integer.valueOf(i5 - 1), interfaceC1047q);
                sortedMap.remove(valueOf2);
            }
        }
    }

    public final void v(int i5, InterfaceC1047q interfaceC1047q) {
        if (i5 > 32468) {
            throw new IllegalStateException("Array too large");
        }
        if (i5 < 0) {
            throw new IndexOutOfBoundsException("Out of bounds index: " + i5);
        }
        if (interfaceC1047q == null) {
            this.f14621a.remove(Integer.valueOf(i5));
        } else {
            this.f14621a.put(Integer.valueOf(i5), interfaceC1047q);
        }
    }

    public final boolean w(int i5) {
        if (i5 >= 0) {
            SortedMap sortedMap = this.f14621a;
            if (i5 <= ((Integer) sortedMap.lastKey()).intValue()) {
                return sortedMap.containsKey(Integer.valueOf(i5));
            }
        }
        throw new IndexOutOfBoundsException("Out of bounds index: " + i5);
    }

    public C0950f(List list) {
        this();
        if (list != null) {
            for (int i5 = 0; i5 < list.size(); i5++) {
                v(i5, (InterfaceC1047q) list.get(i5));
            }
        }
    }
}
