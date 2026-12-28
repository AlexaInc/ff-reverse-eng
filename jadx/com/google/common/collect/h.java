package com.google.common.collect;

import com.google.common.collect.i;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class h extends AbstractCollection implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    private static final Object[] f18295a = new Object[0];

    static abstract class a extends b {

        /* renamed from: a, reason: collision with root package name */
        Object[] f18296a;

        /* renamed from: b, reason: collision with root package name */
        int f18297b;

        /* renamed from: c, reason: collision with root package name */
        boolean f18298c;

        a(int i5) {
            d.b(i5, "initialCapacity");
            this.f18296a = new Object[i5];
            this.f18297b = 0;
        }

        private void d(int i5) {
            Object[] objArr = this.f18296a;
            if (objArr.length < i5) {
                this.f18296a = Arrays.copyOf(objArr, b.a(objArr.length, i5));
                this.f18298c = false;
            } else if (this.f18298c) {
                this.f18296a = (Object[]) objArr.clone();
                this.f18298c = false;
            }
        }

        public b b(Object... objArr) {
            c(objArr, objArr.length);
            return this;
        }

        final void c(Object[] objArr, int i5) {
            q.c(objArr, i5);
            d(this.f18297b + i5);
            System.arraycopy(objArr, 0, this.f18296a, this.f18297b, i5);
            this.f18297b += i5;
        }
    }

    public static abstract class b {
        b() {
        }

        static int a(int i5, int i6) {
            if (i6 < 0) {
                throw new AssertionError("cannot store more than MAX_VALUE elements");
            }
            int i7 = i5 + (i5 >> 1) + 1;
            if (i7 < i6) {
                i7 = Integer.highestOneBit(i6 - 1) << 1;
            }
            if (i7 < 0) {
                return Integer.MAX_VALUE;
            }
            return i7;
        }
    }

    h() {
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    abstract int b(Object[] objArr, int i5);

    Object[] c() {
        return null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public abstract boolean contains(Object obj);

    int d() {
        throw new UnsupportedOperationException();
    }

    int e() {
        throw new UnsupportedOperationException();
    }

    /* renamed from: f */
    public abstract z iterator();

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray() {
        return toArray(f18295a);
    }

    Object writeReplace() {
        return new i.c(toArray());
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        X4.h.h(objArr);
        int size = size();
        if (objArr.length < size) {
            Object[] c5 = c();
            if (c5 != null) {
                return s.a(c5, e(), d(), objArr);
            }
            objArr = q.d(objArr, size);
        } else if (objArr.length > size) {
            objArr[size] = null;
        }
        b(objArr, 0);
        return objArr;
    }
}
