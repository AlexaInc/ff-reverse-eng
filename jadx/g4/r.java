package g4;

import java.util.Arrays;
import java.util.Set;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class r extends n implements Set {

    /* renamed from: b, reason: collision with root package name */
    private transient q f18968b;

    r() {
    }

    static int f(int i5) {
        int max = Math.max(i5, 2);
        if (max >= 751619276) {
            if (max < 1073741824) {
                return 1073741824;
            }
            throw new IllegalArgumentException("collection too large");
        }
        int highestOneBit = Integer.highestOneBit(max - 1);
        do {
            highestOneBit += highestOneBit;
        } while (highestOneBit * 0.7d < max);
        return highestOneBit;
    }

    public static r j(Object obj, Object obj2) {
        return l(2, obj, obj2);
    }

    private static r l(int i5, Object... objArr) {
        if (i5 == 0) {
            return u.f18975i;
        }
        if (i5 == 1) {
            Object obj = objArr[0];
            obj.getClass();
            return new v(obj);
        }
        int f5 = f(i5);
        Object[] objArr2 = new Object[f5];
        int i6 = f5 - 1;
        int i7 = 0;
        int i8 = 0;
        for (int i9 = 0; i9 < i5; i9++) {
            Object obj2 = objArr[i9];
            if (obj2 == null) {
                throw new NullPointerException("at index " + i9);
            }
            int hashCode = obj2.hashCode();
            int a5 = m.a(hashCode);
            while (true) {
                int i10 = a5 & i6;
                Object obj3 = objArr2[i10];
                if (obj3 == null) {
                    objArr[i8] = obj2;
                    objArr2[i10] = obj2;
                    i7 += hashCode;
                    i8++;
                    break;
                }
                if (!obj3.equals(obj2)) {
                    a5++;
                }
            }
        }
        Arrays.fill(objArr, i8, i5, (Object) null);
        if (i8 == 1) {
            Object obj4 = objArr[0];
            obj4.getClass();
            return new v(obj4);
        }
        if (f(i8) < f5 / 2) {
            return l(i8, objArr);
        }
        if (i8 <= 0) {
            objArr = Arrays.copyOf(objArr, i8);
        }
        return new u(objArr, i7, objArr2, i6, i8);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof r) && k() && ((r) obj).k() && hashCode() != obj.hashCode()) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            try {
                if (size() == set.size()) {
                    return containsAll(set);
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    public final q g() {
        q qVar = this.f18968b;
        if (qVar != null) {
            return qVar;
        }
        q h5 = h();
        this.f18968b = h5;
        return h5;
    }

    q h() {
        Object[] array = toArray();
        int i5 = q.f18967c;
        return q.g(array, array.length);
    }

    @Override // java.util.Collection, java.util.Set
    public abstract int hashCode();

    boolean k() {
        return false;
    }
}
