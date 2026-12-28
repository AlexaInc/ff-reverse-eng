package com.google.common.collect;

import com.google.common.collect.j;
import j$.util.Objects;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Map;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class u extends j {

    /* renamed from: h, reason: collision with root package name */
    static final j f18329h = new u(null, new Object[0], 0);
    private static final long serialVersionUID = 0;

    /* renamed from: e, reason: collision with root package name */
    private final transient Object f18330e;

    /* renamed from: f, reason: collision with root package name */
    final transient Object[] f18331f;

    /* renamed from: g, reason: collision with root package name */
    private final transient int f18332g;

    static class a extends k {

        /* renamed from: c, reason: collision with root package name */
        private final transient j f18333c;

        /* renamed from: d, reason: collision with root package name */
        private final transient Object[] f18334d;

        /* renamed from: e, reason: collision with root package name */
        private final transient int f18335e;

        /* renamed from: f, reason: collision with root package name */
        private final transient int f18336f;

        /* renamed from: com.google.common.collect.u$a$a, reason: collision with other inner class name */
        class C0196a extends i {
            C0196a() {
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public int size() {
                return a.this.f18336f;
            }

            @Override // java.util.List
            /* renamed from: v, reason: merged with bridge method [inline-methods] */
            public Map.Entry get(int i5) {
                X4.h.f(i5, a.this.f18336f);
                int i6 = i5 * 2;
                Object obj = a.this.f18334d[a.this.f18335e + i6];
                Objects.requireNonNull(obj);
                Object obj2 = a.this.f18334d[i6 + (a.this.f18335e ^ 1)];
                Objects.requireNonNull(obj2);
                return new AbstractMap.SimpleImmutableEntry(obj, obj2);
            }
        }

        a(j jVar, Object[] objArr, int i5, int i6) {
            this.f18333c = jVar;
            this.f18334d = objArr;
            this.f18335e = i5;
            this.f18336f = i6;
        }

        @Override // com.google.common.collect.h
        int b(Object[] objArr, int i5) {
            return g().b(objArr, i5);
        }

        @Override // com.google.common.collect.h, java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Object value = entry.getValue();
                if (value != null && value.equals(this.f18333c.get(key))) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* renamed from: f */
        public z iterator() {
            return g().iterator();
        }

        @Override // com.google.common.collect.k
        i l() {
            return new C0196a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f18336f;
        }
    }

    static final class b extends k {

        /* renamed from: c, reason: collision with root package name */
        private final transient j f18338c;

        /* renamed from: d, reason: collision with root package name */
        private final transient i f18339d;

        b(j jVar, i iVar) {
            this.f18338c = jVar;
            this.f18339d = iVar;
        }

        @Override // com.google.common.collect.h
        int b(Object[] objArr, int i5) {
            return g().b(objArr, i5);
        }

        @Override // com.google.common.collect.h, java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return this.f18338c.get(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* renamed from: f */
        public z iterator() {
            return g().iterator();
        }

        @Override // com.google.common.collect.k
        public i g() {
            return this.f18339d;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f18338c.size();
        }
    }

    static final class c extends i {

        /* renamed from: c, reason: collision with root package name */
        private final transient Object[] f18340c;

        /* renamed from: d, reason: collision with root package name */
        private final transient int f18341d;

        /* renamed from: e, reason: collision with root package name */
        private final transient int f18342e;

        c(Object[] objArr, int i5, int i6) {
            this.f18340c = objArr;
            this.f18341d = i5;
            this.f18342e = i6;
        }

        @Override // java.util.List
        public Object get(int i5) {
            X4.h.f(i5, this.f18342e);
            Object obj = this.f18340c[(i5 * 2) + this.f18341d];
            Objects.requireNonNull(obj);
            return obj;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f18342e;
        }
    }

    private u(Object obj, Object[] objArr, int i5) {
        this.f18330e = obj;
        this.f18331f = objArr;
        this.f18332g = i5;
    }

    static u n(int i5, Object[] objArr) {
        return o(i5, objArr, null);
    }

    static u o(int i5, Object[] objArr, j.a aVar) {
        if (i5 == 0) {
            return (u) f18329h;
        }
        if (i5 == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            Object obj2 = objArr[1];
            Objects.requireNonNull(obj2);
            d.a(obj, obj2);
            return new u(null, objArr, 1);
        }
        X4.h.j(i5, objArr.length >> 1);
        Object p5 = p(objArr, i5, k.h(i5), 0);
        if (p5 instanceof Object[]) {
            Object[] objArr2 = (Object[]) p5;
            j.a.C0194a c0194a = (j.a.C0194a) objArr2[2];
            if (aVar == null) {
                throw c0194a.a();
            }
            aVar.f18313e = c0194a;
            Object obj3 = objArr2[0];
            int intValue = ((Integer) objArr2[1]).intValue();
            objArr = Arrays.copyOf(objArr, intValue * 2);
            p5 = obj3;
            i5 = intValue;
        }
        return new u(p5, objArr, i5);
    }

    private static Object p(Object[] objArr, int i5, int i6, int i7) {
        j.a.C0194a c0194a = null;
        int i8 = 1;
        if (i5 == 1) {
            Object obj = objArr[i7];
            Objects.requireNonNull(obj);
            Object obj2 = objArr[i7 ^ 1];
            Objects.requireNonNull(obj2);
            d.a(obj, obj2);
            return null;
        }
        int i9 = i6 - 1;
        if (i6 <= 128) {
            byte[] bArr = new byte[i6];
            Arrays.fill(bArr, (byte) -1);
            int i10 = 0;
            for (int i11 = 0; i11 < i5; i11++) {
                int i12 = (i11 * 2) + i7;
                int i13 = (i10 * 2) + i7;
                Object obj3 = objArr[i12];
                Objects.requireNonNull(obj3);
                Object obj4 = objArr[i12 ^ 1];
                Objects.requireNonNull(obj4);
                d.a(obj3, obj4);
                int a5 = g.a(obj3.hashCode());
                while (true) {
                    int i14 = a5 & i9;
                    int i15 = bArr[i14] & 255;
                    if (i15 == 255) {
                        bArr[i14] = (byte) i13;
                        if (i10 < i11) {
                            objArr[i13] = obj3;
                            objArr[i13 ^ 1] = obj4;
                        }
                        i10++;
                    } else {
                        if (obj3.equals(objArr[i15])) {
                            int i16 = i15 ^ 1;
                            Object obj5 = objArr[i16];
                            Objects.requireNonNull(obj5);
                            c0194a = new j.a.C0194a(obj3, obj4, obj5);
                            objArr[i16] = obj4;
                            break;
                        }
                        a5 = i14 + 1;
                    }
                }
            }
            return i10 == i5 ? bArr : new Object[]{bArr, Integer.valueOf(i10), c0194a};
        }
        if (i6 <= 32768) {
            short[] sArr = new short[i6];
            Arrays.fill(sArr, (short) -1);
            int i17 = 0;
            for (int i18 = 0; i18 < i5; i18++) {
                int i19 = (i18 * 2) + i7;
                int i20 = (i17 * 2) + i7;
                Object obj6 = objArr[i19];
                Objects.requireNonNull(obj6);
                Object obj7 = objArr[i19 ^ 1];
                Objects.requireNonNull(obj7);
                d.a(obj6, obj7);
                int a6 = g.a(obj6.hashCode());
                while (true) {
                    int i21 = a6 & i9;
                    int i22 = sArr[i21] & 65535;
                    if (i22 == 65535) {
                        sArr[i21] = (short) i20;
                        if (i17 < i18) {
                            objArr[i20] = obj6;
                            objArr[i20 ^ 1] = obj7;
                        }
                        i17++;
                    } else {
                        if (obj6.equals(objArr[i22])) {
                            int i23 = i22 ^ 1;
                            Object obj8 = objArr[i23];
                            Objects.requireNonNull(obj8);
                            c0194a = new j.a.C0194a(obj6, obj7, obj8);
                            objArr[i23] = obj7;
                            break;
                        }
                        a6 = i21 + 1;
                    }
                }
            }
            return i17 == i5 ? sArr : new Object[]{sArr, Integer.valueOf(i17), c0194a};
        }
        int[] iArr = new int[i6];
        Arrays.fill(iArr, -1);
        int i24 = 0;
        int i25 = 0;
        while (i24 < i5) {
            int i26 = (i24 * 2) + i7;
            int i27 = (i25 * 2) + i7;
            Object obj9 = objArr[i26];
            Objects.requireNonNull(obj9);
            Object obj10 = objArr[i26 ^ i8];
            Objects.requireNonNull(obj10);
            d.a(obj9, obj10);
            int a7 = g.a(obj9.hashCode());
            while (true) {
                int i28 = a7 & i9;
                int i29 = iArr[i28];
                if (i29 == -1) {
                    iArr[i28] = i27;
                    if (i25 < i24) {
                        objArr[i27] = obj9;
                        objArr[i27 ^ 1] = obj10;
                    }
                    i25++;
                } else {
                    if (obj9.equals(objArr[i29])) {
                        int i30 = i29 ^ 1;
                        Object obj11 = objArr[i30];
                        Objects.requireNonNull(obj11);
                        c0194a = new j.a.C0194a(obj9, obj10, obj11);
                        objArr[i30] = obj10;
                        break;
                    }
                    a7 = i28 + 1;
                }
            }
            i24++;
            i8 = 1;
        }
        return i25 == i5 ? iArr : new Object[]{iArr, Integer.valueOf(i25), c0194a};
    }

    static Object q(Object obj, Object[] objArr, int i5, int i6, Object obj2) {
        if (obj2 == null) {
            return null;
        }
        if (i5 == 1) {
            Object obj3 = objArr[i6];
            Objects.requireNonNull(obj3);
            if (!obj3.equals(obj2)) {
                return null;
            }
            Object obj4 = objArr[i6 ^ 1];
            Objects.requireNonNull(obj4);
            return obj4;
        }
        if (obj == null) {
            return null;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            int length = bArr.length - 1;
            int a5 = g.a(obj2.hashCode());
            while (true) {
                int i7 = a5 & length;
                int i8 = bArr[i7] & 255;
                if (i8 == 255) {
                    return null;
                }
                if (obj2.equals(objArr[i8])) {
                    return objArr[i8 ^ 1];
                }
                a5 = i7 + 1;
            }
        } else if (obj instanceof short[]) {
            short[] sArr = (short[]) obj;
            int length2 = sArr.length - 1;
            int a6 = g.a(obj2.hashCode());
            while (true) {
                int i9 = a6 & length2;
                int i10 = sArr[i9] & 65535;
                if (i10 == 65535) {
                    return null;
                }
                if (obj2.equals(objArr[i10])) {
                    return objArr[i10 ^ 1];
                }
                a6 = i9 + 1;
            }
        } else {
            int[] iArr = (int[]) obj;
            int length3 = iArr.length - 1;
            int a7 = g.a(obj2.hashCode());
            while (true) {
                int i11 = a7 & length3;
                int i12 = iArr[i11];
                if (i12 == -1) {
                    return null;
                }
                if (obj2.equals(objArr[i12])) {
                    return objArr[i12 ^ 1];
                }
                a7 = i11 + 1;
            }
        }
    }

    @Override // com.google.common.collect.j
    k e() {
        return new a(this, this.f18331f, 0, this.f18332g);
    }

    @Override // com.google.common.collect.j
    k f() {
        return new b(this, new c(this.f18331f, 0, this.f18332g));
    }

    @Override // com.google.common.collect.j
    h g() {
        return new c(this.f18331f, 1, this.f18332g);
    }

    @Override // com.google.common.collect.j, java.util.Map
    public Object get(Object obj) {
        Object q5 = q(this.f18330e, this.f18331f, this.f18332g, 0, obj);
        if (q5 == null) {
            return null;
        }
        return q5;
    }

    @Override // java.util.Map
    public int size() {
        return this.f18332g;
    }
}
