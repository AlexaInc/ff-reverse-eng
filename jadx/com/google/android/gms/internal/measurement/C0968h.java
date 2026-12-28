package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.h, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0968h implements InterfaceC1047q {

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC1047q f14638a;

    /* renamed from: b, reason: collision with root package name */
    private final String f14639b;

    public C0968h(String str) {
        this.f14638a = InterfaceC1047q.f14852r;
        this.f14639b = str;
    }

    public final InterfaceC1047q a() {
        return this.f14638a;
    }

    public final String b() {
        return this.f14639b;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1047q
    public final InterfaceC1047q c() {
        return new C0968h(this.f14639b, this.f14638a.c());
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1047q
    public final Double d() {
        throw new IllegalStateException("Control is not a double");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1047q
    public final Boolean e() {
        throw new IllegalStateException("Control is not a boolean");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0968h)) {
            return false;
        }
        C0968h c0968h = (C0968h) obj;
        return this.f14639b.equals(c0968h.f14639b) && this.f14638a.equals(c0968h.f14638a);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1047q
    public final String g() {
        throw new IllegalStateException("Control is not a String");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1047q
    public final InterfaceC1047q h(String str, X1 x12, List list) {
        throw new IllegalStateException("Control does not have functions");
    }

    public final int hashCode() {
        return (this.f14639b.hashCode() * 31) + this.f14638a.hashCode();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1047q
    public final Iterator l() {
        return null;
    }

    public C0968h(String str, InterfaceC1047q interfaceC1047q) {
        this.f14638a = interfaceC1047q;
        this.f14639b = str;
    }
}
