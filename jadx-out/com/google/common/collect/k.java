package com.google.common.collect;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class k extends com.google.common.collect.h implements java.util.Set {

    /* renamed from: b, reason: collision with root package name */
    private transient com.google.common.collect.i f21402b;

    private static class a implements java.io.Serializable {
        private static final long serialVersionUID = 0;

        /* renamed from: a, reason: collision with root package name */
        final java.lang.Object[] f21403a;

        a(java.lang.Object[] objArr) {
            this.f21403a = objArr;
        }

        java.lang.Object readResolve() {
            return com.google.common.collect.k.k(this.f21403a);
        }
    }

    k() {
    }

    static int h(int i9) {
        int max = java.lang.Math.max(i9, 2);
        if (max >= 751619276) {
            X4.h.e(max < 1073741824, "collection too large");
            return 1073741824;
        }
        int highestOneBit = java.lang.Integer.highestOneBit(max - 1) << 1;
        while (highestOneBit * 0.7d < max) {
            highestOneBit <<= 1;
        }
        return highestOneBit;
    }

    private static com.google.common.collect.k j(int i9, java.lang.Object... objArr) {
        if (i9 == 0) {
            return n();
        }
        if (i9 == 1) {
            java.lang.Object obj = objArr[0];
            j$.util.Objects.requireNonNull(obj);
            return p(obj);
        }
        int h9 = h(i9);
        java.lang.Object[] objArr2 = new java.lang.Object[h9];
        int i10 = h9 - 1;
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < i9; i13++) {
            java.lang.Object a9 = com.google.common.collect.q.a(objArr[i13], i13);
            int hashCode = a9.hashCode();
            int a10 = com.google.common.collect.g.a(hashCode);
            while (true) {
                int i14 = a10 & i10;
                java.lang.Object obj2 = objArr2[i14];
                if (obj2 == null) {
                    objArr[i12] = a9;
                    objArr2[i14] = a9;
                    i11 += hashCode;
                    i12++;
                    break;
                }
                if (obj2.equals(a9)) {
                    break;
                }
                a10++;
            }
        }
        java.util.Arrays.fill(objArr, i12, i9, (java.lang.Object) null);
        if (i12 == 1) {
            java.lang.Object obj3 = objArr[0];
            j$.util.Objects.requireNonNull(obj3);
            return new com.google.common.collect.x(obj3);
        }
        if (h(i12) < h9 / 2) {
            return j(i12, objArr);
        }
        if (s(i12, objArr.length)) {
            objArr = java.util.Arrays.copyOf(objArr, i12);
        }
        return new com.google.common.collect.v(objArr, i11, objArr2, i10, i12);
    }

    public static com.google.common.collect.k k(java.lang.Object[] objArr) {
        int length = objArr.length;
        return length != 0 ? length != 1 ? j(objArr.length, (java.lang.Object[]) objArr.clone()) : p(objArr[0]) : n();
    }

    public static com.google.common.collect.k n() {
        return com.google.common.collect.v.f21427i;
    }

    public static com.google.common.collect.k p(java.lang.Object obj) {
        return new com.google.common.collect.x(obj);
    }

    public static com.google.common.collect.k q(java.lang.Object obj, java.lang.Object obj2, java.lang.Object obj3) {
        return j(3, obj, obj2, obj3);
    }

    public static com.google.common.collect.k r(java.lang.Object obj, java.lang.Object obj2, java.lang.Object obj3, java.lang.Object obj4, java.lang.Object obj5, java.lang.Object obj6, java.lang.Object... objArr) {
        X4.h.e(objArr.length <= 2147483641, "the total number of elements must fit in an int");
        int length = objArr.length + 6;
        java.lang.Object[] objArr2 = new java.lang.Object[length];
        objArr2[0] = obj;
        objArr2[1] = obj2;
        objArr2[2] = obj3;
        objArr2[3] = obj4;
        objArr2[4] = obj5;
        objArr2[5] = obj6;
        java.lang.System.arraycopy(objArr, 0, objArr2, 6, objArr.length);
        return j(length, objArr2);
    }

    private static boolean s(int i9, int i10) {
        return i9 < (i10 >> 1) + (i10 >> 2);
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof com.google.common.collect.k) && m() && ((com.google.common.collect.k) obj).m() && hashCode() != obj.hashCode()) {
            return false;
        }
        return com.google.common.collect.w.a(this, obj);
    }

    @Override // com.google.common.collect.h
    /* renamed from: f */
    public abstract com.google.common.collect.z iterator();

    public com.google.common.collect.i g() {
        com.google.common.collect.i iVar = this.f21402b;
        if (iVar != null) {
            return iVar;
        }
        com.google.common.collect.i l9 = l();
        this.f21402b = l9;
        return l9;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return com.google.common.collect.w.b(this);
    }

    com.google.common.collect.i l() {
        return com.google.common.collect.i.g(toArray());
    }

    boolean m() {
        return false;
    }

    @Override // com.google.common.collect.h
    java.lang.Object writeReplace() {
        return new com.google.common.collect.k.a(toArray());
    }
}
