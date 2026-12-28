package u;

/* renamed from: u.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public class C3309b implements java.lang.Iterable {

    /* renamed from: a, reason: collision with root package name */
    u.C3309b.c f30919a;

    /* renamed from: b, reason: collision with root package name */
    private u.C3309b.c f30920b;

    /* renamed from: c, reason: collision with root package name */
    private final java.util.WeakHashMap f30921c = new java.util.WeakHashMap();

    /* renamed from: d, reason: collision with root package name */
    private int f30922d = 0;

    /* renamed from: u.b$a */
    static class a extends u.C3309b.e {
        a(u.C3309b.c cVar, u.C3309b.c cVar2) {
            super(cVar, cVar2);
        }

        @Override // u.C3309b.e
        u.C3309b.c b(u.C3309b.c cVar) {
            return cVar.f30926d;
        }

        @Override // u.C3309b.e
        u.C3309b.c c(u.C3309b.c cVar) {
            return cVar.f30925c;
        }
    }

    /* renamed from: u.b$b, reason: collision with other inner class name */
    private static class C0390b extends u.C3309b.e {
        C0390b(u.C3309b.c cVar, u.C3309b.c cVar2) {
            super(cVar, cVar2);
        }

        @Override // u.C3309b.e
        u.C3309b.c b(u.C3309b.c cVar) {
            return cVar.f30925c;
        }

        @Override // u.C3309b.e
        u.C3309b.c c(u.C3309b.c cVar) {
            return cVar.f30926d;
        }
    }

    /* renamed from: u.b$c */
    static class c implements java.util.Map.Entry {

        /* renamed from: a, reason: collision with root package name */
        final java.lang.Object f30923a;

        /* renamed from: b, reason: collision with root package name */
        final java.lang.Object f30924b;

        /* renamed from: c, reason: collision with root package name */
        u.C3309b.c f30925c;

        /* renamed from: d, reason: collision with root package name */
        u.C3309b.c f30926d;

        c(java.lang.Object obj, java.lang.Object obj2) {
            this.f30923a = obj;
            this.f30924b = obj2;
        }

        @Override // java.util.Map.Entry
        public boolean equals(java.lang.Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof u.C3309b.c)) {
                return false;
            }
            u.C3309b.c cVar = (u.C3309b.c) obj;
            return this.f30923a.equals(cVar.f30923a) && this.f30924b.equals(cVar.f30924b);
        }

        @Override // java.util.Map.Entry
        public java.lang.Object getKey() {
            return this.f30923a;
        }

        @Override // java.util.Map.Entry
        public java.lang.Object getValue() {
            return this.f30924b;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return this.f30923a.hashCode() ^ this.f30924b.hashCode();
        }

        @Override // java.util.Map.Entry
        public java.lang.Object setValue(java.lang.Object obj) {
            throw new java.lang.UnsupportedOperationException("An entry modification is not supported");
        }

        public java.lang.String toString() {
            return this.f30923a + "=" + this.f30924b;
        }
    }

    /* renamed from: u.b$d */
    public class d extends u.C3309b.f implements java.util.Iterator {

        /* renamed from: a, reason: collision with root package name */
        private u.C3309b.c f30927a;

        /* renamed from: b, reason: collision with root package name */
        private boolean f30928b = true;

        d() {
        }

        @Override // u.C3309b.f
        void a(u.C3309b.c cVar) {
            u.C3309b.c cVar2 = this.f30927a;
            if (cVar == cVar2) {
                u.C3309b.c cVar3 = cVar2.f30926d;
                this.f30927a = cVar3;
                this.f30928b = cVar3 == null;
            }
        }

        @Override // java.util.Iterator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public java.util.Map.Entry next() {
            if (this.f30928b) {
                this.f30928b = false;
                this.f30927a = u.C3309b.this.f30919a;
            } else {
                u.C3309b.c cVar = this.f30927a;
                this.f30927a = cVar != null ? cVar.f30925c : null;
            }
            return this.f30927a;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f30928b) {
                return u.C3309b.this.f30919a != null;
            }
            u.C3309b.c cVar = this.f30927a;
            return (cVar == null || cVar.f30925c == null) ? false : true;
        }
    }

    /* renamed from: u.b$e */
    private static abstract class e extends u.C3309b.f implements java.util.Iterator {

        /* renamed from: a, reason: collision with root package name */
        u.C3309b.c f30930a;

        /* renamed from: b, reason: collision with root package name */
        u.C3309b.c f30931b;

        e(u.C3309b.c cVar, u.C3309b.c cVar2) {
            this.f30930a = cVar2;
            this.f30931b = cVar;
        }

        private u.C3309b.c e() {
            u.C3309b.c cVar = this.f30931b;
            u.C3309b.c cVar2 = this.f30930a;
            if (cVar == cVar2 || cVar2 == null) {
                return null;
            }
            return c(cVar);
        }

        @Override // u.C3309b.f
        public void a(u.C3309b.c cVar) {
            if (this.f30930a == cVar && cVar == this.f30931b) {
                this.f30931b = null;
                this.f30930a = null;
            }
            u.C3309b.c cVar2 = this.f30930a;
            if (cVar2 == cVar) {
                this.f30930a = b(cVar2);
            }
            if (this.f30931b == cVar) {
                this.f30931b = e();
            }
        }

        abstract u.C3309b.c b(u.C3309b.c cVar);

        abstract u.C3309b.c c(u.C3309b.c cVar);

        @Override // java.util.Iterator
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public java.util.Map.Entry next() {
            u.C3309b.c cVar = this.f30931b;
            this.f30931b = e();
            return cVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f30931b != null;
        }
    }

    /* renamed from: u.b$f */
    public static abstract class f {
        abstract void a(u.C3309b.c cVar);
    }

    public java.util.Iterator b() {
        u.C3309b.C0390b c0390b = new u.C3309b.C0390b(this.f30920b, this.f30919a);
        this.f30921c.put(c0390b, java.lang.Boolean.FALSE);
        return c0390b;
    }

    public java.util.Map.Entry c() {
        return this.f30919a;
    }

    protected u.C3309b.c d(java.lang.Object obj) {
        u.C3309b.c cVar = this.f30919a;
        while (cVar != null && !cVar.f30923a.equals(obj)) {
            cVar = cVar.f30925c;
        }
        return cVar;
    }

    public u.C3309b.d e() {
        u.C3309b.d dVar = new u.C3309b.d();
        this.f30921c.put(dVar, java.lang.Boolean.FALSE);
        return dVar;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof u.C3309b)) {
            return false;
        }
        u.C3309b c3309b = (u.C3309b) obj;
        if (size() != c3309b.size()) {
            return false;
        }
        java.util.Iterator it = iterator();
        java.util.Iterator it2 = c3309b.iterator();
        while (it.hasNext() && it2.hasNext()) {
            java.util.Map.Entry entry = (java.util.Map.Entry) it.next();
            java.lang.Object next = it2.next();
            if ((entry == null && next != null) || (entry != null && !entry.equals(next))) {
                return false;
            }
        }
        return (it.hasNext() || it2.hasNext()) ? false : true;
    }

    public java.util.Map.Entry f() {
        return this.f30920b;
    }

    u.C3309b.c g(java.lang.Object obj, java.lang.Object obj2) {
        u.C3309b.c cVar = new u.C3309b.c(obj, obj2);
        this.f30922d++;
        u.C3309b.c cVar2 = this.f30920b;
        if (cVar2 == null) {
            this.f30919a = cVar;
            this.f30920b = cVar;
            return cVar;
        }
        cVar2.f30925c = cVar;
        cVar.f30926d = cVar2;
        this.f30920b = cVar;
        return cVar;
    }

    public java.lang.Object h(java.lang.Object obj, java.lang.Object obj2) {
        u.C3309b.c d9 = d(obj);
        if (d9 != null) {
            return d9.f30924b;
        }
        g(obj, obj2);
        return null;
    }

    public int hashCode() {
        java.util.Iterator it = iterator();
        int i9 = 0;
        while (it.hasNext()) {
            i9 += ((java.util.Map.Entry) it.next()).hashCode();
        }
        return i9;
    }

    @Override // java.lang.Iterable
    public java.util.Iterator iterator() {
        u.C3309b.a aVar = new u.C3309b.a(this.f30919a, this.f30920b);
        this.f30921c.put(aVar, java.lang.Boolean.FALSE);
        return aVar;
    }

    public java.lang.Object j(java.lang.Object obj) {
        u.C3309b.c d9 = d(obj);
        if (d9 == null) {
            return null;
        }
        this.f30922d--;
        if (!this.f30921c.isEmpty()) {
            java.util.Iterator it = this.f30921c.keySet().iterator();
            while (it.hasNext()) {
                ((u.C3309b.f) it.next()).a(d9);
            }
        }
        u.C3309b.c cVar = d9.f30926d;
        if (cVar != null) {
            cVar.f30925c = d9.f30925c;
        } else {
            this.f30919a = d9.f30925c;
        }
        u.C3309b.c cVar2 = d9.f30925c;
        if (cVar2 != null) {
            cVar2.f30926d = cVar;
        } else {
            this.f30920b = cVar;
        }
        d9.f30925c = null;
        d9.f30926d = null;
        return d9.f30924b;
    }

    public int size() {
        return this.f30922d;
    }

    public java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("[");
        java.util.Iterator it = iterator();
        while (it.hasNext()) {
            sb.append(((java.util.Map.Entry) it.next()).toString());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
