package androidx.datastore.preferences.protobuf;

/* renamed from: androidx.datastore.preferences.protobuf.h, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C0817h implements androidx.datastore.preferences.protobuf.X {

    /* renamed from: a, reason: collision with root package name */
    private final androidx.datastore.preferences.protobuf.AbstractC0816g f9506a;

    /* renamed from: b, reason: collision with root package name */
    private int f9507b;

    /* renamed from: c, reason: collision with root package name */
    private int f9508c;

    /* renamed from: d, reason: collision with root package name */
    private int f9509d = 0;

    /* renamed from: androidx.datastore.preferences.protobuf.h$a */
    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f9510a;

        static {
            int[] iArr = new int[androidx.datastore.preferences.protobuf.k0.b.values().length];
            f9510a = iArr;
            try {
                iArr[androidx.datastore.preferences.protobuf.k0.b.f9563j.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                f9510a[androidx.datastore.preferences.protobuf.k0.b.f9567w.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                f9510a[androidx.datastore.preferences.protobuf.k0.b.f9556c.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                f9510a[androidx.datastore.preferences.protobuf.k0.b.f9569y.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            try {
                f9510a[androidx.datastore.preferences.protobuf.k0.b.f9562i.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError unused5) {
            }
            try {
                f9510a[androidx.datastore.preferences.protobuf.k0.b.f9561h.ordinal()] = 6;
            } catch (java.lang.NoSuchFieldError unused6) {
            }
            try {
                f9510a[androidx.datastore.preferences.protobuf.k0.b.f9557d.ordinal()] = 7;
            } catch (java.lang.NoSuchFieldError unused7) {
            }
            try {
                f9510a[androidx.datastore.preferences.protobuf.k0.b.f9560g.ordinal()] = 8;
            } catch (java.lang.NoSuchFieldError unused8) {
            }
            try {
                f9510a[androidx.datastore.preferences.protobuf.k0.b.f9558e.ordinal()] = 9;
            } catch (java.lang.NoSuchFieldError unused9) {
            }
            try {
                f9510a[androidx.datastore.preferences.protobuf.k0.b.f9566v.ordinal()] = 10;
            } catch (java.lang.NoSuchFieldError unused10) {
            }
            try {
                f9510a[androidx.datastore.preferences.protobuf.k0.b.f9552X.ordinal()] = 11;
            } catch (java.lang.NoSuchFieldError unused11) {
            }
            try {
                f9510a[androidx.datastore.preferences.protobuf.k0.b.f9554Y.ordinal()] = 12;
            } catch (java.lang.NoSuchFieldError unused12) {
            }
            try {
                f9510a[androidx.datastore.preferences.protobuf.k0.b.f9555Z.ordinal()] = 13;
            } catch (java.lang.NoSuchFieldError unused13) {
            }
            try {
                f9510a[androidx.datastore.preferences.protobuf.k0.b.f9551W0.ordinal()] = 14;
            } catch (java.lang.NoSuchFieldError unused14) {
            }
            try {
                f9510a[androidx.datastore.preferences.protobuf.k0.b.f9564k.ordinal()] = 15;
            } catch (java.lang.NoSuchFieldError unused15) {
            }
            try {
                f9510a[androidx.datastore.preferences.protobuf.k0.b.f9568x.ordinal()] = 16;
            } catch (java.lang.NoSuchFieldError unused16) {
            }
            try {
                f9510a[androidx.datastore.preferences.protobuf.k0.b.f9559f.ordinal()] = 17;
            } catch (java.lang.NoSuchFieldError unused17) {
            }
        }
    }

    private C0817h(androidx.datastore.preferences.protobuf.AbstractC0816g abstractC0816g) {
        androidx.datastore.preferences.protobuf.AbstractC0816g abstractC0816g2 = (androidx.datastore.preferences.protobuf.AbstractC0816g) androidx.datastore.preferences.protobuf.AbstractC0829u.b(abstractC0816g, "input");
        this.f9506a = abstractC0816g2;
        abstractC0816g2.f9481d = this;
    }

    public static androidx.datastore.preferences.protobuf.C0817h f(androidx.datastore.preferences.protobuf.AbstractC0816g abstractC0816g) {
        androidx.datastore.preferences.protobuf.C0817h c0817h = abstractC0816g.f9481d;
        return c0817h != null ? c0817h : new androidx.datastore.preferences.protobuf.C0817h(abstractC0816g);
    }

    private void g(java.lang.Object obj, androidx.datastore.preferences.protobuf.Y y9, androidx.datastore.preferences.protobuf.C0822m c0822m) {
        int i9 = this.f9508c;
        this.f9508c = androidx.datastore.preferences.protobuf.k0.c(androidx.datastore.preferences.protobuf.k0.a(this.f9507b), 4);
        try {
            y9.a(obj, this, c0822m);
            if (this.f9507b == this.f9508c) {
            } else {
                throw androidx.datastore.preferences.protobuf.C0830v.h();
            }
        } finally {
            this.f9508c = i9;
        }
    }

    private void h(java.lang.Object obj, androidx.datastore.preferences.protobuf.Y y9, androidx.datastore.preferences.protobuf.C0822m c0822m) {
        int D9 = this.f9506a.D();
        androidx.datastore.preferences.protobuf.AbstractC0816g abstractC0816g = this.f9506a;
        if (abstractC0816g.f9478a >= abstractC0816g.f9479b) {
            throw androidx.datastore.preferences.protobuf.C0830v.i();
        }
        int m9 = abstractC0816g.m(D9);
        this.f9506a.f9478a++;
        y9.a(obj, this, c0822m);
        this.f9506a.a(0);
        r5.f9478a--;
        this.f9506a.l(m9);
    }

    private java.lang.Object i(androidx.datastore.preferences.protobuf.k0.b bVar, java.lang.Class cls, androidx.datastore.preferences.protobuf.C0822m c0822m) {
        switch (androidx.datastore.preferences.protobuf.C0817h.a.f9510a[bVar.ordinal()]) {
            case 1:
                return java.lang.Boolean.valueOf(readBool());
            case 2:
                return readBytes();
            case 3:
                return java.lang.Double.valueOf(readDouble());
            case 4:
                return java.lang.Integer.valueOf(readEnum());
            case 5:
                return java.lang.Integer.valueOf(readFixed32());
            case 6:
                return java.lang.Long.valueOf(readFixed64());
            case 7:
                return java.lang.Float.valueOf(readFloat());
            case 8:
                return java.lang.Integer.valueOf(readInt32());
            case 9:
                return java.lang.Long.valueOf(readInt64());
            case 10:
                return l(cls, c0822m);
            case 11:
                return java.lang.Integer.valueOf(readSFixed32());
            case 12:
                return java.lang.Long.valueOf(readSFixed64());
            case 13:
                return java.lang.Integer.valueOf(readSInt32());
            case 14:
                return java.lang.Long.valueOf(readSInt64());
            case 15:
                return readStringRequireUtf8();
            case 16:
                return java.lang.Integer.valueOf(readUInt32());
            case 17:
                return java.lang.Long.valueOf(readUInt64());
            default:
                throw new java.lang.IllegalArgumentException("unsupported field type.");
        }
    }

    private java.lang.Object j(androidx.datastore.preferences.protobuf.Y y9, androidx.datastore.preferences.protobuf.C0822m c0822m) {
        java.lang.Object newInstance = y9.newInstance();
        g(newInstance, y9, c0822m);
        y9.makeImmutable(newInstance);
        return newInstance;
    }

    private java.lang.Object k(androidx.datastore.preferences.protobuf.Y y9, androidx.datastore.preferences.protobuf.C0822m c0822m) {
        java.lang.Object newInstance = y9.newInstance();
        h(newInstance, y9, c0822m);
        y9.makeImmutable(newInstance);
        return newInstance;
    }

    private void n(int i9) {
        if (this.f9506a.e() != i9) {
            throw androidx.datastore.preferences.protobuf.C0830v.m();
        }
    }

    private void o(int i9) {
        if (androidx.datastore.preferences.protobuf.k0.b(this.f9507b) != i9) {
            throw androidx.datastore.preferences.protobuf.C0830v.e();
        }
    }

    private void p(int i9) {
        if ((i9 & 3) != 0) {
            throw androidx.datastore.preferences.protobuf.C0830v.h();
        }
    }

    private void q(int i9) {
        if ((i9 & 7) != 0) {
            throw androidx.datastore.preferences.protobuf.C0830v.h();
        }
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public void a(java.lang.Object obj, androidx.datastore.preferences.protobuf.Y y9, androidx.datastore.preferences.protobuf.C0822m c0822m) {
        o(2);
        h(obj, y9, c0822m);
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x005e, code lost:
    
        r8.put(r2, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0061, code lost:
    
        r7.f9506a.l(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0066, code lost:
    
        return;
     */
    @Override // androidx.datastore.preferences.protobuf.X
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void b(java.util.Map r8, androidx.datastore.preferences.protobuf.C.a r9, androidx.datastore.preferences.protobuf.C0822m r10) {
        /*
            r7 = this;
            r0 = 2
            r7.o(r0)
            androidx.datastore.preferences.protobuf.g r1 = r7.f9506a
            int r1 = r1.D()
            androidx.datastore.preferences.protobuf.g r2 = r7.f9506a
            int r1 = r2.m(r1)
            java.lang.Object r2 = r9.f9390b
            java.lang.Object r3 = r9.f9392d
        L14:
            int r4 = r7.getFieldNumber()     // Catch: java.lang.Throwable -> L3a
            r5 = 2147483647(0x7fffffff, float:NaN)
            if (r4 == r5) goto L5e
            androidx.datastore.preferences.protobuf.g r5 = r7.f9506a     // Catch: java.lang.Throwable -> L3a
            boolean r5 = r5.f()     // Catch: java.lang.Throwable -> L3a
            if (r5 == 0) goto L26
            goto L5e
        L26:
            r5 = 1
            java.lang.String r6 = "Unable to parse map entry."
            if (r4 == r5) goto L49
            if (r4 == r0) goto L3c
            boolean r4 = r7.skipField()     // Catch: java.lang.Throwable -> L3a androidx.datastore.preferences.protobuf.C0830v.a -> L51
            if (r4 == 0) goto L34
            goto L14
        L34:
            androidx.datastore.preferences.protobuf.v r4 = new androidx.datastore.preferences.protobuf.v     // Catch: java.lang.Throwable -> L3a androidx.datastore.preferences.protobuf.C0830v.a -> L51
            r4.<init>(r6)     // Catch: java.lang.Throwable -> L3a androidx.datastore.preferences.protobuf.C0830v.a -> L51
            throw r4     // Catch: java.lang.Throwable -> L3a androidx.datastore.preferences.protobuf.C0830v.a -> L51
        L3a:
            r8 = move-exception
            goto L67
        L3c:
            androidx.datastore.preferences.protobuf.k0$b r4 = r9.f9391c     // Catch: java.lang.Throwable -> L3a androidx.datastore.preferences.protobuf.C0830v.a -> L51
            java.lang.Object r5 = r9.f9392d     // Catch: java.lang.Throwable -> L3a androidx.datastore.preferences.protobuf.C0830v.a -> L51
            java.lang.Class r5 = r5.getClass()     // Catch: java.lang.Throwable -> L3a androidx.datastore.preferences.protobuf.C0830v.a -> L51
            java.lang.Object r3 = r7.i(r4, r5, r10)     // Catch: java.lang.Throwable -> L3a androidx.datastore.preferences.protobuf.C0830v.a -> L51
            goto L14
        L49:
            androidx.datastore.preferences.protobuf.k0$b r4 = r9.f9389a     // Catch: java.lang.Throwable -> L3a androidx.datastore.preferences.protobuf.C0830v.a -> L51
            r5 = 0
            java.lang.Object r2 = r7.i(r4, r5, r5)     // Catch: java.lang.Throwable -> L3a androidx.datastore.preferences.protobuf.C0830v.a -> L51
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
            androidx.datastore.preferences.protobuf.g r8 = r7.f9506a
            r8.l(r1)
            return
        L67:
            androidx.datastore.preferences.protobuf.g r9 = r7.f9506a
            r9.l(r1)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.C0817h.b(java.util.Map, androidx.datastore.preferences.protobuf.C$a, androidx.datastore.preferences.protobuf.m):void");
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public void c(java.lang.Object obj, androidx.datastore.preferences.protobuf.Y y9, androidx.datastore.preferences.protobuf.C0822m c0822m) {
        o(3);
        g(obj, y9, c0822m);
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public void d(java.util.List list, androidx.datastore.preferences.protobuf.Y y9, androidx.datastore.preferences.protobuf.C0822m c0822m) {
        int C9;
        if (androidx.datastore.preferences.protobuf.k0.b(this.f9507b) != 3) {
            throw androidx.datastore.preferences.protobuf.C0830v.e();
        }
        int i9 = this.f9507b;
        do {
            list.add(j(y9, c0822m));
            if (this.f9506a.f() || this.f9509d != 0) {
                return;
            } else {
                C9 = this.f9506a.C();
            }
        } while (C9 == i9);
        this.f9509d = C9;
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public void e(java.util.List list, androidx.datastore.preferences.protobuf.Y y9, androidx.datastore.preferences.protobuf.C0822m c0822m) {
        int C9;
        if (androidx.datastore.preferences.protobuf.k0.b(this.f9507b) != 2) {
            throw androidx.datastore.preferences.protobuf.C0830v.e();
        }
        int i9 = this.f9507b;
        do {
            list.add(k(y9, c0822m));
            if (this.f9506a.f() || this.f9509d != 0) {
                return;
            } else {
                C9 = this.f9506a.C();
            }
        } while (C9 == i9);
        this.f9509d = C9;
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public int getFieldNumber() {
        int i9 = this.f9509d;
        if (i9 != 0) {
            this.f9507b = i9;
            this.f9509d = 0;
        } else {
            this.f9507b = this.f9506a.C();
        }
        int i10 = this.f9507b;
        return (i10 == 0 || i10 == this.f9508c) ? com.google.protobuf.Reader.READ_DONE : androidx.datastore.preferences.protobuf.k0.a(i10);
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public int getTag() {
        return this.f9507b;
    }

    public java.lang.Object l(java.lang.Class cls, androidx.datastore.preferences.protobuf.C0822m c0822m) {
        o(2);
        return k(androidx.datastore.preferences.protobuf.U.a().c(cls), c0822m);
    }

    public void m(java.util.List list, boolean z9) {
        int C9;
        if (androidx.datastore.preferences.protobuf.k0.b(this.f9507b) != 2) {
            throw androidx.datastore.preferences.protobuf.C0830v.e();
        }
        do {
            list.add(z9 ? readStringRequireUtf8() : readString());
            if (this.f9506a.f()) {
                return;
            } else {
                C9 = this.f9506a.C();
            }
        } while (C9 == this.f9507b);
        this.f9509d = C9;
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public boolean readBool() {
        o(0);
        return this.f9506a.n();
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public void readBoolList(java.util.List list) {
        int C9;
        int b9 = androidx.datastore.preferences.protobuf.k0.b(this.f9507b);
        if (b9 == 0) {
            do {
                list.add(java.lang.Boolean.valueOf(this.f9506a.n()));
                if (this.f9506a.f()) {
                    return;
                } else {
                    C9 = this.f9506a.C();
                }
            } while (C9 == this.f9507b);
            this.f9509d = C9;
            return;
        }
        if (b9 != 2) {
            throw androidx.datastore.preferences.protobuf.C0830v.e();
        }
        int e9 = this.f9506a.e() + this.f9506a.D();
        do {
            list.add(java.lang.Boolean.valueOf(this.f9506a.n()));
        } while (this.f9506a.e() < e9);
        n(e9);
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public androidx.datastore.preferences.protobuf.AbstractC0815f readBytes() {
        o(2);
        return this.f9506a.o();
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public void readBytesList(java.util.List list) {
        int C9;
        if (androidx.datastore.preferences.protobuf.k0.b(this.f9507b) != 2) {
            throw androidx.datastore.preferences.protobuf.C0830v.e();
        }
        do {
            list.add(readBytes());
            if (this.f9506a.f()) {
                return;
            } else {
                C9 = this.f9506a.C();
            }
        } while (C9 == this.f9507b);
        this.f9509d = C9;
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public double readDouble() {
        o(1);
        return this.f9506a.p();
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public void readDoubleList(java.util.List list) {
        int C9;
        int b9 = androidx.datastore.preferences.protobuf.k0.b(this.f9507b);
        if (b9 == 1) {
            do {
                list.add(java.lang.Double.valueOf(this.f9506a.p()));
                if (this.f9506a.f()) {
                    return;
                } else {
                    C9 = this.f9506a.C();
                }
            } while (C9 == this.f9507b);
            this.f9509d = C9;
            return;
        }
        if (b9 != 2) {
            throw androidx.datastore.preferences.protobuf.C0830v.e();
        }
        int D9 = this.f9506a.D();
        q(D9);
        int e9 = this.f9506a.e() + D9;
        do {
            list.add(java.lang.Double.valueOf(this.f9506a.p()));
        } while (this.f9506a.e() < e9);
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public int readEnum() {
        o(0);
        return this.f9506a.q();
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public void readEnumList(java.util.List list) {
        int C9;
        int b9 = androidx.datastore.preferences.protobuf.k0.b(this.f9507b);
        if (b9 == 0) {
            do {
                list.add(java.lang.Integer.valueOf(this.f9506a.q()));
                if (this.f9506a.f()) {
                    return;
                } else {
                    C9 = this.f9506a.C();
                }
            } while (C9 == this.f9507b);
            this.f9509d = C9;
            return;
        }
        if (b9 != 2) {
            throw androidx.datastore.preferences.protobuf.C0830v.e();
        }
        int e9 = this.f9506a.e() + this.f9506a.D();
        do {
            list.add(java.lang.Integer.valueOf(this.f9506a.q()));
        } while (this.f9506a.e() < e9);
        n(e9);
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public int readFixed32() {
        o(5);
        return this.f9506a.r();
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public void readFixed32List(java.util.List list) {
        int C9;
        int b9 = androidx.datastore.preferences.protobuf.k0.b(this.f9507b);
        if (b9 == 2) {
            int D9 = this.f9506a.D();
            p(D9);
            int e9 = this.f9506a.e() + D9;
            do {
                list.add(java.lang.Integer.valueOf(this.f9506a.r()));
            } while (this.f9506a.e() < e9);
            return;
        }
        if (b9 != 5) {
            throw androidx.datastore.preferences.protobuf.C0830v.e();
        }
        do {
            list.add(java.lang.Integer.valueOf(this.f9506a.r()));
            if (this.f9506a.f()) {
                return;
            } else {
                C9 = this.f9506a.C();
            }
        } while (C9 == this.f9507b);
        this.f9509d = C9;
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public long readFixed64() {
        o(1);
        return this.f9506a.s();
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public void readFixed64List(java.util.List list) {
        int C9;
        int b9 = androidx.datastore.preferences.protobuf.k0.b(this.f9507b);
        if (b9 == 1) {
            do {
                list.add(java.lang.Long.valueOf(this.f9506a.s()));
                if (this.f9506a.f()) {
                    return;
                } else {
                    C9 = this.f9506a.C();
                }
            } while (C9 == this.f9507b);
            this.f9509d = C9;
            return;
        }
        if (b9 != 2) {
            throw androidx.datastore.preferences.protobuf.C0830v.e();
        }
        int D9 = this.f9506a.D();
        q(D9);
        int e9 = this.f9506a.e() + D9;
        do {
            list.add(java.lang.Long.valueOf(this.f9506a.s()));
        } while (this.f9506a.e() < e9);
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public float readFloat() {
        o(5);
        return this.f9506a.t();
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public void readFloatList(java.util.List list) {
        int C9;
        int b9 = androidx.datastore.preferences.protobuf.k0.b(this.f9507b);
        if (b9 == 2) {
            int D9 = this.f9506a.D();
            p(D9);
            int e9 = this.f9506a.e() + D9;
            do {
                list.add(java.lang.Float.valueOf(this.f9506a.t()));
            } while (this.f9506a.e() < e9);
            return;
        }
        if (b9 != 5) {
            throw androidx.datastore.preferences.protobuf.C0830v.e();
        }
        do {
            list.add(java.lang.Float.valueOf(this.f9506a.t()));
            if (this.f9506a.f()) {
                return;
            } else {
                C9 = this.f9506a.C();
            }
        } while (C9 == this.f9507b);
        this.f9509d = C9;
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public int readInt32() {
        o(0);
        return this.f9506a.u();
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public void readInt32List(java.util.List list) {
        int C9;
        int b9 = androidx.datastore.preferences.protobuf.k0.b(this.f9507b);
        if (b9 == 0) {
            do {
                list.add(java.lang.Integer.valueOf(this.f9506a.u()));
                if (this.f9506a.f()) {
                    return;
                } else {
                    C9 = this.f9506a.C();
                }
            } while (C9 == this.f9507b);
            this.f9509d = C9;
            return;
        }
        if (b9 != 2) {
            throw androidx.datastore.preferences.protobuf.C0830v.e();
        }
        int e9 = this.f9506a.e() + this.f9506a.D();
        do {
            list.add(java.lang.Integer.valueOf(this.f9506a.u()));
        } while (this.f9506a.e() < e9);
        n(e9);
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public long readInt64() {
        o(0);
        return this.f9506a.v();
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public void readInt64List(java.util.List list) {
        int C9;
        int b9 = androidx.datastore.preferences.protobuf.k0.b(this.f9507b);
        if (b9 == 0) {
            do {
                list.add(java.lang.Long.valueOf(this.f9506a.v()));
                if (this.f9506a.f()) {
                    return;
                } else {
                    C9 = this.f9506a.C();
                }
            } while (C9 == this.f9507b);
            this.f9509d = C9;
            return;
        }
        if (b9 != 2) {
            throw androidx.datastore.preferences.protobuf.C0830v.e();
        }
        int e9 = this.f9506a.e() + this.f9506a.D();
        do {
            list.add(java.lang.Long.valueOf(this.f9506a.v()));
        } while (this.f9506a.e() < e9);
        n(e9);
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public int readSFixed32() {
        o(5);
        return this.f9506a.w();
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public void readSFixed32List(java.util.List list) {
        int C9;
        int b9 = androidx.datastore.preferences.protobuf.k0.b(this.f9507b);
        if (b9 == 2) {
            int D9 = this.f9506a.D();
            p(D9);
            int e9 = this.f9506a.e() + D9;
            do {
                list.add(java.lang.Integer.valueOf(this.f9506a.w()));
            } while (this.f9506a.e() < e9);
            return;
        }
        if (b9 != 5) {
            throw androidx.datastore.preferences.protobuf.C0830v.e();
        }
        do {
            list.add(java.lang.Integer.valueOf(this.f9506a.w()));
            if (this.f9506a.f()) {
                return;
            } else {
                C9 = this.f9506a.C();
            }
        } while (C9 == this.f9507b);
        this.f9509d = C9;
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public long readSFixed64() {
        o(1);
        return this.f9506a.x();
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public void readSFixed64List(java.util.List list) {
        int C9;
        int b9 = androidx.datastore.preferences.protobuf.k0.b(this.f9507b);
        if (b9 == 1) {
            do {
                list.add(java.lang.Long.valueOf(this.f9506a.x()));
                if (this.f9506a.f()) {
                    return;
                } else {
                    C9 = this.f9506a.C();
                }
            } while (C9 == this.f9507b);
            this.f9509d = C9;
            return;
        }
        if (b9 != 2) {
            throw androidx.datastore.preferences.protobuf.C0830v.e();
        }
        int D9 = this.f9506a.D();
        q(D9);
        int e9 = this.f9506a.e() + D9;
        do {
            list.add(java.lang.Long.valueOf(this.f9506a.x()));
        } while (this.f9506a.e() < e9);
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public int readSInt32() {
        o(0);
        return this.f9506a.y();
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public void readSInt32List(java.util.List list) {
        int C9;
        int b9 = androidx.datastore.preferences.protobuf.k0.b(this.f9507b);
        if (b9 == 0) {
            do {
                list.add(java.lang.Integer.valueOf(this.f9506a.y()));
                if (this.f9506a.f()) {
                    return;
                } else {
                    C9 = this.f9506a.C();
                }
            } while (C9 == this.f9507b);
            this.f9509d = C9;
            return;
        }
        if (b9 != 2) {
            throw androidx.datastore.preferences.protobuf.C0830v.e();
        }
        int e9 = this.f9506a.e() + this.f9506a.D();
        do {
            list.add(java.lang.Integer.valueOf(this.f9506a.y()));
        } while (this.f9506a.e() < e9);
        n(e9);
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public long readSInt64() {
        o(0);
        return this.f9506a.z();
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public void readSInt64List(java.util.List list) {
        int C9;
        int b9 = androidx.datastore.preferences.protobuf.k0.b(this.f9507b);
        if (b9 == 0) {
            do {
                list.add(java.lang.Long.valueOf(this.f9506a.z()));
                if (this.f9506a.f()) {
                    return;
                } else {
                    C9 = this.f9506a.C();
                }
            } while (C9 == this.f9507b);
            this.f9509d = C9;
            return;
        }
        if (b9 != 2) {
            throw androidx.datastore.preferences.protobuf.C0830v.e();
        }
        int e9 = this.f9506a.e() + this.f9506a.D();
        do {
            list.add(java.lang.Long.valueOf(this.f9506a.z()));
        } while (this.f9506a.e() < e9);
        n(e9);
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public java.lang.String readString() {
        o(2);
        return this.f9506a.A();
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public void readStringList(java.util.List list) {
        m(list, false);
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public void readStringListRequireUtf8(java.util.List list) {
        m(list, true);
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public java.lang.String readStringRequireUtf8() {
        o(2);
        return this.f9506a.B();
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public int readUInt32() {
        o(0);
        return this.f9506a.D();
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public void readUInt32List(java.util.List list) {
        int C9;
        int b9 = androidx.datastore.preferences.protobuf.k0.b(this.f9507b);
        if (b9 == 0) {
            do {
                list.add(java.lang.Integer.valueOf(this.f9506a.D()));
                if (this.f9506a.f()) {
                    return;
                } else {
                    C9 = this.f9506a.C();
                }
            } while (C9 == this.f9507b);
            this.f9509d = C9;
            return;
        }
        if (b9 != 2) {
            throw androidx.datastore.preferences.protobuf.C0830v.e();
        }
        int e9 = this.f9506a.e() + this.f9506a.D();
        do {
            list.add(java.lang.Integer.valueOf(this.f9506a.D()));
        } while (this.f9506a.e() < e9);
        n(e9);
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public long readUInt64() {
        o(0);
        return this.f9506a.E();
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public void readUInt64List(java.util.List list) {
        int C9;
        int b9 = androidx.datastore.preferences.protobuf.k0.b(this.f9507b);
        if (b9 == 0) {
            do {
                list.add(java.lang.Long.valueOf(this.f9506a.E()));
                if (this.f9506a.f()) {
                    return;
                } else {
                    C9 = this.f9506a.C();
                }
            } while (C9 == this.f9507b);
            this.f9509d = C9;
            return;
        }
        if (b9 != 2) {
            throw androidx.datastore.preferences.protobuf.C0830v.e();
        }
        int e9 = this.f9506a.e() + this.f9506a.D();
        do {
            list.add(java.lang.Long.valueOf(this.f9506a.E()));
        } while (this.f9506a.e() < e9);
        n(e9);
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public boolean skipField() {
        int i9;
        if (this.f9506a.f() || (i9 = this.f9507b) == this.f9508c) {
            return false;
        }
        return this.f9506a.F(i9);
    }
}
