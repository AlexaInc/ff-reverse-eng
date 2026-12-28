package com.google.common.collect;

import java.util.AbstractSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class w {

    class a extends b {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Set f18350a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Set f18351b;

        /* renamed from: com.google.common.collect.w$a$a, reason: collision with other inner class name */
        class C0197a extends com.google.common.collect.b {

            /* renamed from: c, reason: collision with root package name */
            final Iterator f18352c;

            /* renamed from: d, reason: collision with root package name */
            final Iterator f18353d;

            C0197a() {
                this.f18352c = a.this.f18350a.iterator();
                this.f18353d = a.this.f18351b.iterator();
            }

            @Override // com.google.common.collect.b
            protected Object a() {
                if (this.f18352c.hasNext()) {
                    return this.f18352c.next();
                }
                while (this.f18353d.hasNext()) {
                    Object next = this.f18353d.next();
                    if (!a.this.f18350a.contains(next)) {
                        return next;
                    }
                }
                return b();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Set set, Set set2) {
            super(null);
            this.f18350a = set;
            this.f18351b = set2;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public z iterator() {
            return new C0197a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return this.f18350a.contains(obj) || this.f18351b.contains(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return this.f18350a.isEmpty() && this.f18351b.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            int size = this.f18350a.size();
            Iterator it = this.f18351b.iterator();
            while (it.hasNext()) {
                if (!this.f18350a.contains(it.next())) {
                    size++;
                }
            }
            return size;
        }
    }

    public static abstract class b extends AbstractSet {
        /* synthetic */ b(a aVar) {
            this();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean add(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean addAll(Collection collection) {
            throw new UnsupportedOperationException();
        }

        /* renamed from: b */
        public abstract z iterator();

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean removeAll(Collection collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean retainAll(Collection collection) {
            throw new UnsupportedOperationException();
        }

        private b() {
        }
    }

    static boolean a(Set set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                if (set.size() == set2.size()) {
                    if (set.containsAll(set2)) {
                        return true;
                    }
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    static int b(Set set) {
        Iterator it = set.iterator();
        int i5 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i5 = ~(~(i5 + (next != null ? next.hashCode() : 0)));
        }
        return i5;
    }

    public static b c(Set set, Set set2) {
        X4.h.i(set, "set1");
        X4.h.i(set2, "set2");
        return new a(set, set2);
    }
}
