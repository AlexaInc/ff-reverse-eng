package com.google.crypto.tink.shaded.protobuf;

/* renamed from: com.google.crypto.tink.shaded.protobuf.l, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
final class C1822l implements com.google.crypto.tink.shaded.protobuf.r0 {

    /* renamed from: a, reason: collision with root package name */
    private final com.google.crypto.tink.shaded.protobuf.AbstractC1821k f21631a;

    /* renamed from: com.google.crypto.tink.shaded.protobuf.l$a */
    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f21632a;

        static {
            int[] iArr = new int[com.google.crypto.tink.shaded.protobuf.q0.b.values().length];
            f21632a = iArr;
            try {
                iArr[com.google.crypto.tink.shaded.protobuf.q0.b.f21693j.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                f21632a[com.google.crypto.tink.shaded.protobuf.q0.b.f21692i.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                f21632a[com.google.crypto.tink.shaded.protobuf.q0.b.f21690g.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                f21632a[com.google.crypto.tink.shaded.protobuf.q0.b.f21682X.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            try {
                f21632a[com.google.crypto.tink.shaded.protobuf.q0.b.f21685Z.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError unused5) {
            }
            try {
                f21632a[com.google.crypto.tink.shaded.protobuf.q0.b.f21698x.ordinal()] = 6;
            } catch (java.lang.NoSuchFieldError unused6) {
            }
            try {
                f21632a[com.google.crypto.tink.shaded.protobuf.q0.b.f21691h.ordinal()] = 7;
            } catch (java.lang.NoSuchFieldError unused7) {
            }
            try {
                f21632a[com.google.crypto.tink.shaded.protobuf.q0.b.f21688e.ordinal()] = 8;
            } catch (java.lang.NoSuchFieldError unused8) {
            }
            try {
                f21632a[com.google.crypto.tink.shaded.protobuf.q0.b.f21684Y.ordinal()] = 9;
            } catch (java.lang.NoSuchFieldError unused9) {
            }
            try {
                f21632a[com.google.crypto.tink.shaded.protobuf.q0.b.f21681W0.ordinal()] = 10;
            } catch (java.lang.NoSuchFieldError unused10) {
            }
            try {
                f21632a[com.google.crypto.tink.shaded.protobuf.q0.b.f21689f.ordinal()] = 11;
            } catch (java.lang.NoSuchFieldError unused11) {
            }
            try {
                f21632a[com.google.crypto.tink.shaded.protobuf.q0.b.f21694k.ordinal()] = 12;
            } catch (java.lang.NoSuchFieldError unused12) {
            }
        }
    }

    private C1822l(com.google.crypto.tink.shaded.protobuf.AbstractC1821k abstractC1821k) {
        com.google.crypto.tink.shaded.protobuf.AbstractC1821k abstractC1821k2 = (com.google.crypto.tink.shaded.protobuf.AbstractC1821k) com.google.crypto.tink.shaded.protobuf.AbstractC1835z.b(abstractC1821k, "output");
        this.f21631a = abstractC1821k2;
        abstractC1821k2.f21625a = this;
    }

    public static com.google.crypto.tink.shaded.protobuf.C1822l g(com.google.crypto.tink.shaded.protobuf.AbstractC1821k abstractC1821k) {
        com.google.crypto.tink.shaded.protobuf.C1822l c1822l = abstractC1821k.f21625a;
        return c1822l != null ? c1822l : new com.google.crypto.tink.shaded.protobuf.C1822l(abstractC1821k);
    }

    private void h(int i9, com.google.crypto.tink.shaded.protobuf.H.a aVar, java.util.Map map) {
        int[] iArr = com.google.crypto.tink.shaded.protobuf.C1822l.a.f21632a;
        throw null;
    }

    private void i(int i9, java.lang.Object obj) {
        if (obj instanceof java.lang.String) {
            this.f21631a.C0(i9, (java.lang.String) obj);
        } else {
            this.f21631a.a0(i9, (com.google.crypto.tink.shaded.protobuf.AbstractC1818h) obj);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r0
    public void a(int i9, java.lang.Object obj, com.google.crypto.tink.shaded.protobuf.e0 e0Var) {
        this.f21631a.r0(i9, (com.google.crypto.tink.shaded.protobuf.O) obj, e0Var);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r0
    public void b(int i9, com.google.crypto.tink.shaded.protobuf.H.a aVar, java.util.Map map) {
        if (this.f21631a.T()) {
            h(i9, aVar, map);
            return;
        }
        for (java.util.Map.Entry entry : map.entrySet()) {
            this.f21631a.D0(i9, 2);
            this.f21631a.F0(com.google.crypto.tink.shaded.protobuf.H.a(aVar, entry.getKey(), entry.getValue()));
            com.google.crypto.tink.shaded.protobuf.H.b(this.f21631a, aVar, entry.getKey(), entry.getValue());
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r0
    public void c(int i9, java.lang.Object obj, com.google.crypto.tink.shaded.protobuf.e0 e0Var) {
        this.f21631a.l0(i9, (com.google.crypto.tink.shaded.protobuf.O) obj, e0Var);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r0
    public void d(int i9, java.util.List list, com.google.crypto.tink.shaded.protobuf.e0 e0Var) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            c(i9, list.get(i10), e0Var);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r0
    public void e(int i9, java.util.List list, com.google.crypto.tink.shaded.protobuf.e0 e0Var) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            a(i9, list.get(i10), e0Var);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r0
    public void f(int i9, com.google.crypto.tink.shaded.protobuf.AbstractC1818h abstractC1818h) {
        this.f21631a.a0(i9, abstractC1818h);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r0
    public com.google.crypto.tink.shaded.protobuf.r0.a fieldOrder() {
        return com.google.crypto.tink.shaded.protobuf.r0.a.ASCENDING;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r0
    public void writeBool(int i9, boolean z9) {
        this.f21631a.Y(i9, z9);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r0
    public void writeBoolList(int i9, java.util.List list, boolean z9) {
        int i10 = 0;
        if (!z9) {
            while (i10 < list.size()) {
                this.f21631a.Y(i9, ((java.lang.Boolean) list.get(i10)).booleanValue());
                i10++;
            }
            return;
        }
        this.f21631a.D0(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            i11 += com.google.crypto.tink.shaded.protobuf.AbstractC1821k.e(((java.lang.Boolean) list.get(i12)).booleanValue());
        }
        this.f21631a.F0(i11);
        while (i10 < list.size()) {
            this.f21631a.Z(((java.lang.Boolean) list.get(i10)).booleanValue());
            i10++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r0
    public void writeBytesList(int i9, java.util.List list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            this.f21631a.a0(i9, (com.google.crypto.tink.shaded.protobuf.AbstractC1818h) list.get(i10));
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r0
    public void writeDouble(int i9, double d9) {
        this.f21631a.b0(i9, d9);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r0
    public void writeDoubleList(int i9, java.util.List list, boolean z9) {
        int i10 = 0;
        if (!z9) {
            while (i10 < list.size()) {
                this.f21631a.b0(i9, ((java.lang.Double) list.get(i10)).doubleValue());
                i10++;
            }
            return;
        }
        this.f21631a.D0(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            i11 += com.google.crypto.tink.shaded.protobuf.AbstractC1821k.i(((java.lang.Double) list.get(i12)).doubleValue());
        }
        this.f21631a.F0(i11);
        while (i10 < list.size()) {
            this.f21631a.c0(((java.lang.Double) list.get(i10)).doubleValue());
            i10++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r0
    public void writeEndGroup(int i9) {
        this.f21631a.D0(i9, 4);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r0
    public void writeEnum(int i9, int i10) {
        this.f21631a.d0(i9, i10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r0
    public void writeEnumList(int i9, java.util.List list, boolean z9) {
        int i10 = 0;
        if (!z9) {
            while (i10 < list.size()) {
                this.f21631a.d0(i9, ((java.lang.Integer) list.get(i10)).intValue());
                i10++;
            }
            return;
        }
        this.f21631a.D0(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            i11 += com.google.crypto.tink.shaded.protobuf.AbstractC1821k.k(((java.lang.Integer) list.get(i12)).intValue());
        }
        this.f21631a.F0(i11);
        while (i10 < list.size()) {
            this.f21631a.e0(((java.lang.Integer) list.get(i10)).intValue());
            i10++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r0
    public void writeFixed32(int i9, int i10) {
        this.f21631a.f0(i9, i10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r0
    public void writeFixed32List(int i9, java.util.List list, boolean z9) {
        int i10 = 0;
        if (!z9) {
            while (i10 < list.size()) {
                this.f21631a.f0(i9, ((java.lang.Integer) list.get(i10)).intValue());
                i10++;
            }
            return;
        }
        this.f21631a.D0(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            i11 += com.google.crypto.tink.shaded.protobuf.AbstractC1821k.m(((java.lang.Integer) list.get(i12)).intValue());
        }
        this.f21631a.F0(i11);
        while (i10 < list.size()) {
            this.f21631a.g0(((java.lang.Integer) list.get(i10)).intValue());
            i10++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r0
    public void writeFixed64(int i9, long j9) {
        this.f21631a.h0(i9, j9);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r0
    public void writeFixed64List(int i9, java.util.List list, boolean z9) {
        int i10 = 0;
        if (!z9) {
            while (i10 < list.size()) {
                this.f21631a.h0(i9, ((java.lang.Long) list.get(i10)).longValue());
                i10++;
            }
            return;
        }
        this.f21631a.D0(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            i11 += com.google.crypto.tink.shaded.protobuf.AbstractC1821k.o(((java.lang.Long) list.get(i12)).longValue());
        }
        this.f21631a.F0(i11);
        while (i10 < list.size()) {
            this.f21631a.i0(((java.lang.Long) list.get(i10)).longValue());
            i10++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r0
    public void writeFloat(int i9, float f9) {
        this.f21631a.j0(i9, f9);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r0
    public void writeFloatList(int i9, java.util.List list, boolean z9) {
        int i10 = 0;
        if (!z9) {
            while (i10 < list.size()) {
                this.f21631a.j0(i9, ((java.lang.Float) list.get(i10)).floatValue());
                i10++;
            }
            return;
        }
        this.f21631a.D0(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            i11 += com.google.crypto.tink.shaded.protobuf.AbstractC1821k.q(((java.lang.Float) list.get(i12)).floatValue());
        }
        this.f21631a.F0(i11);
        while (i10 < list.size()) {
            this.f21631a.k0(((java.lang.Float) list.get(i10)).floatValue());
            i10++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r0
    public void writeInt32(int i9, int i10) {
        this.f21631a.n0(i9, i10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r0
    public void writeInt32List(int i9, java.util.List list, boolean z9) {
        int i10 = 0;
        if (!z9) {
            while (i10 < list.size()) {
                this.f21631a.n0(i9, ((java.lang.Integer) list.get(i10)).intValue());
                i10++;
            }
            return;
        }
        this.f21631a.D0(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            i11 += com.google.crypto.tink.shaded.protobuf.AbstractC1821k.u(((java.lang.Integer) list.get(i12)).intValue());
        }
        this.f21631a.F0(i11);
        while (i10 < list.size()) {
            this.f21631a.o0(((java.lang.Integer) list.get(i10)).intValue());
            i10++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r0
    public void writeInt64(int i9, long j9) {
        this.f21631a.p0(i9, j9);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r0
    public void writeInt64List(int i9, java.util.List list, boolean z9) {
        int i10 = 0;
        if (!z9) {
            while (i10 < list.size()) {
                this.f21631a.p0(i9, ((java.lang.Long) list.get(i10)).longValue());
                i10++;
            }
            return;
        }
        this.f21631a.D0(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            i11 += com.google.crypto.tink.shaded.protobuf.AbstractC1821k.w(((java.lang.Long) list.get(i12)).longValue());
        }
        this.f21631a.F0(i11);
        while (i10 < list.size()) {
            this.f21631a.q0(((java.lang.Long) list.get(i10)).longValue());
            i10++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r0
    public final void writeMessageSetItem(int i9, java.lang.Object obj) {
        if (obj instanceof com.google.crypto.tink.shaded.protobuf.AbstractC1818h) {
            this.f21631a.t0(i9, (com.google.crypto.tink.shaded.protobuf.AbstractC1818h) obj);
        } else {
            this.f21631a.s0(i9, (com.google.crypto.tink.shaded.protobuf.O) obj);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r0
    public void writeSFixed32(int i9, int i10) {
        this.f21631a.u0(i9, i10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r0
    public void writeSFixed32List(int i9, java.util.List list, boolean z9) {
        int i10 = 0;
        if (!z9) {
            while (i10 < list.size()) {
                this.f21631a.u0(i9, ((java.lang.Integer) list.get(i10)).intValue());
                i10++;
            }
            return;
        }
        this.f21631a.D0(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            i11 += com.google.crypto.tink.shaded.protobuf.AbstractC1821k.C(((java.lang.Integer) list.get(i12)).intValue());
        }
        this.f21631a.F0(i11);
        while (i10 < list.size()) {
            this.f21631a.v0(((java.lang.Integer) list.get(i10)).intValue());
            i10++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r0
    public void writeSFixed64(int i9, long j9) {
        this.f21631a.w0(i9, j9);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r0
    public void writeSFixed64List(int i9, java.util.List list, boolean z9) {
        int i10 = 0;
        if (!z9) {
            while (i10 < list.size()) {
                this.f21631a.w0(i9, ((java.lang.Long) list.get(i10)).longValue());
                i10++;
            }
            return;
        }
        this.f21631a.D0(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            i11 += com.google.crypto.tink.shaded.protobuf.AbstractC1821k.E(((java.lang.Long) list.get(i12)).longValue());
        }
        this.f21631a.F0(i11);
        while (i10 < list.size()) {
            this.f21631a.x0(((java.lang.Long) list.get(i10)).longValue());
            i10++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r0
    public void writeSInt32(int i9, int i10) {
        this.f21631a.y0(i9, i10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r0
    public void writeSInt32List(int i9, java.util.List list, boolean z9) {
        int i10 = 0;
        if (!z9) {
            while (i10 < list.size()) {
                this.f21631a.y0(i9, ((java.lang.Integer) list.get(i10)).intValue());
                i10++;
            }
            return;
        }
        this.f21631a.D0(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            i11 += com.google.crypto.tink.shaded.protobuf.AbstractC1821k.G(((java.lang.Integer) list.get(i12)).intValue());
        }
        this.f21631a.F0(i11);
        while (i10 < list.size()) {
            this.f21631a.z0(((java.lang.Integer) list.get(i10)).intValue());
            i10++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r0
    public void writeSInt64(int i9, long j9) {
        this.f21631a.A0(i9, j9);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r0
    public void writeSInt64List(int i9, java.util.List list, boolean z9) {
        int i10 = 0;
        if (!z9) {
            while (i10 < list.size()) {
                this.f21631a.A0(i9, ((java.lang.Long) list.get(i10)).longValue());
                i10++;
            }
            return;
        }
        this.f21631a.D0(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            i11 += com.google.crypto.tink.shaded.protobuf.AbstractC1821k.I(((java.lang.Long) list.get(i12)).longValue());
        }
        this.f21631a.F0(i11);
        while (i10 < list.size()) {
            this.f21631a.B0(((java.lang.Long) list.get(i10)).longValue());
            i10++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r0
    public void writeStartGroup(int i9) {
        this.f21631a.D0(i9, 3);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r0
    public void writeString(int i9, java.lang.String str) {
        this.f21631a.C0(i9, str);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r0
    public void writeStringList(int i9, java.util.List list) {
        int i10 = 0;
        if (!(list instanceof com.google.crypto.tink.shaded.protobuf.D)) {
            while (i10 < list.size()) {
                this.f21631a.C0(i9, (java.lang.String) list.get(i10));
                i10++;
            }
        } else {
            com.google.crypto.tink.shaded.protobuf.D d9 = (com.google.crypto.tink.shaded.protobuf.D) list;
            while (i10 < list.size()) {
                i(i9, d9.getRaw(i10));
                i10++;
            }
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r0
    public void writeUInt32(int i9, int i10) {
        this.f21631a.E0(i9, i10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r0
    public void writeUInt32List(int i9, java.util.List list, boolean z9) {
        int i10 = 0;
        if (!z9) {
            while (i10 < list.size()) {
                this.f21631a.E0(i9, ((java.lang.Integer) list.get(i10)).intValue());
                i10++;
            }
            return;
        }
        this.f21631a.D0(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            i11 += com.google.crypto.tink.shaded.protobuf.AbstractC1821k.N(((java.lang.Integer) list.get(i12)).intValue());
        }
        this.f21631a.F0(i11);
        while (i10 < list.size()) {
            this.f21631a.F0(((java.lang.Integer) list.get(i10)).intValue());
            i10++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r0
    public void writeUInt64(int i9, long j9) {
        this.f21631a.G0(i9, j9);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r0
    public void writeUInt64List(int i9, java.util.List list, boolean z9) {
        int i10 = 0;
        if (!z9) {
            while (i10 < list.size()) {
                this.f21631a.G0(i9, ((java.lang.Long) list.get(i10)).longValue());
                i10++;
            }
            return;
        }
        this.f21631a.D0(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            i11 += com.google.crypto.tink.shaded.protobuf.AbstractC1821k.P(((java.lang.Long) list.get(i12)).longValue());
        }
        this.f21631a.F0(i11);
        while (i10 < list.size()) {
            this.f21631a.H0(((java.lang.Long) list.get(i10)).longValue());
            i10++;
        }
    }
}
