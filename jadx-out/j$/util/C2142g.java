package j$.util;

/* renamed from: j$.util.g, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes2.dex */
public class C2142g extends j$.util.C2141f implements java.util.List, j$.util.List {
    private static final long serialVersionUID = -7754090372962971524L;

    /* renamed from: c, reason: collision with root package name */
    public final java.util.List f25432c;

    public C2142g(java.util.List list) {
        super(list);
        this.f25432c = list;
    }

    public C2142g(java.util.List list, java.lang.Object obj) {
        super(list, obj);
        this.f25432c = list;
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(java.lang.Object obj) {
        boolean equals;
        if (this == obj) {
            return true;
        }
        synchronized (this.f25414b) {
            equals = this.f25432c.equals(obj);
        }
        return equals;
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        int hashCode;
        synchronized (this.f25414b) {
            hashCode = this.f25432c.hashCode();
        }
        return hashCode;
    }

    @Override // java.util.List
    public final java.lang.Object get(int i9) {
        java.lang.Object obj;
        synchronized (this.f25414b) {
            obj = this.f25432c.get(i9);
        }
        return obj;
    }

    @Override // java.util.List
    public final java.lang.Object set(int i9, java.lang.Object obj) {
        java.lang.Object obj2;
        synchronized (this.f25414b) {
            obj2 = this.f25432c.set(i9, obj);
        }
        return obj2;
    }

    @Override // java.util.List
    public final void add(int i9, java.lang.Object obj) {
        synchronized (this.f25414b) {
            this.f25432c.add(i9, obj);
        }
    }

    @Override // java.util.List
    public final java.lang.Object remove(int i9) {
        java.lang.Object remove;
        synchronized (this.f25414b) {
            remove = this.f25432c.remove(i9);
        }
        return remove;
    }

    @Override // java.util.List
    public final int indexOf(java.lang.Object obj) {
        int indexOf;
        synchronized (this.f25414b) {
            indexOf = this.f25432c.indexOf(obj);
        }
        return indexOf;
    }

    @Override // java.util.List
    public final int lastIndexOf(java.lang.Object obj) {
        int lastIndexOf;
        synchronized (this.f25414b) {
            lastIndexOf = this.f25432c.lastIndexOf(obj);
        }
        return lastIndexOf;
    }

    @Override // java.util.List
    public final boolean addAll(int i9, java.util.Collection collection) {
        boolean addAll;
        synchronized (this.f25414b) {
            addAll = this.f25432c.addAll(i9, collection);
        }
        return addAll;
    }

    @Override // java.util.List
    public final java.util.ListIterator listIterator() {
        return this.f25432c.listIterator();
    }

    @Override // java.util.List
    public final java.util.ListIterator listIterator(int i9) {
        return this.f25432c.listIterator(i9);
    }

    @Override // java.util.List
    public java.util.List subList(int i9, int i10) {
        j$.util.C2142g c2142g;
        synchronized (this.f25414b) {
            c2142g = new j$.util.C2142g(this.f25432c.subList(i9, i10), this.f25414b);
        }
        return c2142g;
    }

    @Override // java.util.List, j$.util.List
    public final void replaceAll(java.util.function.UnaryOperator unaryOperator) {
        synchronized (this.f25414b) {
            java.util.List list = this.f25432c;
            if (list instanceof j$.util.List) {
                ((j$.util.List) list).replaceAll(unaryOperator);
            } else {
                j$.util.List.CC.$default$replaceAll(list, unaryOperator);
            }
        }
    }

    @Override // java.util.List, j$.util.List
    public final void sort(java.util.Comparator comparator) {
        synchronized (this.f25414b) {
            j$.com.android.tools.r8.a.b0(this.f25432c, comparator);
        }
    }

    private java.lang.Object readResolve() {
        java.util.List list = this.f25432c;
        return list instanceof java.util.RandomAccess ? new j$.util.C2144i(list) : this;
    }
}
