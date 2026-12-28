package com.google.common.collect;

/* loaded from: /home/user/ff_apk/classes.dex */
final class f extends com.google.common.collect.r implements java.io.Serializable {
    private static final long serialVersionUID = 0;

    /* renamed from: a, reason: collision with root package name */
    final java.util.Comparator f21377a;

    f(java.util.Comparator comparator) {
        this.f21377a = (java.util.Comparator) X4.h.h(comparator);
    }

    @Override // com.google.common.collect.r, java.util.Comparator
    public int compare(java.lang.Object obj, java.lang.Object obj2) {
        return this.f21377a.compare(obj, obj2);
    }

    @Override // java.util.Comparator
    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof com.google.common.collect.f) {
            return this.f21377a.equals(((com.google.common.collect.f) obj).f21377a);
        }
        return false;
    }

    public int hashCode() {
        return this.f21377a.hashCode();
    }

    public java.lang.String toString() {
        return this.f21377a.toString();
    }
}
