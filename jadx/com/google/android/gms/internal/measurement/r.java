package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class r implements InterfaceC1047q {

    /* renamed from: a, reason: collision with root package name */
    private final String f14862a;

    /* renamed from: b, reason: collision with root package name */
    private final ArrayList f14863b;

    public r(String str, List list) {
        this.f14862a = str;
        ArrayList arrayList = new ArrayList();
        this.f14863b = arrayList;
        arrayList.addAll(list);
    }

    public final String a() {
        return this.f14862a;
    }

    public final ArrayList b() {
        return this.f14863b;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1047q
    public final InterfaceC1047q c() {
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1047q
    public final Double d() {
        throw new IllegalStateException("Statement cannot be cast as Double");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1047q
    public final Boolean e() {
        throw new IllegalStateException("Statement cannot be cast as Boolean");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        String str = this.f14862a;
        if (str == null ? rVar.f14862a == null : str.equals(rVar.f14862a)) {
            return this.f14863b.equals(rVar.f14863b);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1047q
    public final String g() {
        throw new IllegalStateException("Statement cannot be cast as String");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1047q
    public final InterfaceC1047q h(String str, X1 x12, List list) {
        throw new IllegalStateException("Statement is not an evaluated entity");
    }

    public final int hashCode() {
        String str = this.f14862a;
        return ((str != null ? str.hashCode() : 0) * 31) + this.f14863b.hashCode();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1047q
    public final Iterator l() {
        return null;
    }
}
