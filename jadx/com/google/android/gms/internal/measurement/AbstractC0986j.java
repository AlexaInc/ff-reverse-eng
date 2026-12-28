package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.measurement.j, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC0986j implements InterfaceC1013m, InterfaceC1047q {

    /* renamed from: a, reason: collision with root package name */
    protected final String f14675a;

    /* renamed from: b, reason: collision with root package name */
    protected final Map f14676b = new HashMap();

    public AbstractC0986j(String str) {
        this.f14675a = str;
    }

    public abstract InterfaceC1047q a(X1 x12, List list);

    @Override // com.google.android.gms.internal.measurement.InterfaceC1013m
    public final boolean b(String str) {
        return this.f14676b.containsKey(str);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1047q
    public InterfaceC1047q c() {
        return this;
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
        if (!(obj instanceof AbstractC0986j)) {
            return false;
        }
        AbstractC0986j abstractC0986j = (AbstractC0986j) obj;
        String str = this.f14675a;
        if (str != null) {
            return str.equals(abstractC0986j.f14675a);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1013m
    public final void f(String str, InterfaceC1047q interfaceC1047q) {
        if (interfaceC1047q == null) {
            this.f14676b.remove(str);
        } else {
            this.f14676b.put(str, interfaceC1047q);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1047q
    public final String g() {
        return this.f14675a;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1047q
    public final InterfaceC1047q h(String str, X1 x12, List list) {
        return "toString".equals(str) ? new C1078u(this.f14675a) : AbstractC0995k.a(this, new C1078u(str), x12, list);
    }

    public final int hashCode() {
        String str = this.f14675a;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public final String i() {
        return this.f14675a;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1013m
    public final InterfaceC1047q j(String str) {
        Map map = this.f14676b;
        return map.containsKey(str) ? (InterfaceC1047q) map.get(str) : InterfaceC1047q.f14852r;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1047q
    public final Iterator l() {
        return AbstractC0995k.b(this.f14676b);
    }
}
