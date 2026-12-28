package com.google.common.collect;

import java.io.Serializable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class c extends r implements Serializable {
    private static final long serialVersionUID = 0;

    /* renamed from: a, reason: collision with root package name */
    final X4.c f18292a;

    /* renamed from: b, reason: collision with root package name */
    final r f18293b;

    c(X4.c cVar, r rVar) {
        this.f18292a = (X4.c) X4.h.h(cVar);
        this.f18293b = (r) X4.h.h(rVar);
    }

    @Override // com.google.common.collect.r, java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return this.f18293b.compare(this.f18292a.apply(obj), this.f18292a.apply(obj2));
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (this.f18292a.equals(cVar.f18292a) && this.f18293b.equals(cVar.f18293b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return X4.f.b(this.f18292a, this.f18293b);
    }

    public String toString() {
        String valueOf = String.valueOf(this.f18293b);
        String valueOf2 = String.valueOf(this.f18292a);
        StringBuilder sb = new StringBuilder(valueOf.length() + 13 + valueOf2.length());
        sb.append(valueOf);
        sb.append(".onResultOf(");
        sb.append(valueOf2);
        sb.append(")");
        return sb.toString();
    }
}
