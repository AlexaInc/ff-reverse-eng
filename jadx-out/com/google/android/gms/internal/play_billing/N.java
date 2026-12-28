package com.google.android.gms.internal.play_billing;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class N extends com.google.android.gms.internal.play_billing.G implements j$.util.Set, java.util.Set {

    /* renamed from: b, reason: collision with root package name */
    private transient com.google.android.gms.internal.play_billing.J f18329b;

    N() {
    }

    @Override // com.google.android.gms.internal.play_billing.G
    public com.google.android.gms.internal.play_billing.J e() {
        com.google.android.gms.internal.play_billing.J j9 = this.f18329b;
        if (j9 != null) {
            return j9;
        }
        com.google.android.gms.internal.play_billing.J h9 = h();
        this.f18329b = h9;
        return h9;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(java.lang.Object obj) {
        if (obj == this || obj == this) {
            return true;
        }
        if (obj instanceof java.util.Set) {
            java.util.Set set = (java.util.Set) obj;
            try {
                if (size() == set.size()) {
                    return containsAll(set);
                }
            } catch (java.lang.ClassCastException | java.lang.NullPointerException unused) {
            }
        }
        return false;
    }

    com.google.android.gms.internal.play_billing.J h() {
        java.lang.Object[] array = toArray();
        int i9 = com.google.android.gms.internal.play_billing.J.f18305c;
        return com.google.android.gms.internal.play_billing.J.j(array, array.length);
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        return com.google.android.gms.internal.play_billing.Y.a(this);
    }
}
