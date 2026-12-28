package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class X1 {

    /* renamed from: a, reason: collision with root package name */
    public final X1 f14545a;

    /* renamed from: b, reason: collision with root package name */
    final C1110y f14546b;

    /* renamed from: c, reason: collision with root package name */
    final Map f14547c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    final Map f14548d = new HashMap();

    public X1(X1 x12, C1110y c1110y) {
        this.f14545a = x12;
        this.f14546b = c1110y;
    }

    public final X1 a() {
        return new X1(this, this.f14546b);
    }

    public final InterfaceC1047q b(InterfaceC1047q interfaceC1047q) {
        return this.f14546b.a(this, interfaceC1047q);
    }

    public final InterfaceC1047q c(C0950f c0950f) {
        InterfaceC1047q interfaceC1047q = InterfaceC1047q.f14852r;
        Iterator q5 = c0950f.q();
        while (q5.hasNext()) {
            interfaceC1047q = this.f14546b.a(this, c0950f.n(((Integer) q5.next()).intValue()));
            if (interfaceC1047q instanceof C0968h) {
                break;
            }
        }
        return interfaceC1047q;
    }

    public final InterfaceC1047q d(String str) {
        Map map = this.f14547c;
        if (map.containsKey(str)) {
            return (InterfaceC1047q) map.get(str);
        }
        X1 x12 = this.f14545a;
        if (x12 != null) {
            return x12.d(str);
        }
        throw new IllegalArgumentException(String.format("%s is not defined", str));
    }

    public final void e(String str, InterfaceC1047q interfaceC1047q) {
        if (this.f14548d.containsKey(str)) {
            return;
        }
        if (interfaceC1047q == null) {
            this.f14547c.remove(str);
        } else {
            this.f14547c.put(str, interfaceC1047q);
        }
    }

    public final void f(String str, InterfaceC1047q interfaceC1047q) {
        e(str, interfaceC1047q);
        this.f14548d.put(str, Boolean.TRUE);
    }

    public final void g(String str, InterfaceC1047q interfaceC1047q) {
        X1 x12;
        Map map = this.f14547c;
        if (!map.containsKey(str) && (x12 = this.f14545a) != null && x12.h(str)) {
            x12.g(str, interfaceC1047q);
        } else {
            if (this.f14548d.containsKey(str)) {
                return;
            }
            if (interfaceC1047q == null) {
                map.remove(str);
            } else {
                map.put(str, interfaceC1047q);
            }
        }
    }

    public final boolean h(String str) {
        if (this.f14547c.containsKey(str)) {
            return true;
        }
        X1 x12 = this.f14545a;
        if (x12 != null) {
            return x12.h(str);
        }
        return false;
    }
}
