package com.google.common.collect;

import j$.util.Objects;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Set;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class k extends h implements Set {

    /* renamed from: b, reason: collision with root package name */
    private transient i f18319b;

    private static class a implements Serializable {
        private static final long serialVersionUID = 0;

        /* renamed from: a, reason: collision with root package name */
        final Object[] f18320a;

        a(Object[] objArr) {
            this.f18320a = objArr;
        }

        Object readResolve() {
            return k.k(this.f18320a);
        }
    }

    k() {
    }

    static int h(int i5) {
        int max = Math.max(i5, 2);
        if (max >= 751619276) {
            X4.h.e(max < 1073741824, "collection too large");
            return 1073741824;
        }
        int highestOneBit = Integer.highestOneBit(max - 1) << 1;
        while (highestOneBit * 0.7d < max) {
            highestOneBit <<= 1;
        }
        return highestOneBit;
    }

    private static k j(int i5, Object... objArr) {
        if (i5 == 0) {
            return n();
        }
        if (i5 == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return p(obj);
        }
        int h5 = h(i5);
        Object[] objArr2 = new Object[h5];
        int i6 = h5 - 1;
        int i7 = 0;
        int i8 = 0;
        for (int i9 = 0; i9 < i5; i9++) {
            Object a5 = q.a(objArr[i9], i9);
            int hashCode = a5.hashCode();
            int a6 = g.a(hashCode);
            while (true) {
                int i10 = a6 & i6;
                Object obj2 = objArr2[i10];
                if (obj2 == null) {
                    objArr[i8] = a5;
                    objArr2[i10] = a5;
                    i7 += hashCode;
                    i8++;
                    break;
                }
                if (obj2.equals(a5)) {
                    break;
                }
                a6++;
            }
        }
        Arrays.fill(objArr, i8, i5, (Object) null);
        if (i8 == 1) {
            Object obj3 = objArr[0];
            Objects.requireNonNull(obj3);
            return new x(obj3);
        }
        if (h(i8) < h5 / 2) {
            return j(i8, objArr);
        }
        if (s(i8, objArr.length)) {
            objArr = Arrays.copyOf(objArr, i8);
        }
        return new v(objArr, i7, objArr2, i6, i8);
    }

    public static k k(Object[] objArr) {
        int length = objArr.length;
        return length != 0 ? length != 1 ? j(objArr.length, (Object[]) objArr.clone()) : p(objArr[0]) : n();
    }

    public static k n() {
        return v.f18344i;
    }

    public static k p(Object obj) {
        return new x(obj);
    }

    public static k q(Object obj, Object obj2, Object obj3) {
        return j(3, obj, obj2, obj3);
    }

    public static k r(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object... objArr) {
        X4.h.e(objArr.length <= 2147483641, "the total number of elements must fit in an int");
        int length = objArr.length + 6;
        Object[] objArr2 = new Object[length];
        objArr2[0] = obj;
        objArr2[1] = obj2;
        objArr2[2] = obj3;
        objArr2[3] = obj4;
        objArr2[4] = obj5;
        objArr2[5] = obj6;
        System.arraycopy(objArr, 0, objArr2, 6, objArr.length);
        return j(length, objArr2);
    }

    private static boolean s(int i5, int i6) {
        return i5 < (i6 >> 1) + (i6 >> 2);
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof k) && m() && ((k) obj).m() && hashCode() != obj.hashCode()) {
            return false;
        }
        return w.a(this, obj);
    }

    @Override // com.google.common.collect.h
    /* renamed from: f */
    public abstract z iterator();

    public i g() {
        i iVar = this.f18319b;
        if (iVar != null) {
            return iVar;
        }
        i l5 = l();
        this.f18319b = l5;
        return l5;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return w.b(this);
    }

    i l() {
        return i.g(toArray());
    }

    boolean m() {
        return false;
    }

    @Override // com.google.common.collect.h
    Object writeReplace() {
        return new a(toArray());
    }
}
