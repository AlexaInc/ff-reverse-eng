package com.google.common.collect;

/* loaded from: /home/user/ff_apk/classes.dex */
final class c extends com.google.common.collect.r implements java.io.Serializable {
    private static final long serialVersionUID = 0;

    /* renamed from: a, reason: collision with root package name */
    final X4.c f21375a;

    /* renamed from: b, reason: collision with root package name */
    final com.google.common.collect.r f21376b;

    c(X4.c cVar, com.google.common.collect.r rVar) {
        this.f21375a = (X4.c) X4.h.h(cVar);
        this.f21376b = (com.google.common.collect.r) X4.h.h(rVar);
    }

    @Override // com.google.common.collect.r, java.util.Comparator
    public int compare(java.lang.Object obj, java.lang.Object obj2) {
        return this.f21376b.compare(this.f21375a.apply(obj), this.f21375a.apply(obj2));
    }

    @Override // java.util.Comparator
    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof com.google.common.collect.c) {
            com.google.common.collect.c cVar = (com.google.common.collect.c) obj;
            if (this.f21375a.equals(cVar.f21375a) && this.f21376b.equals(cVar.f21376b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return X4.f.b(this.f21375a, this.f21376b);
    }

    public java.lang.String toString() {
        java.lang.String valueOf = java.lang.String.valueOf(this.f21376b);
        java.lang.String valueOf2 = java.lang.String.valueOf(this.f21375a);
        java.lang.StringBuilder sb = new java.lang.StringBuilder(valueOf.length() + 13 + valueOf2.length());
        sb.append(valueOf);
        sb.append(".onResultOf(");
        sb.append(valueOf2);
        sb.append(")");
        return sb.toString();
    }
}
