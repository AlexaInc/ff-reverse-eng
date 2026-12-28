package X4;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class l {

    static class a implements X4.k, java.io.Serializable {
        private static final long serialVersionUID = 0;

        /* renamed from: a, reason: collision with root package name */
        final X4.k f5621a;

        /* renamed from: b, reason: collision with root package name */
        volatile transient boolean f5622b;

        /* renamed from: c, reason: collision with root package name */
        transient java.lang.Object f5623c;

        a(X4.k kVar) {
            this.f5621a = (X4.k) X4.h.h(kVar);
        }

        @Override // X4.k
        public java.lang.Object get() {
            if (!this.f5622b) {
                synchronized (this) {
                    try {
                        if (!this.f5622b) {
                            java.lang.Object obj = this.f5621a.get();
                            this.f5623c = obj;
                            this.f5622b = true;
                            return obj;
                        }
                    } finally {
                    }
                }
            }
            return X4.e.a(this.f5623c);
        }

        public java.lang.String toString() {
            java.lang.Object obj;
            if (this.f5622b) {
                java.lang.String valueOf = java.lang.String.valueOf(this.f5623c);
                java.lang.StringBuilder sb = new java.lang.StringBuilder(valueOf.length() + 25);
                sb.append("<supplier that returned ");
                sb.append(valueOf);
                sb.append(">");
                obj = sb.toString();
            } else {
                obj = this.f5621a;
            }
            java.lang.String valueOf2 = java.lang.String.valueOf(obj);
            java.lang.StringBuilder sb2 = new java.lang.StringBuilder(valueOf2.length() + 19);
            sb2.append("Suppliers.memoize(");
            sb2.append(valueOf2);
            sb2.append(")");
            return sb2.toString();
        }
    }

    static class b implements X4.k {

        /* renamed from: a, reason: collision with root package name */
        volatile X4.k f5624a;

        /* renamed from: b, reason: collision with root package name */
        volatile boolean f5625b;

        /* renamed from: c, reason: collision with root package name */
        java.lang.Object f5626c;

        b(X4.k kVar) {
            this.f5624a = (X4.k) X4.h.h(kVar);
        }

        @Override // X4.k
        public java.lang.Object get() {
            if (!this.f5625b) {
                synchronized (this) {
                    try {
                        if (!this.f5625b) {
                            X4.k kVar = this.f5624a;
                            j$.util.Objects.requireNonNull(kVar);
                            java.lang.Object obj = kVar.get();
                            this.f5626c = obj;
                            this.f5625b = true;
                            this.f5624a = null;
                            return obj;
                        }
                    } finally {
                    }
                }
            }
            return X4.e.a(this.f5626c);
        }

        public java.lang.String toString() {
            java.lang.Object obj = this.f5624a;
            if (obj == null) {
                java.lang.String valueOf = java.lang.String.valueOf(this.f5626c);
                java.lang.StringBuilder sb = new java.lang.StringBuilder(valueOf.length() + 25);
                sb.append("<supplier that returned ");
                sb.append(valueOf);
                sb.append(">");
                obj = sb.toString();
            }
            java.lang.String valueOf2 = java.lang.String.valueOf(obj);
            java.lang.StringBuilder sb2 = new java.lang.StringBuilder(valueOf2.length() + 19);
            sb2.append("Suppliers.memoize(");
            sb2.append(valueOf2);
            sb2.append(")");
            return sb2.toString();
        }
    }

    private static class c implements X4.k, java.io.Serializable {
        private static final long serialVersionUID = 0;

        /* renamed from: a, reason: collision with root package name */
        final java.lang.Object f5627a;

        c(java.lang.Object obj) {
            this.f5627a = obj;
        }

        public boolean equals(java.lang.Object obj) {
            if (obj instanceof X4.l.c) {
                return X4.f.a(this.f5627a, ((X4.l.c) obj).f5627a);
            }
            return false;
        }

        @Override // X4.k
        public java.lang.Object get() {
            return this.f5627a;
        }

        public int hashCode() {
            return X4.f.b(this.f5627a);
        }

        public java.lang.String toString() {
            java.lang.String valueOf = java.lang.String.valueOf(this.f5627a);
            java.lang.StringBuilder sb = new java.lang.StringBuilder(valueOf.length() + 22);
            sb.append("Suppliers.ofInstance(");
            sb.append(valueOf);
            sb.append(")");
            return sb.toString();
        }
    }

    public static X4.k a(X4.k kVar) {
        return !(kVar instanceof X4.l.b) ? kVar instanceof X4.l.a ? kVar : kVar instanceof java.io.Serializable ? new X4.l.a(kVar) : new X4.l.b(kVar) : kVar;
    }

    public static X4.k b(java.lang.Object obj) {
        return new X4.l.c(obj);
    }
}
