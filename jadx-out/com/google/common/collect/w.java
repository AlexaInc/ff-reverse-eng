package com.google.common.collect;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class w {

    class a extends com.google.common.collect.w.b {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ java.util.Set f21433a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ java.util.Set f21434b;

        /* renamed from: com.google.common.collect.w$a$a, reason: collision with other inner class name */
        class C0265a extends com.google.common.collect.b {

            /* renamed from: c, reason: collision with root package name */
            final java.util.Iterator f21435c;

            /* renamed from: d, reason: collision with root package name */
            final java.util.Iterator f21436d;

            C0265a() {
                this.f21435c = com.google.common.collect.w.a.this.f21433a.iterator();
                this.f21436d = com.google.common.collect.w.a.this.f21434b.iterator();
            }

            @Override // com.google.common.collect.b
            protected java.lang.Object a() {
                if (this.f21435c.hasNext()) {
                    return this.f21435c.next();
                }
                while (this.f21436d.hasNext()) {
                    java.lang.Object next = this.f21436d.next();
                    if (!com.google.common.collect.w.a.this.f21433a.contains(next)) {
                        return next;
                    }
                }
                return b();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(java.util.Set set, java.util.Set set2) {
            super(null);
            this.f21433a = set;
            this.f21434b = set2;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public com.google.common.collect.z iterator() {
            return new com.google.common.collect.w.a.C0265a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(java.lang.Object obj) {
            return this.f21433a.contains(obj) || this.f21434b.contains(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return this.f21433a.isEmpty() && this.f21434b.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            int size = this.f21433a.size();
            java.util.Iterator it = this.f21434b.iterator();
            while (it.hasNext()) {
                if (!this.f21433a.contains(it.next())) {
                    size++;
                }
            }
            return size;
        }
    }

    public static abstract class b extends java.util.AbstractSet {
        /* synthetic */ b(com.google.common.collect.w.a aVar) {
            this();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean add(java.lang.Object obj) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean addAll(java.util.Collection collection) {
            throw new java.lang.UnsupportedOperationException();
        }

        /* renamed from: b */
        public abstract com.google.common.collect.z iterator();

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(java.lang.Object obj) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean removeAll(java.util.Collection collection) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean retainAll(java.util.Collection collection) {
            throw new java.lang.UnsupportedOperationException();
        }

        private b() {
        }
    }

    static boolean a(java.util.Set set, java.lang.Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof java.util.Set) {
            java.util.Set set2 = (java.util.Set) obj;
            try {
                if (set.size() == set2.size()) {
                    if (set.containsAll(set2)) {
                        return true;
                    }
                }
            } catch (java.lang.ClassCastException | java.lang.NullPointerException unused) {
            }
        }
        return false;
    }

    static int b(java.util.Set set) {
        java.util.Iterator it = set.iterator();
        int i9 = 0;
        while (it.hasNext()) {
            java.lang.Object next = it.next();
            i9 = ~(~(i9 + (next != null ? next.hashCode() : 0)));
        }
        return i9;
    }

    public static com.google.common.collect.w.b c(java.util.Set set, java.util.Set set2) {
        X4.h.i(set, "set1");
        X4.h.i(set2, "set2");
        return new com.google.common.collect.w.a(set, set2);
    }
}
