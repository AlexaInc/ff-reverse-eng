package X4;

import j$.util.Objects;
import java.io.Serializable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class l {

    static class a implements k, Serializable {
        private static final long serialVersionUID = 0;

        /* renamed from: a, reason: collision with root package name */
        final k f3402a;

        /* renamed from: b, reason: collision with root package name */
        volatile transient boolean f3403b;

        /* renamed from: c, reason: collision with root package name */
        transient Object f3404c;

        a(k kVar) {
            this.f3402a = (k) h.h(kVar);
        }

        @Override // X4.k
        public Object get() {
            if (!this.f3403b) {
                synchronized (this) {
                    try {
                        if (!this.f3403b) {
                            Object obj = this.f3402a.get();
                            this.f3404c = obj;
                            this.f3403b = true;
                            return obj;
                        }
                    } finally {
                    }
                }
            }
            return e.a(this.f3404c);
        }

        public String toString() {
            Object obj;
            if (this.f3403b) {
                String valueOf = String.valueOf(this.f3404c);
                StringBuilder sb = new StringBuilder(valueOf.length() + 25);
                sb.append("<supplier that returned ");
                sb.append(valueOf);
                sb.append(">");
                obj = sb.toString();
            } else {
                obj = this.f3402a;
            }
            String valueOf2 = String.valueOf(obj);
            StringBuilder sb2 = new StringBuilder(valueOf2.length() + 19);
            sb2.append("Suppliers.memoize(");
            sb2.append(valueOf2);
            sb2.append(")");
            return sb2.toString();
        }
    }

    static class b implements k {

        /* renamed from: a, reason: collision with root package name */
        volatile k f3405a;

        /* renamed from: b, reason: collision with root package name */
        volatile boolean f3406b;

        /* renamed from: c, reason: collision with root package name */
        Object f3407c;

        b(k kVar) {
            this.f3405a = (k) h.h(kVar);
        }

        @Override // X4.k
        public Object get() {
            if (!this.f3406b) {
                synchronized (this) {
                    try {
                        if (!this.f3406b) {
                            k kVar = this.f3405a;
                            Objects.requireNonNull(kVar);
                            Object obj = kVar.get();
                            this.f3407c = obj;
                            this.f3406b = true;
                            this.f3405a = null;
                            return obj;
                        }
                    } finally {
                    }
                }
            }
            return e.a(this.f3407c);
        }

        public String toString() {
            Object obj = this.f3405a;
            if (obj == null) {
                String valueOf = String.valueOf(this.f3407c);
                StringBuilder sb = new StringBuilder(valueOf.length() + 25);
                sb.append("<supplier that returned ");
                sb.append(valueOf);
                sb.append(">");
                obj = sb.toString();
            }
            String valueOf2 = String.valueOf(obj);
            StringBuilder sb2 = new StringBuilder(valueOf2.length() + 19);
            sb2.append("Suppliers.memoize(");
            sb2.append(valueOf2);
            sb2.append(")");
            return sb2.toString();
        }
    }

    private static class c implements k, Serializable {
        private static final long serialVersionUID = 0;

        /* renamed from: a, reason: collision with root package name */
        final Object f3408a;

        c(Object obj) {
            this.f3408a = obj;
        }

        public boolean equals(Object obj) {
            if (obj instanceof c) {
                return f.a(this.f3408a, ((c) obj).f3408a);
            }
            return false;
        }

        @Override // X4.k
        public Object get() {
            return this.f3408a;
        }

        public int hashCode() {
            return f.b(this.f3408a);
        }

        public String toString() {
            String valueOf = String.valueOf(this.f3408a);
            StringBuilder sb = new StringBuilder(valueOf.length() + 22);
            sb.append("Suppliers.ofInstance(");
            sb.append(valueOf);
            sb.append(")");
            return sb.toString();
        }
    }

    public static k a(k kVar) {
        return !(kVar instanceof b) ? kVar instanceof a ? kVar : kVar instanceof Serializable ? new a(kVar) : new b(kVar) : kVar;
    }

    public static k b(Object obj) {
        return new c(obj);
    }
}
