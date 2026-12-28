package k4;

import j$.util.Objects;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class X extends AbstractMap implements Serializable {

    /* renamed from: j, reason: collision with root package name */
    private static final Object f20273j = new Object();

    /* renamed from: a, reason: collision with root package name */
    private transient Object f20274a;

    /* renamed from: b, reason: collision with root package name */
    transient int[] f20275b;

    /* renamed from: c, reason: collision with root package name */
    transient Object[] f20276c;

    /* renamed from: d, reason: collision with root package name */
    transient Object[] f20277d;

    /* renamed from: e, reason: collision with root package name */
    private transient int f20278e;

    /* renamed from: f, reason: collision with root package name */
    private transient int f20279f;

    /* renamed from: g, reason: collision with root package name */
    private transient Set f20280g;

    /* renamed from: h, reason: collision with root package name */
    private transient Set f20281h;

    /* renamed from: i, reason: collision with root package name */
    private transient Collection f20282i;

    X(int i5) {
        u(12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int A() {
        return (1 << (this.f20278e & 31)) - 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int B(Object obj) {
        if (w()) {
            return -1;
        }
        int a5 = Z.a(obj);
        int A5 = A();
        Object obj2 = this.f20274a;
        Objects.requireNonNull(obj2);
        int c5 = Y.c(obj2, a5 & A5);
        if (c5 != 0) {
            int i5 = ~A5;
            int i6 = a5 & i5;
            do {
                int i7 = c5 - 1;
                int i8 = c()[i7];
                if ((i8 & i5) == i6 && AbstractC1854p.a(obj, d()[i7])) {
                    return i7;
                }
                c5 = i8 & A5;
            } while (c5 != 0);
        }
        return -1;
    }

    private final int C(int i5, int i6, int i7, int i8) {
        int i9 = i6 - 1;
        Object d5 = Y.d(i6);
        if (i8 != 0) {
            Y.e(d5, i7 & i9, i8 + 1);
        }
        Object obj = this.f20274a;
        Objects.requireNonNull(obj);
        int[] c5 = c();
        for (int i10 = 0; i10 <= i5; i10++) {
            int c6 = Y.c(obj, i10);
            while (c6 != 0) {
                int i11 = c6 - 1;
                int i12 = c5[i11];
                int i13 = ((~i5) & i12) | i10;
                int i14 = i13 & i9;
                int c7 = Y.c(d5, i14);
                Y.e(d5, i14, c6);
                c5[i11] = ((~i9) & i13) | (c7 & i9);
                c6 = i12 & i5;
            }
        }
        this.f20274a = d5;
        E(i9);
        return i9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object D(Object obj) {
        if (!w()) {
            int A5 = A();
            Object obj2 = this.f20274a;
            Objects.requireNonNull(obj2);
            int b5 = Y.b(obj, null, A5, obj2, c(), d(), null);
            if (b5 != -1) {
                Object obj3 = e()[b5];
                v(b5, A5);
                this.f20279f--;
                t();
                return obj3;
            }
        }
        return f20273j;
    }

    private final void E(int i5) {
        this.f20278e = ((32 - Integer.numberOfLeadingZeros(i5)) & 31) | (this.f20278e & (-32));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int[] c() {
        int[] iArr = this.f20275b;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object[] d() {
        Object[] objArr = this.f20276c;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object[] e() {
        Object[] objArr = this.f20277d;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    static /* synthetic */ Object l(X x5, int i5) {
        return x5.d()[i5];
    }

    static /* synthetic */ Object n(X x5) {
        Object obj = x5.f20274a;
        Objects.requireNonNull(obj);
        return obj;
    }

    static /* synthetic */ Object o(X x5, int i5) {
        return x5.e()[i5];
    }

    static /* synthetic */ void s(X x5, int i5, Object obj) {
        x5.e()[i5] = obj;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        if (w()) {
            return;
        }
        t();
        Map q5 = q();
        if (q5 != null) {
            this.f20278e = G0.a(size(), 3, 1073741823);
            q5.clear();
            this.f20274a = null;
            this.f20279f = 0;
            return;
        }
        Arrays.fill(d(), 0, this.f20279f, (Object) null);
        Arrays.fill(e(), 0, this.f20279f, (Object) null);
        Object obj = this.f20274a;
        Objects.requireNonNull(obj);
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
        Arrays.fill(c(), 0, this.f20279f, 0);
        this.f20279f = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map q5 = q();
        return q5 != null ? q5.containsKey(obj) : B(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        Map q5 = q();
        if (q5 != null) {
            return q5.containsValue(obj);
        }
        for (int i5 = 0; i5 < this.f20279f; i5++) {
            if (AbstractC1854p.a(obj, e()[i5])) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        Set set = this.f20281h;
        if (set != null) {
            return set;
        }
        Q q5 = new Q(this);
        this.f20281h = q5;
        return q5;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Map q5 = q();
        if (q5 != null) {
            return q5.get(obj);
        }
        int B5 = B(obj);
        if (B5 == -1) {
            return null;
        }
        return e()[B5];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    final int j() {
        return isEmpty() ? -1 : 0;
    }

    final int k(int i5) {
        int i6 = i5 + 1;
        if (i6 < this.f20279f) {
            return i6;
        }
        return -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        Set set = this.f20280g;
        if (set != null) {
            return set;
        }
        U u5 = new U(this);
        this.f20280g = u5;
        return u5;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        int min;
        if (w()) {
            r.e(w(), "Arrays already allocated");
            int i5 = this.f20278e;
            int max = Math.max(i5 + 1, 2);
            int highestOneBit = Integer.highestOneBit(max);
            if (max > highestOneBit && (highestOneBit = highestOneBit + highestOneBit) <= 0) {
                highestOneBit = 1073741824;
            }
            int max2 = Math.max(4, highestOneBit);
            this.f20274a = Y.d(max2);
            E(max2 - 1);
            this.f20275b = new int[i5];
            this.f20276c = new Object[i5];
            this.f20277d = new Object[i5];
        }
        Map q5 = q();
        if (q5 != null) {
            return q5.put(obj, obj2);
        }
        int[] c5 = c();
        Object[] d5 = d();
        Object[] e5 = e();
        int i6 = this.f20279f;
        int i7 = i6 + 1;
        int a5 = Z.a(obj);
        int A5 = A();
        int i8 = a5 & A5;
        Object obj3 = this.f20274a;
        Objects.requireNonNull(obj3);
        int c6 = Y.c(obj3, i8);
        if (c6 != 0) {
            int i9 = ~A5;
            int i10 = a5 & i9;
            int i11 = 0;
            while (true) {
                int i12 = c6 - 1;
                int i13 = c5[i12];
                int i14 = i13 & i9;
                if (i14 == i10 && AbstractC1854p.a(obj, d5[i12])) {
                    Object obj4 = e5[i12];
                    e5[i12] = obj2;
                    return obj4;
                }
                int i15 = i13 & A5;
                i11++;
                if (i15 != 0) {
                    c6 = i15;
                } else {
                    if (i11 >= 9) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap(A() + 1, 1.0f);
                        int j5 = j();
                        while (j5 >= 0) {
                            linkedHashMap.put(d()[j5], e()[j5]);
                            j5 = k(j5);
                        }
                        this.f20274a = linkedHashMap;
                        this.f20275b = null;
                        this.f20276c = null;
                        this.f20277d = null;
                        t();
                        return linkedHashMap.put(obj, obj2);
                    }
                    if (i7 > A5) {
                        A5 = C(A5, Y.a(A5), a5, i6);
                    } else {
                        c5[i12] = (i7 & A5) | i14;
                    }
                }
            }
        } else if (i7 > A5) {
            A5 = C(A5, Y.a(A5), a5, i6);
        } else {
            Object obj5 = this.f20274a;
            Objects.requireNonNull(obj5);
            Y.e(obj5, i8, i7);
        }
        int length = c().length;
        if (i7 > length && (min = Math.min(1073741823, (Math.max(1, length >>> 1) + length) | 1)) != length) {
            this.f20275b = Arrays.copyOf(c(), min);
            this.f20276c = Arrays.copyOf(d(), min);
            this.f20277d = Arrays.copyOf(e(), min);
        }
        c()[i6] = (~A5) & a5;
        d()[i6] = obj;
        e()[i6] = obj2;
        this.f20279f = i7;
        t();
        return null;
    }

    final Map q() {
        Object obj = this.f20274a;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        Map q5 = q();
        if (q5 != null) {
            return q5.remove(obj);
        }
        Object D5 = D(obj);
        if (D5 == f20273j) {
            return null;
        }
        return D5;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        Map q5 = q();
        return q5 != null ? q5.size() : this.f20279f;
    }

    final void t() {
        this.f20278e += 32;
    }

    final void u(int i5) {
        this.f20278e = G0.a(i5, 1, 1073741823);
    }

    final void v(int i5, int i6) {
        Object obj = this.f20274a;
        Objects.requireNonNull(obj);
        int[] c5 = c();
        Object[] d5 = d();
        Object[] e5 = e();
        int size = size();
        int i7 = size - 1;
        if (i5 >= i7) {
            d5[i5] = null;
            e5[i5] = null;
            c5[i5] = 0;
            return;
        }
        int i8 = i5 + 1;
        Object obj2 = d5[i7];
        d5[i5] = obj2;
        e5[i5] = e5[i7];
        d5[i7] = null;
        e5[i7] = null;
        c5[i5] = c5[i7];
        c5[i7] = 0;
        int a5 = Z.a(obj2) & i6;
        int c6 = Y.c(obj, a5);
        if (c6 == size) {
            Y.e(obj, a5, i8);
            return;
        }
        while (true) {
            int i9 = c6 - 1;
            int i10 = c5[i9];
            int i11 = i10 & i6;
            if (i11 == size) {
                c5[i9] = (i10 & (~i6)) | (i6 & i8);
                return;
            }
            c6 = i11;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        Collection collection = this.f20282i;
        if (collection != null) {
            return collection;
        }
        W w5 = new W(this);
        this.f20282i = w5;
        return w5;
    }

    final boolean w() {
        return this.f20274a == null;
    }
}
