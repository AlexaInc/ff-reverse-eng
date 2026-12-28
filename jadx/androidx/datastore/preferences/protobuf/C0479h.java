package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.k0;
import java.util.List;

/* renamed from: androidx.datastore.preferences.protobuf.h, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C0479h implements X {

    /* renamed from: a, reason: collision with root package name */
    private final AbstractC0478g f6540a;

    /* renamed from: b, reason: collision with root package name */
    private int f6541b;

    /* renamed from: c, reason: collision with root package name */
    private int f6542c;

    /* renamed from: d, reason: collision with root package name */
    private int f6543d = 0;

    /* renamed from: androidx.datastore.preferences.protobuf.h$a */
    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f6544a;

        static {
            int[] iArr = new int[k0.b.values().length];
            f6544a = iArr;
            try {
                iArr[k0.b.f6597j.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6544a[k0.b.f6601w.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6544a[k0.b.f6590c.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6544a[k0.b.f6603y.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f6544a[k0.b.f6596i.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f6544a[k0.b.f6595h.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f6544a[k0.b.f6591d.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f6544a[k0.b.f6594g.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f6544a[k0.b.f6592e.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f6544a[k0.b.f6600v.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f6544a[k0.b.f6586X.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f6544a[k0.b.f6588Y.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f6544a[k0.b.f6589Z.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f6544a[k0.b.f6585W0.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f6544a[k0.b.f6598k.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f6544a[k0.b.f6602x.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f6544a[k0.b.f6593f.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    private C0479h(AbstractC0478g abstractC0478g) {
        AbstractC0478g abstractC0478g2 = (AbstractC0478g) AbstractC0491u.b(abstractC0478g, "input");
        this.f6540a = abstractC0478g2;
        abstractC0478g2.f6515d = this;
    }

    public static C0479h f(AbstractC0478g abstractC0478g) {
        C0479h c0479h = abstractC0478g.f6515d;
        return c0479h != null ? c0479h : new C0479h(abstractC0478g);
    }

    private void g(Object obj, Y y5, C0484m c0484m) {
        int i5 = this.f6542c;
        this.f6542c = k0.c(k0.a(this.f6541b), 4);
        try {
            y5.a(obj, this, c0484m);
            if (this.f6541b == this.f6542c) {
            } else {
                throw C0492v.h();
            }
        } finally {
            this.f6542c = i5;
        }
    }

    private void h(Object obj, Y y5, C0484m c0484m) {
        int D5 = this.f6540a.D();
        AbstractC0478g abstractC0478g = this.f6540a;
        if (abstractC0478g.f6512a >= abstractC0478g.f6513b) {
            throw C0492v.i();
        }
        int m5 = abstractC0478g.m(D5);
        this.f6540a.f6512a++;
        y5.a(obj, this, c0484m);
        this.f6540a.a(0);
        r5.f6512a--;
        this.f6540a.l(m5);
    }

    private Object i(k0.b bVar, Class cls, C0484m c0484m) {
        switch (a.f6544a[bVar.ordinal()]) {
            case 1:
                return Boolean.valueOf(readBool());
            case 2:
                return readBytes();
            case 3:
                return Double.valueOf(readDouble());
            case 4:
                return Integer.valueOf(readEnum());
            case 5:
                return Integer.valueOf(readFixed32());
            case 6:
                return Long.valueOf(readFixed64());
            case 7:
                return Float.valueOf(readFloat());
            case 8:
                return Integer.valueOf(readInt32());
            case 9:
                return Long.valueOf(readInt64());
            case 10:
                return l(cls, c0484m);
            case 11:
                return Integer.valueOf(readSFixed32());
            case 12:
                return Long.valueOf(readSFixed64());
            case 13:
                return Integer.valueOf(readSInt32());
            case 14:
                return Long.valueOf(readSInt64());
            case 15:
                return readStringRequireUtf8();
            case 16:
                return Integer.valueOf(readUInt32());
            case 17:
                return Long.valueOf(readUInt64());
            default:
                throw new IllegalArgumentException("unsupported field type.");
        }
    }

    private Object j(Y y5, C0484m c0484m) {
        Object newInstance = y5.newInstance();
        g(newInstance, y5, c0484m);
        y5.makeImmutable(newInstance);
        return newInstance;
    }

    private Object k(Y y5, C0484m c0484m) {
        Object newInstance = y5.newInstance();
        h(newInstance, y5, c0484m);
        y5.makeImmutable(newInstance);
        return newInstance;
    }

    private void n(int i5) {
        if (this.f6540a.e() != i5) {
            throw C0492v.m();
        }
    }

    private void o(int i5) {
        if (k0.b(this.f6541b) != i5) {
            throw C0492v.e();
        }
    }

    private void p(int i5) {
        if ((i5 & 3) != 0) {
            throw C0492v.h();
        }
    }

    private void q(int i5) {
        if ((i5 & 7) != 0) {
            throw C0492v.h();
        }
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public void a(Object obj, Y y5, C0484m c0484m) {
        o(2);
        h(obj, y5, c0484m);
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x005e, code lost:
    
        r8.put(r2, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0061, code lost:
    
        r7.f6540a.l(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0066, code lost:
    
        return;
     */
    @Override // androidx.datastore.preferences.protobuf.X
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void b(java.util.Map r8, androidx.datastore.preferences.protobuf.C.a r9, androidx.datastore.preferences.protobuf.C0484m r10) {
        /*
            r7 = this;
            r0 = 2
            r7.o(r0)
            androidx.datastore.preferences.protobuf.g r1 = r7.f6540a
            int r1 = r1.D()
            androidx.datastore.preferences.protobuf.g r2 = r7.f6540a
            int r1 = r2.m(r1)
            java.lang.Object r2 = r9.f6424b
            java.lang.Object r3 = r9.f6426d
        L14:
            int r4 = r7.getFieldNumber()     // Catch: java.lang.Throwable -> L3a
            r5 = 2147483647(0x7fffffff, float:NaN)
            if (r4 == r5) goto L5e
            androidx.datastore.preferences.protobuf.g r5 = r7.f6540a     // Catch: java.lang.Throwable -> L3a
            boolean r5 = r5.f()     // Catch: java.lang.Throwable -> L3a
            if (r5 == 0) goto L26
            goto L5e
        L26:
            r5 = 1
            java.lang.String r6 = "Unable to parse map entry."
            if (r4 == r5) goto L49
            if (r4 == r0) goto L3c
            boolean r4 = r7.skipField()     // Catch: java.lang.Throwable -> L3a androidx.datastore.preferences.protobuf.C0492v.a -> L51
            if (r4 == 0) goto L34
            goto L14
        L34:
            androidx.datastore.preferences.protobuf.v r4 = new androidx.datastore.preferences.protobuf.v     // Catch: java.lang.Throwable -> L3a androidx.datastore.preferences.protobuf.C0492v.a -> L51
            r4.<init>(r6)     // Catch: java.lang.Throwable -> L3a androidx.datastore.preferences.protobuf.C0492v.a -> L51
            throw r4     // Catch: java.lang.Throwable -> L3a androidx.datastore.preferences.protobuf.C0492v.a -> L51
        L3a:
            r8 = move-exception
            goto L67
        L3c:
            androidx.datastore.preferences.protobuf.k0$b r4 = r9.f6425c     // Catch: java.lang.Throwable -> L3a androidx.datastore.preferences.protobuf.C0492v.a -> L51
            java.lang.Object r5 = r9.f6426d     // Catch: java.lang.Throwable -> L3a androidx.datastore.preferences.protobuf.C0492v.a -> L51
            java.lang.Class r5 = r5.getClass()     // Catch: java.lang.Throwable -> L3a androidx.datastore.preferences.protobuf.C0492v.a -> L51
            java.lang.Object r3 = r7.i(r4, r5, r10)     // Catch: java.lang.Throwable -> L3a androidx.datastore.preferences.protobuf.C0492v.a -> L51
            goto L14
        L49:
            androidx.datastore.preferences.protobuf.k0$b r4 = r9.f6423a     // Catch: java.lang.Throwable -> L3a androidx.datastore.preferences.protobuf.C0492v.a -> L51
            r5 = 0
            java.lang.Object r2 = r7.i(r4, r5, r5)     // Catch: java.lang.Throwable -> L3a androidx.datastore.preferences.protobuf.C0492v.a -> L51
            goto L14
        L51:
            boolean r4 = r7.skipField()     // Catch: java.lang.Throwable -> L3a
            if (r4 == 0) goto L58
            goto L14
        L58:
            androidx.datastore.preferences.protobuf.v r8 = new androidx.datastore.preferences.protobuf.v     // Catch: java.lang.Throwable -> L3a
            r8.<init>(r6)     // Catch: java.lang.Throwable -> L3a
            throw r8     // Catch: java.lang.Throwable -> L3a
        L5e:
            r8.put(r2, r3)     // Catch: java.lang.Throwable -> L3a
            androidx.datastore.preferences.protobuf.g r8 = r7.f6540a
            r8.l(r1)
            return
        L67:
            androidx.datastore.preferences.protobuf.g r9 = r7.f6540a
            r9.l(r1)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.C0479h.b(java.util.Map, androidx.datastore.preferences.protobuf.C$a, androidx.datastore.preferences.protobuf.m):void");
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public void c(Object obj, Y y5, C0484m c0484m) {
        o(3);
        g(obj, y5, c0484m);
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public void d(List list, Y y5, C0484m c0484m) {
        int C5;
        if (k0.b(this.f6541b) != 3) {
            throw C0492v.e();
        }
        int i5 = this.f6541b;
        do {
            list.add(j(y5, c0484m));
            if (this.f6540a.f() || this.f6543d != 0) {
                return;
            } else {
                C5 = this.f6540a.C();
            }
        } while (C5 == i5);
        this.f6543d = C5;
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public void e(List list, Y y5, C0484m c0484m) {
        int C5;
        if (k0.b(this.f6541b) != 2) {
            throw C0492v.e();
        }
        int i5 = this.f6541b;
        do {
            list.add(k(y5, c0484m));
            if (this.f6540a.f() || this.f6543d != 0) {
                return;
            } else {
                C5 = this.f6540a.C();
            }
        } while (C5 == i5);
        this.f6543d = C5;
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public int getFieldNumber() {
        int i5 = this.f6543d;
        if (i5 != 0) {
            this.f6541b = i5;
            this.f6543d = 0;
        } else {
            this.f6541b = this.f6540a.C();
        }
        int i6 = this.f6541b;
        if (i6 == 0 || i6 == this.f6542c) {
            return Integer.MAX_VALUE;
        }
        return k0.a(i6);
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public int getTag() {
        return this.f6541b;
    }

    public Object l(Class cls, C0484m c0484m) {
        o(2);
        return k(U.a().c(cls), c0484m);
    }

    public void m(List list, boolean z5) {
        int C5;
        if (k0.b(this.f6541b) != 2) {
            throw C0492v.e();
        }
        do {
            list.add(z5 ? readStringRequireUtf8() : readString());
            if (this.f6540a.f()) {
                return;
            } else {
                C5 = this.f6540a.C();
            }
        } while (C5 == this.f6541b);
        this.f6543d = C5;
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public boolean readBool() {
        o(0);
        return this.f6540a.n();
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public void readBoolList(List list) {
        int C5;
        int b5 = k0.b(this.f6541b);
        if (b5 == 0) {
            do {
                list.add(Boolean.valueOf(this.f6540a.n()));
                if (this.f6540a.f()) {
                    return;
                } else {
                    C5 = this.f6540a.C();
                }
            } while (C5 == this.f6541b);
            this.f6543d = C5;
            return;
        }
        if (b5 != 2) {
            throw C0492v.e();
        }
        int e5 = this.f6540a.e() + this.f6540a.D();
        do {
            list.add(Boolean.valueOf(this.f6540a.n()));
        } while (this.f6540a.e() < e5);
        n(e5);
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public AbstractC0477f readBytes() {
        o(2);
        return this.f6540a.o();
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public void readBytesList(List list) {
        int C5;
        if (k0.b(this.f6541b) != 2) {
            throw C0492v.e();
        }
        do {
            list.add(readBytes());
            if (this.f6540a.f()) {
                return;
            } else {
                C5 = this.f6540a.C();
            }
        } while (C5 == this.f6541b);
        this.f6543d = C5;
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public double readDouble() {
        o(1);
        return this.f6540a.p();
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public void readDoubleList(List list) {
        int C5;
        int b5 = k0.b(this.f6541b);
        if (b5 == 1) {
            do {
                list.add(Double.valueOf(this.f6540a.p()));
                if (this.f6540a.f()) {
                    return;
                } else {
                    C5 = this.f6540a.C();
                }
            } while (C5 == this.f6541b);
            this.f6543d = C5;
            return;
        }
        if (b5 != 2) {
            throw C0492v.e();
        }
        int D5 = this.f6540a.D();
        q(D5);
        int e5 = this.f6540a.e() + D5;
        do {
            list.add(Double.valueOf(this.f6540a.p()));
        } while (this.f6540a.e() < e5);
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public int readEnum() {
        o(0);
        return this.f6540a.q();
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public void readEnumList(List list) {
        int C5;
        int b5 = k0.b(this.f6541b);
        if (b5 == 0) {
            do {
                list.add(Integer.valueOf(this.f6540a.q()));
                if (this.f6540a.f()) {
                    return;
                } else {
                    C5 = this.f6540a.C();
                }
            } while (C5 == this.f6541b);
            this.f6543d = C5;
            return;
        }
        if (b5 != 2) {
            throw C0492v.e();
        }
        int e5 = this.f6540a.e() + this.f6540a.D();
        do {
            list.add(Integer.valueOf(this.f6540a.q()));
        } while (this.f6540a.e() < e5);
        n(e5);
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public int readFixed32() {
        o(5);
        return this.f6540a.r();
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public void readFixed32List(List list) {
        int C5;
        int b5 = k0.b(this.f6541b);
        if (b5 == 2) {
            int D5 = this.f6540a.D();
            p(D5);
            int e5 = this.f6540a.e() + D5;
            do {
                list.add(Integer.valueOf(this.f6540a.r()));
            } while (this.f6540a.e() < e5);
            return;
        }
        if (b5 != 5) {
            throw C0492v.e();
        }
        do {
            list.add(Integer.valueOf(this.f6540a.r()));
            if (this.f6540a.f()) {
                return;
            } else {
                C5 = this.f6540a.C();
            }
        } while (C5 == this.f6541b);
        this.f6543d = C5;
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public long readFixed64() {
        o(1);
        return this.f6540a.s();
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public void readFixed64List(List list) {
        int C5;
        int b5 = k0.b(this.f6541b);
        if (b5 == 1) {
            do {
                list.add(Long.valueOf(this.f6540a.s()));
                if (this.f6540a.f()) {
                    return;
                } else {
                    C5 = this.f6540a.C();
                }
            } while (C5 == this.f6541b);
            this.f6543d = C5;
            return;
        }
        if (b5 != 2) {
            throw C0492v.e();
        }
        int D5 = this.f6540a.D();
        q(D5);
        int e5 = this.f6540a.e() + D5;
        do {
            list.add(Long.valueOf(this.f6540a.s()));
        } while (this.f6540a.e() < e5);
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public float readFloat() {
        o(5);
        return this.f6540a.t();
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public void readFloatList(List list) {
        int C5;
        int b5 = k0.b(this.f6541b);
        if (b5 == 2) {
            int D5 = this.f6540a.D();
            p(D5);
            int e5 = this.f6540a.e() + D5;
            do {
                list.add(Float.valueOf(this.f6540a.t()));
            } while (this.f6540a.e() < e5);
            return;
        }
        if (b5 != 5) {
            throw C0492v.e();
        }
        do {
            list.add(Float.valueOf(this.f6540a.t()));
            if (this.f6540a.f()) {
                return;
            } else {
                C5 = this.f6540a.C();
            }
        } while (C5 == this.f6541b);
        this.f6543d = C5;
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public int readInt32() {
        o(0);
        return this.f6540a.u();
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public void readInt32List(List list) {
        int C5;
        int b5 = k0.b(this.f6541b);
        if (b5 == 0) {
            do {
                list.add(Integer.valueOf(this.f6540a.u()));
                if (this.f6540a.f()) {
                    return;
                } else {
                    C5 = this.f6540a.C();
                }
            } while (C5 == this.f6541b);
            this.f6543d = C5;
            return;
        }
        if (b5 != 2) {
            throw C0492v.e();
        }
        int e5 = this.f6540a.e() + this.f6540a.D();
        do {
            list.add(Integer.valueOf(this.f6540a.u()));
        } while (this.f6540a.e() < e5);
        n(e5);
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public long readInt64() {
        o(0);
        return this.f6540a.v();
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public void readInt64List(List list) {
        int C5;
        int b5 = k0.b(this.f6541b);
        if (b5 == 0) {
            do {
                list.add(Long.valueOf(this.f6540a.v()));
                if (this.f6540a.f()) {
                    return;
                } else {
                    C5 = this.f6540a.C();
                }
            } while (C5 == this.f6541b);
            this.f6543d = C5;
            return;
        }
        if (b5 != 2) {
            throw C0492v.e();
        }
        int e5 = this.f6540a.e() + this.f6540a.D();
        do {
            list.add(Long.valueOf(this.f6540a.v()));
        } while (this.f6540a.e() < e5);
        n(e5);
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public int readSFixed32() {
        o(5);
        return this.f6540a.w();
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public void readSFixed32List(List list) {
        int C5;
        int b5 = k0.b(this.f6541b);
        if (b5 == 2) {
            int D5 = this.f6540a.D();
            p(D5);
            int e5 = this.f6540a.e() + D5;
            do {
                list.add(Integer.valueOf(this.f6540a.w()));
            } while (this.f6540a.e() < e5);
            return;
        }
        if (b5 != 5) {
            throw C0492v.e();
        }
        do {
            list.add(Integer.valueOf(this.f6540a.w()));
            if (this.f6540a.f()) {
                return;
            } else {
                C5 = this.f6540a.C();
            }
        } while (C5 == this.f6541b);
        this.f6543d = C5;
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public long readSFixed64() {
        o(1);
        return this.f6540a.x();
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public void readSFixed64List(List list) {
        int C5;
        int b5 = k0.b(this.f6541b);
        if (b5 == 1) {
            do {
                list.add(Long.valueOf(this.f6540a.x()));
                if (this.f6540a.f()) {
                    return;
                } else {
                    C5 = this.f6540a.C();
                }
            } while (C5 == this.f6541b);
            this.f6543d = C5;
            return;
        }
        if (b5 != 2) {
            throw C0492v.e();
        }
        int D5 = this.f6540a.D();
        q(D5);
        int e5 = this.f6540a.e() + D5;
        do {
            list.add(Long.valueOf(this.f6540a.x()));
        } while (this.f6540a.e() < e5);
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public int readSInt32() {
        o(0);
        return this.f6540a.y();
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public void readSInt32List(List list) {
        int C5;
        int b5 = k0.b(this.f6541b);
        if (b5 == 0) {
            do {
                list.add(Integer.valueOf(this.f6540a.y()));
                if (this.f6540a.f()) {
                    return;
                } else {
                    C5 = this.f6540a.C();
                }
            } while (C5 == this.f6541b);
            this.f6543d = C5;
            return;
        }
        if (b5 != 2) {
            throw C0492v.e();
        }
        int e5 = this.f6540a.e() + this.f6540a.D();
        do {
            list.add(Integer.valueOf(this.f6540a.y()));
        } while (this.f6540a.e() < e5);
        n(e5);
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public long readSInt64() {
        o(0);
        return this.f6540a.z();
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public void readSInt64List(List list) {
        int C5;
        int b5 = k0.b(this.f6541b);
        if (b5 == 0) {
            do {
                list.add(Long.valueOf(this.f6540a.z()));
                if (this.f6540a.f()) {
                    return;
                } else {
                    C5 = this.f6540a.C();
                }
            } while (C5 == this.f6541b);
            this.f6543d = C5;
            return;
        }
        if (b5 != 2) {
            throw C0492v.e();
        }
        int e5 = this.f6540a.e() + this.f6540a.D();
        do {
            list.add(Long.valueOf(this.f6540a.z()));
        } while (this.f6540a.e() < e5);
        n(e5);
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public String readString() {
        o(2);
        return this.f6540a.A();
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public void readStringList(List list) {
        m(list, false);
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public void readStringListRequireUtf8(List list) {
        m(list, true);
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public String readStringRequireUtf8() {
        o(2);
        return this.f6540a.B();
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public int readUInt32() {
        o(0);
        return this.f6540a.D();
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public void readUInt32List(List list) {
        int C5;
        int b5 = k0.b(this.f6541b);
        if (b5 == 0) {
            do {
                list.add(Integer.valueOf(this.f6540a.D()));
                if (this.f6540a.f()) {
                    return;
                } else {
                    C5 = this.f6540a.C();
                }
            } while (C5 == this.f6541b);
            this.f6543d = C5;
            return;
        }
        if (b5 != 2) {
            throw C0492v.e();
        }
        int e5 = this.f6540a.e() + this.f6540a.D();
        do {
            list.add(Integer.valueOf(this.f6540a.D()));
        } while (this.f6540a.e() < e5);
        n(e5);
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public long readUInt64() {
        o(0);
        return this.f6540a.E();
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public void readUInt64List(List list) {
        int C5;
        int b5 = k0.b(this.f6541b);
        if (b5 == 0) {
            do {
                list.add(Long.valueOf(this.f6540a.E()));
                if (this.f6540a.f()) {
                    return;
                } else {
                    C5 = this.f6540a.C();
                }
            } while (C5 == this.f6541b);
            this.f6543d = C5;
            return;
        }
        if (b5 != 2) {
            throw C0492v.e();
        }
        int e5 = this.f6540a.e() + this.f6540a.D();
        do {
            list.add(Long.valueOf(this.f6540a.E()));
        } while (this.f6540a.e() < e5);
        n(e5);
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public boolean skipField() {
        int i5;
        if (this.f6540a.f() || (i5 = this.f6541b) == this.f6542c) {
            return false;
        }
        return this.f6540a.F(i5);
    }
}
