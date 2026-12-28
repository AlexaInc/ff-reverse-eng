package u;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* renamed from: u.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class C2403b implements Iterable {

    /* renamed from: a, reason: collision with root package name */
    c f23108a;

    /* renamed from: b, reason: collision with root package name */
    private c f23109b;

    /* renamed from: c, reason: collision with root package name */
    private final WeakHashMap f23110c = new WeakHashMap();

    /* renamed from: d, reason: collision with root package name */
    private int f23111d = 0;

    /* renamed from: u.b$a */
    static class a extends e {
        a(c cVar, c cVar2) {
            super(cVar, cVar2);
        }

        @Override // u.C2403b.e
        c b(c cVar) {
            return cVar.f23115d;
        }

        @Override // u.C2403b.e
        c c(c cVar) {
            return cVar.f23114c;
        }
    }

    /* renamed from: u.b$b, reason: collision with other inner class name */
    private static class C0254b extends e {
        C0254b(c cVar, c cVar2) {
            super(cVar, cVar2);
        }

        @Override // u.C2403b.e
        c b(c cVar) {
            return cVar.f23114c;
        }

        @Override // u.C2403b.e
        c c(c cVar) {
            return cVar.f23115d;
        }
    }

    /* renamed from: u.b$c */
    static class c implements Map.Entry {

        /* renamed from: a, reason: collision with root package name */
        final Object f23112a;

        /* renamed from: b, reason: collision with root package name */
        final Object f23113b;

        /* renamed from: c, reason: collision with root package name */
        c f23114c;

        /* renamed from: d, reason: collision with root package name */
        c f23115d;

        c(Object obj, Object obj2) {
            this.f23112a = obj;
            this.f23113b = obj2;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f23112a.equals(cVar.f23112a) && this.f23113b.equals(cVar.f23113b);
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.f23112a;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f23113b;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return this.f23112a.hashCode() ^ this.f23113b.hashCode();
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            throw new UnsupportedOperationException("An entry modification is not supported");
        }

        public String toString() {
            return this.f23112a + "=" + this.f23113b;
        }
    }

    /* renamed from: u.b$d */
    public class d extends f implements Iterator {

        /* renamed from: a, reason: collision with root package name */
        private c f23116a;

        /* renamed from: b, reason: collision with root package name */
        private boolean f23117b = true;

        d() {
        }

        @Override // u.C2403b.f
        void a(c cVar) {
            c cVar2 = this.f23116a;
            if (cVar == cVar2) {
                c cVar3 = cVar2.f23115d;
                this.f23116a = cVar3;
                this.f23117b = cVar3 == null;
            }
        }

        @Override // java.util.Iterator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            if (this.f23117b) {
                this.f23117b = false;
                this.f23116a = C2403b.this.f23108a;
            } else {
                c cVar = this.f23116a;
                this.f23116a = cVar != null ? cVar.f23114c : null;
            }
            return this.f23116a;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f23117b) {
                return C2403b.this.f23108a != null;
            }
            c cVar = this.f23116a;
            return (cVar == null || cVar.f23114c == null) ? false : true;
        }
    }

    /* renamed from: u.b$e */
    private static abstract class e extends f implements Iterator {

        /* renamed from: a, reason: collision with root package name */
        c f23119a;

        /* renamed from: b, reason: collision with root package name */
        c f23120b;

        e(c cVar, c cVar2) {
            this.f23119a = cVar2;
            this.f23120b = cVar;
        }

        private c e() {
            c cVar = this.f23120b;
            c cVar2 = this.f23119a;
            if (cVar == cVar2 || cVar2 == null) {
                return null;
            }
            return c(cVar);
        }

        @Override // u.C2403b.f
        public void a(c cVar) {
            if (this.f23119a == cVar && cVar == this.f23120b) {
                this.f23120b = null;
                this.f23119a = null;
            }
            c cVar2 = this.f23119a;
            if (cVar2 == cVar) {
                this.f23119a = b(cVar2);
            }
            if (this.f23120b == cVar) {
                this.f23120b = e();
            }
        }

        abstract c b(c cVar);

        abstract c c(c cVar);

        @Override // java.util.Iterator
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            c cVar = this.f23120b;
            this.f23120b = e();
            return cVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f23120b != null;
        }
    }

    /* renamed from: u.b$f */
    public static abstract class f {
        abstract void a(c cVar);
    }

    public Iterator b() {
        C0254b c0254b = new C0254b(this.f23109b, this.f23108a);
        this.f23110c.put(c0254b, Boolean.FALSE);
        return c0254b;
    }

    public Map.Entry c() {
        return this.f23108a;
    }

    protected c d(Object obj) {
        c cVar = this.f23108a;
        while (cVar != null && !cVar.f23112a.equals(obj)) {
            cVar = cVar.f23114c;
        }
        return cVar;
    }

    public d e() {
        d dVar = new d();
        this.f23110c.put(dVar, Boolean.FALSE);
        return dVar;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2403b)) {
            return false;
        }
        C2403b c2403b = (C2403b) obj;
        if (size() != c2403b.size()) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = c2403b.iterator();
        while (it.hasNext() && it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object next = it2.next();
            if ((entry == null && next != null) || (entry != null && !entry.equals(next))) {
                return false;
            }
        }
        return (it.hasNext() || it2.hasNext()) ? false : true;
    }

    public Map.Entry f() {
        return this.f23109b;
    }

    c g(Object obj, Object obj2) {
        c cVar = new c(obj, obj2);
        this.f23111d++;
        c cVar2 = this.f23109b;
        if (cVar2 == null) {
            this.f23108a = cVar;
            this.f23109b = cVar;
            return cVar;
        }
        cVar2.f23114c = cVar;
        cVar.f23115d = cVar2;
        this.f23109b = cVar;
        return cVar;
    }

    public Object h(Object obj, Object obj2) {
        c d5 = d(obj);
        if (d5 != null) {
            return d5.f23113b;
        }
        g(obj, obj2);
        return null;
    }

    public int hashCode() {
        Iterator it = iterator();
        int i5 = 0;
        while (it.hasNext()) {
            i5 += ((Map.Entry) it.next()).hashCode();
        }
        return i5;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        a aVar = new a(this.f23108a, this.f23109b);
        this.f23110c.put(aVar, Boolean.FALSE);
        return aVar;
    }

    public Object j(Object obj) {
        c d5 = d(obj);
        if (d5 == null) {
            return null;
        }
        this.f23111d--;
        if (!this.f23110c.isEmpty()) {
            Iterator it = this.f23110c.keySet().iterator();
            while (it.hasNext()) {
                ((f) it.next()).a(d5);
            }
        }
        c cVar = d5.f23115d;
        if (cVar != null) {
            cVar.f23114c = d5.f23114c;
        } else {
            this.f23108a = d5.f23114c;
        }
        c cVar2 = d5.f23114c;
        if (cVar2 != null) {
            cVar2.f23115d = cVar;
        } else {
            this.f23109b = cVar;
        }
        d5.f23114c = null;
        d5.f23115d = null;
        return d5.f23113b;
    }

    public int size() {
        return this.f23111d;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        Iterator it = iterator();
        while (it.hasNext()) {
            sb.append(((Map.Entry) it.next()).toString());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
