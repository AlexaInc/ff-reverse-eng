package com.google.common.collect;

import java.io.Serializable;
import java.util.Comparator;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class f extends r implements Serializable {
    private static final long serialVersionUID = 0;

    /* renamed from: a, reason: collision with root package name */
    final Comparator f18294a;

    f(Comparator comparator) {
        this.f18294a = (Comparator) X4.h.h(comparator);
    }

    @Override // com.google.common.collect.r, java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return this.f18294a.compare(obj, obj2);
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            return this.f18294a.equals(((f) obj).f18294a);
        }
        return false;
    }

    public int hashCode() {
        return this.f18294a.hashCode();
    }

    public String toString() {
        return this.f18294a.toString();
    }
}
