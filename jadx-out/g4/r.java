package g4;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class r extends g4.n implements java.util.Set {

    /* renamed from: b, reason: collision with root package name */
    private transient g4.q f24168b;

    r() {
    }

    static int f(int i9) {
        int max = java.lang.Math.max(i9, 2);
        if (max >= 751619276) {
            if (max < 1073741824) {
                return 1073741824;
            }
            throw new java.lang.IllegalArgumentException("collection too large");
        }
        int highestOneBit = java.lang.Integer.highestOneBit(max - 1);
        do {
            highestOneBit += highestOneBit;
        } while (highestOneBit * 0.7d < max);
        return highestOneBit;
    }

    public static g4.r j(java.lang.Object obj, java.lang.Object obj2) {
        return l(2, obj, obj2);
    }

    private static g4.r l(int i9, java.lang.Object... objArr) {
        if (i9 == 0) {
            return g4.u.f24175i;
        }
        if (i9 == 1) {
            java.lang.Object obj = objArr[0];
            obj.getClass();
            return new g4.v(obj);
        }
        int f9 = f(i9);
        java.lang.Object[] objArr2 = new java.lang.Object[f9];
        int i10 = f9 - 1;
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < i9; i13++) {
            java.lang.Object obj2 = objArr[i13];
            if (obj2 == null) {
                throw new java.lang.NullPointerException("at index " + i13);
            }
            int hashCode = obj2.hashCode();
            int a9 = g4.m.a(hashCode);
            while (true) {
                int i14 = a9 & i10;
                java.lang.Object obj3 = objArr2[i14];
                if (obj3 == null) {
                    objArr[i12] = obj2;
                    objArr2[i14] = obj2;
                    i11 += hashCode;
                    i12++;
                    break;
                }
                if (!obj3.equals(obj2)) {
                    a9++;
                }
            }
        }
        java.util.Arrays.fill(objArr, i12, i9, (java.lang.Object) null);
        if (i12 == 1) {
            java.lang.Object obj4 = objArr[0];
            obj4.getClass();
            return new g4.v(obj4);
        }
        if (f(i12) < f9 / 2) {
            return l(i12, objArr);
        }
        if (i12 <= 0) {
            objArr = java.util.Arrays.copyOf(objArr, i12);
        }
        return new g4.u(objArr, i11, objArr2, i10, i12);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof g4.r) && k() && ((g4.r) obj).k() && hashCode() != obj.hashCode()) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (obj instanceof java.util.Set) {
            java.util.Set set = (java.util.Set) obj;
            try {
                if (size() == set.size()) {
                    return containsAll(set);
                }
            } catch (java.lang.ClassCastException | java.lang.NullPointerException unused) {
            }
        }
        return false;
    }

    public final g4.q g() {
        g4.q qVar = this.f24168b;
        if (qVar != null) {
            return qVar;
        }
        g4.q h9 = h();
        this.f24168b = h9;
        return h9;
    }

    g4.q h() {
        java.lang.Object[] array = toArray();
        int i9 = g4.q.f24167c;
        return g4.q.g(array, array.length);
    }

    @Override // java.util.Collection, java.util.Set
    public abstract int hashCode();

    boolean k() {
        return false;
    }
}
