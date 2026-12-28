package com.google.common.collect;

import com.google.common.collect.h;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class i extends h implements List, RandomAccess {

    /* renamed from: b, reason: collision with root package name */
    private static final A f18299b = new b(t.f18326e, 0);

    public static final class a extends h.a {
        public a() {
            this(4);
        }

        public a e(Object... objArr) {
            super.b(objArr);
            return this;
        }

        public i f() {
            this.f18298c = true;
            return i.h(this.f18296a, this.f18297b);
        }

        a(int i5) {
            super(i5);
        }
    }

    static class b extends AbstractC1450a {

        /* renamed from: c, reason: collision with root package name */
        private final i f18300c;

        b(i iVar, int i5) {
            super(iVar.size(), i5);
            this.f18300c = iVar;
        }

        @Override // com.google.common.collect.AbstractC1450a
        protected Object a(int i5) {
            return this.f18300c.get(i5);
        }
    }

    static class c implements Serializable {
        private static final long serialVersionUID = 0;

        /* renamed from: a, reason: collision with root package name */
        final Object[] f18301a;

        c(Object[] objArr) {
            this.f18301a = objArr;
        }

        Object readResolve() {
            return i.k(this.f18301a);
        }
    }

    class d extends i {

        /* renamed from: c, reason: collision with root package name */
        final transient int f18302c;

        /* renamed from: d, reason: collision with root package name */
        final transient int f18303d;

        d(int i5, int i6) {
            this.f18302c = i5;
            this.f18303d = i6;
        }

        @Override // com.google.common.collect.h
        Object[] c() {
            return i.this.c();
        }

        @Override // com.google.common.collect.h
        int d() {
            return i.this.e() + this.f18302c + this.f18303d;
        }

        @Override // com.google.common.collect.h
        int e() {
            return i.this.e() + this.f18302c;
        }

        @Override // java.util.List
        public Object get(int i5) {
            X4.h.f(i5, this.f18303d);
            return i.this.get(i5 + this.f18302c);
        }

        @Override // com.google.common.collect.i, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return super.iterator();
        }

        @Override // com.google.common.collect.i, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator() {
            return super.listIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f18303d;
        }

        @Override // com.google.common.collect.i, java.util.List
        /* renamed from: t, reason: merged with bridge method [inline-methods] */
        public i subList(int i5, int i6) {
            X4.h.l(i5, i6, this.f18303d);
            i iVar = i.this;
            int i7 = this.f18302c;
            return iVar.subList(i5 + i7, i6 + i7);
        }

        @Override // com.google.common.collect.i, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator(int i5) {
            return super.listIterator(i5);
        }
    }

    i() {
    }

    static i g(Object[] objArr) {
        return h(objArr, objArr.length);
    }

    static i h(Object[] objArr, int i5) {
        return i5 == 0 ? n() : new t(objArr, i5);
    }

    private static i j(Object... objArr) {
        return g(q.b(objArr));
    }

    public static i k(Object[] objArr) {
        return objArr.length == 0 ? n() : j((Object[]) objArr.clone());
    }

    public static i n() {
        return t.f18326e;
    }

    public static i p(Object obj, Object obj2) {
        return j(obj, obj2);
    }

    public static i q(Object obj, Object obj2, Object obj3) {
        return j(obj, obj2, obj3);
    }

    public static i r(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
        return j(obj, obj2, obj3, obj4, obj5, obj6, obj7);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static i s(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object... objArr) {
        X4.h.e(objArr.length <= 2147483635, "the total number of elements must fit in an int");
        Object[] objArr2 = new Object[objArr.length + 12];
        objArr2[0] = obj;
        objArr2[1] = obj2;
        objArr2[2] = obj3;
        objArr2[3] = obj4;
        objArr2[4] = obj5;
        objArr2[5] = obj6;
        objArr2[6] = obj7;
        objArr2[7] = obj8;
        objArr2[8] = obj9;
        objArr2[9] = obj10;
        objArr2[10] = obj11;
        objArr2[11] = obj12;
        System.arraycopy(objArr, 0, objArr2, 12, objArr.length);
        return j(objArr2);
    }

    @Override // java.util.List
    public final void add(int i5, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final boolean addAll(int i5, Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.h
    int b(Object[] objArr, int i5) {
        int size = size();
        for (int i6 = 0; i6 < size; i6++) {
            objArr[i5 + i6] = get(i6);
        }
        return i5 + size;
    }

    @Override // com.google.common.collect.h, java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        return m.a(this, obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public z iterator() {
        return listIterator();
    }

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        int size = size();
        int i5 = 1;
        for (int i6 = 0; i6 < size; i6++) {
            i5 = ~(~((i5 * 31) + get(i6).hashCode()));
        }
        return i5;
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        return m.b(this, obj);
    }

    @Override // java.util.List
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public A listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        return m.d(this, obj);
    }

    @Override // java.util.List
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public A listIterator(int i5) {
        X4.h.j(i5, size());
        return isEmpty() ? f18299b : new b(this, i5);
    }

    @Override // java.util.List
    public final Object remove(int i5) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final Object set(int i5, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    /* renamed from: t */
    public i subList(int i5, int i6) {
        X4.h.l(i5, i6, size());
        int i7 = i6 - i5;
        return i7 == size() ? this : i7 == 0 ? n() : u(i5, i6);
    }

    i u(int i5, int i6) {
        return new d(i5, i6 - i5);
    }

    @Override // com.google.common.collect.h
    Object writeReplace() {
        return new c(toArray());
    }
}
