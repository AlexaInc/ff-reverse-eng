package com.google.common.collect;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class h extends java.util.AbstractCollection implements java.io.Serializable {

    /* renamed from: a, reason: collision with root package name */
    private static final java.lang.Object[] f21378a = new java.lang.Object[0];

    static abstract class a extends com.google.common.collect.h.b {

        /* renamed from: a, reason: collision with root package name */
        java.lang.Object[] f21379a;

        /* renamed from: b, reason: collision with root package name */
        int f21380b;

        /* renamed from: c, reason: collision with root package name */
        boolean f21381c;

        a(int i9) {
            com.google.common.collect.d.b(i9, "initialCapacity");
            this.f21379a = new java.lang.Object[i9];
            this.f21380b = 0;
        }

        private void d(int i9) {
            java.lang.Object[] objArr = this.f21379a;
            if (objArr.length < i9) {
                this.f21379a = java.util.Arrays.copyOf(objArr, com.google.common.collect.h.b.a(objArr.length, i9));
                this.f21381c = false;
            } else if (this.f21381c) {
                this.f21379a = (java.lang.Object[]) objArr.clone();
                this.f21381c = false;
            }
        }

        public com.google.common.collect.h.b b(java.lang.Object... objArr) {
            c(objArr, objArr.length);
            return this;
        }

        final void c(java.lang.Object[] objArr, int i9) {
            com.google.common.collect.q.c(objArr, i9);
            d(this.f21380b + i9);
            java.lang.System.arraycopy(objArr, 0, this.f21379a, this.f21380b, i9);
            this.f21380b += i9;
        }
    }

    public static abstract class b {
        b() {
        }

        static int a(int i9, int i10) {
            if (i10 < 0) {
                throw new java.lang.AssertionError("cannot store more than MAX_VALUE elements");
            }
            int i11 = i9 + (i9 >> 1) + 1;
            if (i11 < i10) {
                i11 = java.lang.Integer.highestOneBit(i10 - 1) << 1;
            }
            return i11 < 0 ? com.google.protobuf.Reader.READ_DONE : i11;
        }
    }

    h() {
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(java.lang.Object obj) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(java.util.Collection collection) {
        throw new java.lang.UnsupportedOperationException();
    }

    abstract int b(java.lang.Object[] objArr, int i9);

    java.lang.Object[] c() {
        return null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public abstract boolean contains(java.lang.Object obj);

    int d() {
        throw new java.lang.UnsupportedOperationException();
    }

    int e() {
        throw new java.lang.UnsupportedOperationException();
    }

    /* renamed from: f */
    public abstract com.google.common.collect.z iterator();

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(java.lang.Object obj) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(java.util.Collection collection) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(java.util.Collection collection) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final java.lang.Object[] toArray() {
        return toArray(f21378a);
    }

    java.lang.Object writeReplace() {
        return new com.google.common.collect.i.c(toArray());
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final java.lang.Object[] toArray(java.lang.Object[] objArr) {
        X4.h.h(objArr);
        int size = size();
        if (objArr.length < size) {
            java.lang.Object[] c9 = c();
            if (c9 != null) {
                return com.google.common.collect.s.a(c9, e(), d(), objArr);
            }
            objArr = com.google.common.collect.q.d(objArr, size);
        } else if (objArr.length > size) {
            objArr[size] = null;
        }
        b(objArr, 0);
        return objArr;
    }
}
