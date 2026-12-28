package com.google.android.gms.internal.play_billing;

import j$.util.Set;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class N extends G implements Set, java.util.Set {

    /* renamed from: b, reason: collision with root package name */
    private transient J f15246b;

    N() {
    }

    @Override // com.google.android.gms.internal.play_billing.G
    public J e() {
        J j5 = this.f15246b;
        if (j5 != null) {
            return j5;
        }
        J h5 = h();
        this.f15246b = h5;
        return h5;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this || obj == this) {
            return true;
        }
        if (obj instanceof java.util.Set) {
            java.util.Set set = (java.util.Set) obj;
            try {
                if (size() == set.size()) {
                    return containsAll(set);
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    J h() {
        Object[] array = toArray();
        int i5 = J.f15222c;
        return J.j(array, array.length);
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        return Y.a(this);
    }
}
