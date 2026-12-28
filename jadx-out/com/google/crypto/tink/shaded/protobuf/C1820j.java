package com.google.crypto.tink.shaded.protobuf;

/* renamed from: com.google.crypto.tink.shaded.protobuf.j, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
final class C1820j implements com.google.crypto.tink.shaded.protobuf.d0 {

    /* renamed from: a, reason: collision with root package name */
    private final com.google.crypto.tink.shaded.protobuf.AbstractC1819i f21618a;

    /* renamed from: b, reason: collision with root package name */
    private int f21619b;

    /* renamed from: c, reason: collision with root package name */
    private int f21620c;

    /* renamed from: d, reason: collision with root package name */
    private int f21621d = 0;

    private C1820j(com.google.crypto.tink.shaded.protobuf.AbstractC1819i abstractC1819i) {
        com.google.crypto.tink.shaded.protobuf.AbstractC1819i abstractC1819i2 = (com.google.crypto.tink.shaded.protobuf.AbstractC1819i) com.google.crypto.tink.shaded.protobuf.AbstractC1835z.b(abstractC1819i, "input");
        this.f21618a = abstractC1819i2;
        abstractC1819i2.f21598d = this;
    }

    public static com.google.crypto.tink.shaded.protobuf.C1820j f(com.google.crypto.tink.shaded.protobuf.AbstractC1819i abstractC1819i) {
        com.google.crypto.tink.shaded.protobuf.C1820j c1820j = abstractC1819i.f21598d;
        return c1820j != null ? c1820j : new com.google.crypto.tink.shaded.protobuf.C1820j(abstractC1819i);
    }

    private void g(java.lang.Object obj, com.google.crypto.tink.shaded.protobuf.e0 e0Var, com.google.crypto.tink.shaded.protobuf.C1826p c1826p) {
        int i9 = this.f21620c;
        this.f21620c = com.google.crypto.tink.shaded.protobuf.q0.c(com.google.crypto.tink.shaded.protobuf.q0.a(this.f21619b), 4);
        try {
            e0Var.c(obj, this, c1826p);
            if (this.f21619b == this.f21620c) {
            } else {
                throw com.google.crypto.tink.shaded.protobuf.A.h();
            }
        } finally {
            this.f21620c = i9;
        }
    }

    private void h(java.lang.Object obj, com.google.crypto.tink.shaded.protobuf.e0 e0Var, com.google.crypto.tink.shaded.protobuf.C1826p c1826p) {
        int C9 = this.f21618a.C();
        com.google.crypto.tink.shaded.protobuf.AbstractC1819i abstractC1819i = this.f21618a;
        if (abstractC1819i.f21595a >= abstractC1819i.f21596b) {
            throw com.google.crypto.tink.shaded.protobuf.A.i();
        }
        int l9 = abstractC1819i.l(C9);
        this.f21618a.f21595a++;
        e0Var.c(obj, this, c1826p);
        this.f21618a.a(0);
        r5.f21595a--;
        this.f21618a.k(l9);
    }

    private java.lang.Object i(com.google.crypto.tink.shaded.protobuf.e0 e0Var, com.google.crypto.tink.shaded.protobuf.C1826p c1826p) {
        java.lang.Object newInstance = e0Var.newInstance();
        g(newInstance, e0Var, c1826p);
        e0Var.makeImmutable(newInstance);
        return newInstance;
    }

    private java.lang.Object j(com.google.crypto.tink.shaded.protobuf.e0 e0Var, com.google.crypto.tink.shaded.protobuf.C1826p c1826p) {
        java.lang.Object newInstance = e0Var.newInstance();
        h(newInstance, e0Var, c1826p);
        e0Var.makeImmutable(newInstance);
        return newInstance;
    }

    private void l(int i9) {
        if (this.f21618a.d() != i9) {
            throw com.google.crypto.tink.shaded.protobuf.A.m();
        }
    }

    private void m(int i9) {
        if (com.google.crypto.tink.shaded.protobuf.q0.b(this.f21619b) != i9) {
            throw com.google.crypto.tink.shaded.protobuf.A.e();
        }
    }

    private void n(int i9) {
        if ((i9 & 3) != 0) {
            throw com.google.crypto.tink.shaded.protobuf.A.h();
        }
    }

    private void o(int i9) {
        if ((i9 & 7) != 0) {
            throw com.google.crypto.tink.shaded.protobuf.A.h();
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public void a(java.lang.Object obj, com.google.crypto.tink.shaded.protobuf.e0 e0Var, com.google.crypto.tink.shaded.protobuf.C1826p c1826p) {
        m(2);
        h(obj, e0Var, c1826p);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public void b(java.util.List list, com.google.crypto.tink.shaded.protobuf.e0 e0Var, com.google.crypto.tink.shaded.protobuf.C1826p c1826p) {
        int B9;
        if (com.google.crypto.tink.shaded.protobuf.q0.b(this.f21619b) != 2) {
            throw com.google.crypto.tink.shaded.protobuf.A.e();
        }
        int i9 = this.f21619b;
        do {
            list.add(j(e0Var, c1826p));
            if (this.f21618a.e() || this.f21621d != 0) {
                return;
            } else {
                B9 = this.f21618a.B();
            }
        } while (B9 == i9);
        this.f21621d = B9;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public void c(java.lang.Object obj, com.google.crypto.tink.shaded.protobuf.e0 e0Var, com.google.crypto.tink.shaded.protobuf.C1826p c1826p) {
        m(3);
        g(obj, e0Var, c1826p);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public void d(java.util.Map map, com.google.crypto.tink.shaded.protobuf.H.a aVar, com.google.crypto.tink.shaded.protobuf.C1826p c1826p) {
        m(2);
        this.f21618a.l(this.f21618a.C());
        throw null;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public void e(java.util.List list, com.google.crypto.tink.shaded.protobuf.e0 e0Var, com.google.crypto.tink.shaded.protobuf.C1826p c1826p) {
        int B9;
        if (com.google.crypto.tink.shaded.protobuf.q0.b(this.f21619b) != 3) {
            throw com.google.crypto.tink.shaded.protobuf.A.e();
        }
        int i9 = this.f21619b;
        do {
            list.add(i(e0Var, c1826p));
            if (this.f21618a.e() || this.f21621d != 0) {
                return;
            } else {
                B9 = this.f21618a.B();
            }
        } while (B9 == i9);
        this.f21621d = B9;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public int getFieldNumber() {
        int i9 = this.f21621d;
        if (i9 != 0) {
            this.f21619b = i9;
            this.f21621d = 0;
        } else {
            this.f21619b = this.f21618a.B();
        }
        int i10 = this.f21619b;
        return (i10 == 0 || i10 == this.f21620c) ? com.google.protobuf.Reader.READ_DONE : com.google.crypto.tink.shaded.protobuf.q0.a(i10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public int getTag() {
        return this.f21619b;
    }

    public void k(java.util.List list, boolean z9) {
        int B9;
        int B10;
        if (com.google.crypto.tink.shaded.protobuf.q0.b(this.f21619b) != 2) {
            throw com.google.crypto.tink.shaded.protobuf.A.e();
        }
        if (!(list instanceof com.google.crypto.tink.shaded.protobuf.D) || z9) {
            do {
                list.add(z9 ? readStringRequireUtf8() : readString());
                if (this.f21618a.e()) {
                    return;
                } else {
                    B9 = this.f21618a.B();
                }
            } while (B9 == this.f21619b);
            this.f21621d = B9;
            return;
        }
        com.google.crypto.tink.shaded.protobuf.D d9 = (com.google.crypto.tink.shaded.protobuf.D) list;
        do {
            d9.J1(readBytes());
            if (this.f21618a.e()) {
                return;
            } else {
                B10 = this.f21618a.B();
            }
        } while (B10 == this.f21619b);
        this.f21621d = B10;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public boolean readBool() {
        m(0);
        return this.f21618a.m();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public void readBoolList(java.util.List list) {
        int B9;
        int B10;
        if (!(list instanceof com.google.crypto.tink.shaded.protobuf.AbstractC1816f)) {
            int b9 = com.google.crypto.tink.shaded.protobuf.q0.b(this.f21619b);
            if (b9 == 0) {
                do {
                    list.add(java.lang.Boolean.valueOf(this.f21618a.m()));
                    if (this.f21618a.e()) {
                        return;
                    } else {
                        B9 = this.f21618a.B();
                    }
                } while (B9 == this.f21619b);
                this.f21621d = B9;
                return;
            }
            if (b9 != 2) {
                throw com.google.crypto.tink.shaded.protobuf.A.e();
            }
            int d9 = this.f21618a.d() + this.f21618a.C();
            do {
                list.add(java.lang.Boolean.valueOf(this.f21618a.m()));
            } while (this.f21618a.d() < d9);
            l(d9);
            return;
        }
        com.google.crypto.tink.shaded.protobuf.AbstractC1816f abstractC1816f = (com.google.crypto.tink.shaded.protobuf.AbstractC1816f) list;
        int b10 = com.google.crypto.tink.shaded.protobuf.q0.b(this.f21619b);
        if (b10 == 0) {
            do {
                abstractC1816f.addBoolean(this.f21618a.m());
                if (this.f21618a.e()) {
                    return;
                } else {
                    B10 = this.f21618a.B();
                }
            } while (B10 == this.f21619b);
            this.f21621d = B10;
            return;
        }
        if (b10 != 2) {
            throw com.google.crypto.tink.shaded.protobuf.A.e();
        }
        int d10 = this.f21618a.d() + this.f21618a.C();
        do {
            abstractC1816f.addBoolean(this.f21618a.m());
        } while (this.f21618a.d() < d10);
        l(d10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public com.google.crypto.tink.shaded.protobuf.AbstractC1818h readBytes() {
        m(2);
        return this.f21618a.n();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public void readBytesList(java.util.List list) {
        int B9;
        if (com.google.crypto.tink.shaded.protobuf.q0.b(this.f21619b) != 2) {
            throw com.google.crypto.tink.shaded.protobuf.A.e();
        }
        do {
            list.add(readBytes());
            if (this.f21618a.e()) {
                return;
            } else {
                B9 = this.f21618a.B();
            }
        } while (B9 == this.f21619b);
        this.f21621d = B9;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public double readDouble() {
        m(1);
        return this.f21618a.o();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public void readDoubleList(java.util.List list) {
        int B9;
        int B10;
        if (!(list instanceof com.google.crypto.tink.shaded.protobuf.AbstractC1823m)) {
            int b9 = com.google.crypto.tink.shaded.protobuf.q0.b(this.f21619b);
            if (b9 == 1) {
                do {
                    list.add(java.lang.Double.valueOf(this.f21618a.o()));
                    if (this.f21618a.e()) {
                        return;
                    } else {
                        B9 = this.f21618a.B();
                    }
                } while (B9 == this.f21619b);
                this.f21621d = B9;
                return;
            }
            if (b9 != 2) {
                throw com.google.crypto.tink.shaded.protobuf.A.e();
            }
            int C9 = this.f21618a.C();
            o(C9);
            int d9 = this.f21618a.d() + C9;
            do {
                list.add(java.lang.Double.valueOf(this.f21618a.o()));
            } while (this.f21618a.d() < d9);
            return;
        }
        com.google.crypto.tink.shaded.protobuf.AbstractC1823m abstractC1823m = (com.google.crypto.tink.shaded.protobuf.AbstractC1823m) list;
        int b10 = com.google.crypto.tink.shaded.protobuf.q0.b(this.f21619b);
        if (b10 == 1) {
            do {
                abstractC1823m.addDouble(this.f21618a.o());
                if (this.f21618a.e()) {
                    return;
                } else {
                    B10 = this.f21618a.B();
                }
            } while (B10 == this.f21619b);
            this.f21621d = B10;
            return;
        }
        if (b10 != 2) {
            throw com.google.crypto.tink.shaded.protobuf.A.e();
        }
        int C10 = this.f21618a.C();
        o(C10);
        int d10 = this.f21618a.d() + C10;
        do {
            abstractC1823m.addDouble(this.f21618a.o());
        } while (this.f21618a.d() < d10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public int readEnum() {
        m(0);
        return this.f21618a.p();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public void readEnumList(java.util.List list) {
        int B9;
        int B10;
        if (!(list instanceof com.google.crypto.tink.shaded.protobuf.AbstractC1834y)) {
            int b9 = com.google.crypto.tink.shaded.protobuf.q0.b(this.f21619b);
            if (b9 == 0) {
                do {
                    list.add(java.lang.Integer.valueOf(this.f21618a.p()));
                    if (this.f21618a.e()) {
                        return;
                    } else {
                        B9 = this.f21618a.B();
                    }
                } while (B9 == this.f21619b);
                this.f21621d = B9;
                return;
            }
            if (b9 != 2) {
                throw com.google.crypto.tink.shaded.protobuf.A.e();
            }
            int d9 = this.f21618a.d() + this.f21618a.C();
            do {
                list.add(java.lang.Integer.valueOf(this.f21618a.p()));
            } while (this.f21618a.d() < d9);
            l(d9);
            return;
        }
        com.google.crypto.tink.shaded.protobuf.AbstractC1834y abstractC1834y = (com.google.crypto.tink.shaded.protobuf.AbstractC1834y) list;
        int b10 = com.google.crypto.tink.shaded.protobuf.q0.b(this.f21619b);
        if (b10 == 0) {
            do {
                abstractC1834y.addInt(this.f21618a.p());
                if (this.f21618a.e()) {
                    return;
                } else {
                    B10 = this.f21618a.B();
                }
            } while (B10 == this.f21619b);
            this.f21621d = B10;
            return;
        }
        if (b10 != 2) {
            throw com.google.crypto.tink.shaded.protobuf.A.e();
        }
        int d10 = this.f21618a.d() + this.f21618a.C();
        do {
            abstractC1834y.addInt(this.f21618a.p());
        } while (this.f21618a.d() < d10);
        l(d10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public int readFixed32() {
        m(5);
        return this.f21618a.q();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public void readFixed32List(java.util.List list) {
        int B9;
        int B10;
        if (!(list instanceof com.google.crypto.tink.shaded.protobuf.AbstractC1834y)) {
            int b9 = com.google.crypto.tink.shaded.protobuf.q0.b(this.f21619b);
            if (b9 == 2) {
                int C9 = this.f21618a.C();
                n(C9);
                int d9 = this.f21618a.d() + C9;
                do {
                    list.add(java.lang.Integer.valueOf(this.f21618a.q()));
                } while (this.f21618a.d() < d9);
                return;
            }
            if (b9 != 5) {
                throw com.google.crypto.tink.shaded.protobuf.A.e();
            }
            do {
                list.add(java.lang.Integer.valueOf(this.f21618a.q()));
                if (this.f21618a.e()) {
                    return;
                } else {
                    B9 = this.f21618a.B();
                }
            } while (B9 == this.f21619b);
            this.f21621d = B9;
            return;
        }
        com.google.crypto.tink.shaded.protobuf.AbstractC1834y abstractC1834y = (com.google.crypto.tink.shaded.protobuf.AbstractC1834y) list;
        int b10 = com.google.crypto.tink.shaded.protobuf.q0.b(this.f21619b);
        if (b10 == 2) {
            int C10 = this.f21618a.C();
            n(C10);
            int d10 = this.f21618a.d() + C10;
            do {
                abstractC1834y.addInt(this.f21618a.q());
            } while (this.f21618a.d() < d10);
            return;
        }
        if (b10 != 5) {
            throw com.google.crypto.tink.shaded.protobuf.A.e();
        }
        do {
            abstractC1834y.addInt(this.f21618a.q());
            if (this.f21618a.e()) {
                return;
            } else {
                B10 = this.f21618a.B();
            }
        } while (B10 == this.f21619b);
        this.f21621d = B10;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public long readFixed64() {
        m(1);
        return this.f21618a.r();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public void readFixed64List(java.util.List list) {
        int B9;
        int B10;
        if (!(list instanceof com.google.crypto.tink.shaded.protobuf.F)) {
            int b9 = com.google.crypto.tink.shaded.protobuf.q0.b(this.f21619b);
            if (b9 == 1) {
                do {
                    list.add(java.lang.Long.valueOf(this.f21618a.r()));
                    if (this.f21618a.e()) {
                        return;
                    } else {
                        B9 = this.f21618a.B();
                    }
                } while (B9 == this.f21619b);
                this.f21621d = B9;
                return;
            }
            if (b9 != 2) {
                throw com.google.crypto.tink.shaded.protobuf.A.e();
            }
            int C9 = this.f21618a.C();
            o(C9);
            int d9 = this.f21618a.d() + C9;
            do {
                list.add(java.lang.Long.valueOf(this.f21618a.r()));
            } while (this.f21618a.d() < d9);
            return;
        }
        com.google.crypto.tink.shaded.protobuf.F f9 = (com.google.crypto.tink.shaded.protobuf.F) list;
        int b10 = com.google.crypto.tink.shaded.protobuf.q0.b(this.f21619b);
        if (b10 == 1) {
            do {
                f9.addLong(this.f21618a.r());
                if (this.f21618a.e()) {
                    return;
                } else {
                    B10 = this.f21618a.B();
                }
            } while (B10 == this.f21619b);
            this.f21621d = B10;
            return;
        }
        if (b10 != 2) {
            throw com.google.crypto.tink.shaded.protobuf.A.e();
        }
        int C10 = this.f21618a.C();
        o(C10);
        int d10 = this.f21618a.d() + C10;
        do {
            f9.addLong(this.f21618a.r());
        } while (this.f21618a.d() < d10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public float readFloat() {
        m(5);
        return this.f21618a.s();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public void readFloatList(java.util.List list) {
        int B9;
        int B10;
        if (!(list instanceof com.google.crypto.tink.shaded.protobuf.AbstractC1831v)) {
            int b9 = com.google.crypto.tink.shaded.protobuf.q0.b(this.f21619b);
            if (b9 == 2) {
                int C9 = this.f21618a.C();
                n(C9);
                int d9 = this.f21618a.d() + C9;
                do {
                    list.add(java.lang.Float.valueOf(this.f21618a.s()));
                } while (this.f21618a.d() < d9);
                return;
            }
            if (b9 != 5) {
                throw com.google.crypto.tink.shaded.protobuf.A.e();
            }
            do {
                list.add(java.lang.Float.valueOf(this.f21618a.s()));
                if (this.f21618a.e()) {
                    return;
                } else {
                    B9 = this.f21618a.B();
                }
            } while (B9 == this.f21619b);
            this.f21621d = B9;
            return;
        }
        com.google.crypto.tink.shaded.protobuf.AbstractC1831v abstractC1831v = (com.google.crypto.tink.shaded.protobuf.AbstractC1831v) list;
        int b10 = com.google.crypto.tink.shaded.protobuf.q0.b(this.f21619b);
        if (b10 == 2) {
            int C10 = this.f21618a.C();
            n(C10);
            int d10 = this.f21618a.d() + C10;
            do {
                abstractC1831v.addFloat(this.f21618a.s());
            } while (this.f21618a.d() < d10);
            return;
        }
        if (b10 != 5) {
            throw com.google.crypto.tink.shaded.protobuf.A.e();
        }
        do {
            abstractC1831v.addFloat(this.f21618a.s());
            if (this.f21618a.e()) {
                return;
            } else {
                B10 = this.f21618a.B();
            }
        } while (B10 == this.f21619b);
        this.f21621d = B10;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public int readInt32() {
        m(0);
        return this.f21618a.t();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public void readInt32List(java.util.List list) {
        int B9;
        int B10;
        if (!(list instanceof com.google.crypto.tink.shaded.protobuf.AbstractC1834y)) {
            int b9 = com.google.crypto.tink.shaded.protobuf.q0.b(this.f21619b);
            if (b9 == 0) {
                do {
                    list.add(java.lang.Integer.valueOf(this.f21618a.t()));
                    if (this.f21618a.e()) {
                        return;
                    } else {
                        B9 = this.f21618a.B();
                    }
                } while (B9 == this.f21619b);
                this.f21621d = B9;
                return;
            }
            if (b9 != 2) {
                throw com.google.crypto.tink.shaded.protobuf.A.e();
            }
            int d9 = this.f21618a.d() + this.f21618a.C();
            do {
                list.add(java.lang.Integer.valueOf(this.f21618a.t()));
            } while (this.f21618a.d() < d9);
            l(d9);
            return;
        }
        com.google.crypto.tink.shaded.protobuf.AbstractC1834y abstractC1834y = (com.google.crypto.tink.shaded.protobuf.AbstractC1834y) list;
        int b10 = com.google.crypto.tink.shaded.protobuf.q0.b(this.f21619b);
        if (b10 == 0) {
            do {
                abstractC1834y.addInt(this.f21618a.t());
                if (this.f21618a.e()) {
                    return;
                } else {
                    B10 = this.f21618a.B();
                }
            } while (B10 == this.f21619b);
            this.f21621d = B10;
            return;
        }
        if (b10 != 2) {
            throw com.google.crypto.tink.shaded.protobuf.A.e();
        }
        int d10 = this.f21618a.d() + this.f21618a.C();
        do {
            abstractC1834y.addInt(this.f21618a.t());
        } while (this.f21618a.d() < d10);
        l(d10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public long readInt64() {
        m(0);
        return this.f21618a.u();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public void readInt64List(java.util.List list) {
        int B9;
        int B10;
        if (!(list instanceof com.google.crypto.tink.shaded.protobuf.F)) {
            int b9 = com.google.crypto.tink.shaded.protobuf.q0.b(this.f21619b);
            if (b9 == 0) {
                do {
                    list.add(java.lang.Long.valueOf(this.f21618a.u()));
                    if (this.f21618a.e()) {
                        return;
                    } else {
                        B9 = this.f21618a.B();
                    }
                } while (B9 == this.f21619b);
                this.f21621d = B9;
                return;
            }
            if (b9 != 2) {
                throw com.google.crypto.tink.shaded.protobuf.A.e();
            }
            int d9 = this.f21618a.d() + this.f21618a.C();
            do {
                list.add(java.lang.Long.valueOf(this.f21618a.u()));
            } while (this.f21618a.d() < d9);
            l(d9);
            return;
        }
        com.google.crypto.tink.shaded.protobuf.F f9 = (com.google.crypto.tink.shaded.protobuf.F) list;
        int b10 = com.google.crypto.tink.shaded.protobuf.q0.b(this.f21619b);
        if (b10 == 0) {
            do {
                f9.addLong(this.f21618a.u());
                if (this.f21618a.e()) {
                    return;
                } else {
                    B10 = this.f21618a.B();
                }
            } while (B10 == this.f21619b);
            this.f21621d = B10;
            return;
        }
        if (b10 != 2) {
            throw com.google.crypto.tink.shaded.protobuf.A.e();
        }
        int d10 = this.f21618a.d() + this.f21618a.C();
        do {
            f9.addLong(this.f21618a.u());
        } while (this.f21618a.d() < d10);
        l(d10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public int readSFixed32() {
        m(5);
        return this.f21618a.v();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public void readSFixed32List(java.util.List list) {
        int B9;
        int B10;
        if (!(list instanceof com.google.crypto.tink.shaded.protobuf.AbstractC1834y)) {
            int b9 = com.google.crypto.tink.shaded.protobuf.q0.b(this.f21619b);
            if (b9 == 2) {
                int C9 = this.f21618a.C();
                n(C9);
                int d9 = this.f21618a.d() + C9;
                do {
                    list.add(java.lang.Integer.valueOf(this.f21618a.v()));
                } while (this.f21618a.d() < d9);
                return;
            }
            if (b9 != 5) {
                throw com.google.crypto.tink.shaded.protobuf.A.e();
            }
            do {
                list.add(java.lang.Integer.valueOf(this.f21618a.v()));
                if (this.f21618a.e()) {
                    return;
                } else {
                    B9 = this.f21618a.B();
                }
            } while (B9 == this.f21619b);
            this.f21621d = B9;
            return;
        }
        com.google.crypto.tink.shaded.protobuf.AbstractC1834y abstractC1834y = (com.google.crypto.tink.shaded.protobuf.AbstractC1834y) list;
        int b10 = com.google.crypto.tink.shaded.protobuf.q0.b(this.f21619b);
        if (b10 == 2) {
            int C10 = this.f21618a.C();
            n(C10);
            int d10 = this.f21618a.d() + C10;
            do {
                abstractC1834y.addInt(this.f21618a.v());
            } while (this.f21618a.d() < d10);
            return;
        }
        if (b10 != 5) {
            throw com.google.crypto.tink.shaded.protobuf.A.e();
        }
        do {
            abstractC1834y.addInt(this.f21618a.v());
            if (this.f21618a.e()) {
                return;
            } else {
                B10 = this.f21618a.B();
            }
        } while (B10 == this.f21619b);
        this.f21621d = B10;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public long readSFixed64() {
        m(1);
        return this.f21618a.w();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public void readSFixed64List(java.util.List list) {
        int B9;
        int B10;
        if (!(list instanceof com.google.crypto.tink.shaded.protobuf.F)) {
            int b9 = com.google.crypto.tink.shaded.protobuf.q0.b(this.f21619b);
            if (b9 == 1) {
                do {
                    list.add(java.lang.Long.valueOf(this.f21618a.w()));
                    if (this.f21618a.e()) {
                        return;
                    } else {
                        B9 = this.f21618a.B();
                    }
                } while (B9 == this.f21619b);
                this.f21621d = B9;
                return;
            }
            if (b9 != 2) {
                throw com.google.crypto.tink.shaded.protobuf.A.e();
            }
            int C9 = this.f21618a.C();
            o(C9);
            int d9 = this.f21618a.d() + C9;
            do {
                list.add(java.lang.Long.valueOf(this.f21618a.w()));
            } while (this.f21618a.d() < d9);
            return;
        }
        com.google.crypto.tink.shaded.protobuf.F f9 = (com.google.crypto.tink.shaded.protobuf.F) list;
        int b10 = com.google.crypto.tink.shaded.protobuf.q0.b(this.f21619b);
        if (b10 == 1) {
            do {
                f9.addLong(this.f21618a.w());
                if (this.f21618a.e()) {
                    return;
                } else {
                    B10 = this.f21618a.B();
                }
            } while (B10 == this.f21619b);
            this.f21621d = B10;
            return;
        }
        if (b10 != 2) {
            throw com.google.crypto.tink.shaded.protobuf.A.e();
        }
        int C10 = this.f21618a.C();
        o(C10);
        int d10 = this.f21618a.d() + C10;
        do {
            f9.addLong(this.f21618a.w());
        } while (this.f21618a.d() < d10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public int readSInt32() {
        m(0);
        return this.f21618a.x();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public void readSInt32List(java.util.List list) {
        int B9;
        int B10;
        if (!(list instanceof com.google.crypto.tink.shaded.protobuf.AbstractC1834y)) {
            int b9 = com.google.crypto.tink.shaded.protobuf.q0.b(this.f21619b);
            if (b9 == 0) {
                do {
                    list.add(java.lang.Integer.valueOf(this.f21618a.x()));
                    if (this.f21618a.e()) {
                        return;
                    } else {
                        B9 = this.f21618a.B();
                    }
                } while (B9 == this.f21619b);
                this.f21621d = B9;
                return;
            }
            if (b9 != 2) {
                throw com.google.crypto.tink.shaded.protobuf.A.e();
            }
            int d9 = this.f21618a.d() + this.f21618a.C();
            do {
                list.add(java.lang.Integer.valueOf(this.f21618a.x()));
            } while (this.f21618a.d() < d9);
            l(d9);
            return;
        }
        com.google.crypto.tink.shaded.protobuf.AbstractC1834y abstractC1834y = (com.google.crypto.tink.shaded.protobuf.AbstractC1834y) list;
        int b10 = com.google.crypto.tink.shaded.protobuf.q0.b(this.f21619b);
        if (b10 == 0) {
            do {
                abstractC1834y.addInt(this.f21618a.x());
                if (this.f21618a.e()) {
                    return;
                } else {
                    B10 = this.f21618a.B();
                }
            } while (B10 == this.f21619b);
            this.f21621d = B10;
            return;
        }
        if (b10 != 2) {
            throw com.google.crypto.tink.shaded.protobuf.A.e();
        }
        int d10 = this.f21618a.d() + this.f21618a.C();
        do {
            abstractC1834y.addInt(this.f21618a.x());
        } while (this.f21618a.d() < d10);
        l(d10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public long readSInt64() {
        m(0);
        return this.f21618a.y();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public void readSInt64List(java.util.List list) {
        int B9;
        int B10;
        if (!(list instanceof com.google.crypto.tink.shaded.protobuf.F)) {
            int b9 = com.google.crypto.tink.shaded.protobuf.q0.b(this.f21619b);
            if (b9 == 0) {
                do {
                    list.add(java.lang.Long.valueOf(this.f21618a.y()));
                    if (this.f21618a.e()) {
                        return;
                    } else {
                        B9 = this.f21618a.B();
                    }
                } while (B9 == this.f21619b);
                this.f21621d = B9;
                return;
            }
            if (b9 != 2) {
                throw com.google.crypto.tink.shaded.protobuf.A.e();
            }
            int d9 = this.f21618a.d() + this.f21618a.C();
            do {
                list.add(java.lang.Long.valueOf(this.f21618a.y()));
            } while (this.f21618a.d() < d9);
            l(d9);
            return;
        }
        com.google.crypto.tink.shaded.protobuf.F f9 = (com.google.crypto.tink.shaded.protobuf.F) list;
        int b10 = com.google.crypto.tink.shaded.protobuf.q0.b(this.f21619b);
        if (b10 == 0) {
            do {
                f9.addLong(this.f21618a.y());
                if (this.f21618a.e()) {
                    return;
                } else {
                    B10 = this.f21618a.B();
                }
            } while (B10 == this.f21619b);
            this.f21621d = B10;
            return;
        }
        if (b10 != 2) {
            throw com.google.crypto.tink.shaded.protobuf.A.e();
        }
        int d10 = this.f21618a.d() + this.f21618a.C();
        do {
            f9.addLong(this.f21618a.y());
        } while (this.f21618a.d() < d10);
        l(d10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public java.lang.String readString() {
        m(2);
        return this.f21618a.z();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public void readStringList(java.util.List list) {
        k(list, false);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public void readStringListRequireUtf8(java.util.List list) {
        k(list, true);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public java.lang.String readStringRequireUtf8() {
        m(2);
        return this.f21618a.A();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public int readUInt32() {
        m(0);
        return this.f21618a.C();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public void readUInt32List(java.util.List list) {
        int B9;
        int B10;
        if (!(list instanceof com.google.crypto.tink.shaded.protobuf.AbstractC1834y)) {
            int b9 = com.google.crypto.tink.shaded.protobuf.q0.b(this.f21619b);
            if (b9 == 0) {
                do {
                    list.add(java.lang.Integer.valueOf(this.f21618a.C()));
                    if (this.f21618a.e()) {
                        return;
                    } else {
                        B9 = this.f21618a.B();
                    }
                } while (B9 == this.f21619b);
                this.f21621d = B9;
                return;
            }
            if (b9 != 2) {
                throw com.google.crypto.tink.shaded.protobuf.A.e();
            }
            int d9 = this.f21618a.d() + this.f21618a.C();
            do {
                list.add(java.lang.Integer.valueOf(this.f21618a.C()));
            } while (this.f21618a.d() < d9);
            l(d9);
            return;
        }
        com.google.crypto.tink.shaded.protobuf.AbstractC1834y abstractC1834y = (com.google.crypto.tink.shaded.protobuf.AbstractC1834y) list;
        int b10 = com.google.crypto.tink.shaded.protobuf.q0.b(this.f21619b);
        if (b10 == 0) {
            do {
                abstractC1834y.addInt(this.f21618a.C());
                if (this.f21618a.e()) {
                    return;
                } else {
                    B10 = this.f21618a.B();
                }
            } while (B10 == this.f21619b);
            this.f21621d = B10;
            return;
        }
        if (b10 != 2) {
            throw com.google.crypto.tink.shaded.protobuf.A.e();
        }
        int d10 = this.f21618a.d() + this.f21618a.C();
        do {
            abstractC1834y.addInt(this.f21618a.C());
        } while (this.f21618a.d() < d10);
        l(d10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public long readUInt64() {
        m(0);
        return this.f21618a.D();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public void readUInt64List(java.util.List list) {
        int B9;
        int B10;
        if (!(list instanceof com.google.crypto.tink.shaded.protobuf.F)) {
            int b9 = com.google.crypto.tink.shaded.protobuf.q0.b(this.f21619b);
            if (b9 == 0) {
                do {
                    list.add(java.lang.Long.valueOf(this.f21618a.D()));
                    if (this.f21618a.e()) {
                        return;
                    } else {
                        B9 = this.f21618a.B();
                    }
                } while (B9 == this.f21619b);
                this.f21621d = B9;
                return;
            }
            if (b9 != 2) {
                throw com.google.crypto.tink.shaded.protobuf.A.e();
            }
            int d9 = this.f21618a.d() + this.f21618a.C();
            do {
                list.add(java.lang.Long.valueOf(this.f21618a.D()));
            } while (this.f21618a.d() < d9);
            l(d9);
            return;
        }
        com.google.crypto.tink.shaded.protobuf.F f9 = (com.google.crypto.tink.shaded.protobuf.F) list;
        int b10 = com.google.crypto.tink.shaded.protobuf.q0.b(this.f21619b);
        if (b10 == 0) {
            do {
                f9.addLong(this.f21618a.D());
                if (this.f21618a.e()) {
                    return;
                } else {
                    B10 = this.f21618a.B();
                }
            } while (B10 == this.f21619b);
            this.f21621d = B10;
            return;
        }
        if (b10 != 2) {
            throw com.google.crypto.tink.shaded.protobuf.A.e();
        }
        int d10 = this.f21618a.d() + this.f21618a.C();
        do {
            f9.addLong(this.f21618a.D());
        } while (this.f21618a.d() < d10);
        l(d10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public boolean skipField() {
        int i9;
        if (this.f21618a.e() || (i9 = this.f21619b) == this.f21620c) {
            return false;
        }
        return this.f21618a.E(i9);
    }
}
