package androidx.datastore.preferences.protobuf;

/* renamed from: androidx.datastore.preferences.protobuf.j, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C0819j implements androidx.datastore.preferences.protobuf.l0 {

    /* renamed from: a, reason: collision with root package name */
    private final androidx.datastore.preferences.protobuf.AbstractC0818i f9544a;

    /* renamed from: androidx.datastore.preferences.protobuf.j$a */
    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f9545a;

        static {
            int[] iArr = new int[androidx.datastore.preferences.protobuf.k0.b.values().length];
            f9545a = iArr;
            try {
                iArr[androidx.datastore.preferences.protobuf.k0.b.f9563j.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                f9545a[androidx.datastore.preferences.protobuf.k0.b.f9562i.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                f9545a[androidx.datastore.preferences.protobuf.k0.b.f9560g.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                f9545a[androidx.datastore.preferences.protobuf.k0.b.f9552X.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            try {
                f9545a[androidx.datastore.preferences.protobuf.k0.b.f9555Z.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError unused5) {
            }
            try {
                f9545a[androidx.datastore.preferences.protobuf.k0.b.f9568x.ordinal()] = 6;
            } catch (java.lang.NoSuchFieldError unused6) {
            }
            try {
                f9545a[androidx.datastore.preferences.protobuf.k0.b.f9561h.ordinal()] = 7;
            } catch (java.lang.NoSuchFieldError unused7) {
            }
            try {
                f9545a[androidx.datastore.preferences.protobuf.k0.b.f9558e.ordinal()] = 8;
            } catch (java.lang.NoSuchFieldError unused8) {
            }
            try {
                f9545a[androidx.datastore.preferences.protobuf.k0.b.f9554Y.ordinal()] = 9;
            } catch (java.lang.NoSuchFieldError unused9) {
            }
            try {
                f9545a[androidx.datastore.preferences.protobuf.k0.b.f9551W0.ordinal()] = 10;
            } catch (java.lang.NoSuchFieldError unused10) {
            }
            try {
                f9545a[androidx.datastore.preferences.protobuf.k0.b.f9559f.ordinal()] = 11;
            } catch (java.lang.NoSuchFieldError unused11) {
            }
            try {
                f9545a[androidx.datastore.preferences.protobuf.k0.b.f9564k.ordinal()] = 12;
            } catch (java.lang.NoSuchFieldError unused12) {
            }
        }
    }

    private C0819j(androidx.datastore.preferences.protobuf.AbstractC0818i abstractC0818i) {
        androidx.datastore.preferences.protobuf.AbstractC0818i abstractC0818i2 = (androidx.datastore.preferences.protobuf.AbstractC0818i) androidx.datastore.preferences.protobuf.AbstractC0829u.b(abstractC0818i, "output");
        this.f9544a = abstractC0818i2;
        abstractC0818i2.f9513a = this;
    }

    public static androidx.datastore.preferences.protobuf.C0819j g(androidx.datastore.preferences.protobuf.AbstractC0818i abstractC0818i) {
        androidx.datastore.preferences.protobuf.C0819j c0819j = abstractC0818i.f9513a;
        return c0819j != null ? c0819j : new androidx.datastore.preferences.protobuf.C0819j(abstractC0818i);
    }

    private void h(int i9, java.util.List list, boolean z9) {
        int i10 = 0;
        if (!z9) {
            while (i10 < list.size()) {
                this.f9544a.a0(i9, ((java.lang.Boolean) list.get(i10)).booleanValue());
                i10++;
            }
            return;
        }
        this.f9544a.M0(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            i11 += androidx.datastore.preferences.protobuf.AbstractC0818i.d(((java.lang.Boolean) list.get(i12)).booleanValue());
        }
        this.f9544a.O0(i11);
        while (i10 < list.size()) {
            this.f9544a.b0(((java.lang.Boolean) list.get(i10)).booleanValue());
            i10++;
        }
    }

    private void i(int i9, boolean z9, java.lang.Object obj, androidx.datastore.preferences.protobuf.C.a aVar) {
        this.f9544a.M0(i9, 2);
        this.f9544a.O0(androidx.datastore.preferences.protobuf.C.b(aVar, java.lang.Boolean.valueOf(z9), obj));
        androidx.datastore.preferences.protobuf.C.e(this.f9544a, aVar, java.lang.Boolean.valueOf(z9), obj);
    }

    private void j(int i9, androidx.datastore.preferences.protobuf.C.a aVar, java.util.Map map) {
        int size = map.size();
        int[] iArr = new int[size];
        java.util.Iterator it = map.keySet().iterator();
        int i10 = 0;
        while (it.hasNext()) {
            iArr[i10] = ((java.lang.Integer) it.next()).intValue();
            i10++;
        }
        java.util.Arrays.sort(iArr);
        for (int i11 = 0; i11 < size; i11++) {
            int i12 = iArr[i11];
            java.lang.Object obj = map.get(java.lang.Integer.valueOf(i12));
            this.f9544a.M0(i9, 2);
            this.f9544a.O0(androidx.datastore.preferences.protobuf.C.b(aVar, java.lang.Integer.valueOf(i12), obj));
            androidx.datastore.preferences.protobuf.C.e(this.f9544a, aVar, java.lang.Integer.valueOf(i12), obj);
        }
    }

    private void k(int i9, androidx.datastore.preferences.protobuf.C.a aVar, java.util.Map map) {
        int size = map.size();
        long[] jArr = new long[size];
        java.util.Iterator it = map.keySet().iterator();
        int i10 = 0;
        while (it.hasNext()) {
            jArr[i10] = ((java.lang.Long) it.next()).longValue();
            i10++;
        }
        java.util.Arrays.sort(jArr);
        for (int i11 = 0; i11 < size; i11++) {
            long j9 = jArr[i11];
            java.lang.Object obj = map.get(java.lang.Long.valueOf(j9));
            this.f9544a.M0(i9, 2);
            this.f9544a.O0(androidx.datastore.preferences.protobuf.C.b(aVar, java.lang.Long.valueOf(j9), obj));
            androidx.datastore.preferences.protobuf.C.e(this.f9544a, aVar, java.lang.Long.valueOf(j9), obj);
        }
    }

    private void l(int i9, androidx.datastore.preferences.protobuf.C.a aVar, java.util.Map map) {
        switch (androidx.datastore.preferences.protobuf.C0819j.a.f9545a[aVar.f9389a.ordinal()]) {
            case 1:
                java.lang.Object obj = map.get(java.lang.Boolean.FALSE);
                if (obj != null) {
                    i(i9, false, obj, aVar);
                }
                java.lang.Object obj2 = map.get(java.lang.Boolean.TRUE);
                if (obj2 != null) {
                    i(i9, true, obj2, aVar);
                    return;
                }
                return;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                j(i9, aVar, map);
                return;
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                k(i9, aVar, map);
                return;
            case 12:
                m(i9, aVar, map);
                return;
            default:
                throw new java.lang.IllegalArgumentException("does not support key type: " + aVar.f9389a);
        }
    }

    private void m(int i9, androidx.datastore.preferences.protobuf.C.a aVar, java.util.Map map) {
        int size = map.size();
        java.lang.String[] strArr = new java.lang.String[size];
        java.util.Iterator it = map.keySet().iterator();
        int i10 = 0;
        while (it.hasNext()) {
            strArr[i10] = (java.lang.String) it.next();
            i10++;
        }
        java.util.Arrays.sort(strArr);
        for (int i11 = 0; i11 < size; i11++) {
            java.lang.String str = strArr[i11];
            java.lang.Object obj = map.get(str);
            this.f9544a.M0(i9, 2);
            this.f9544a.O0(androidx.datastore.preferences.protobuf.C.b(aVar, str, obj));
            androidx.datastore.preferences.protobuf.C.e(this.f9544a, aVar, str, obj);
        }
    }

    private void n(int i9, java.util.List list, boolean z9) {
        int i10 = 0;
        if (!z9) {
            while (i10 < list.size()) {
                this.f9544a.g0(i9, ((java.lang.Double) list.get(i10)).doubleValue());
                i10++;
            }
            return;
        }
        this.f9544a.M0(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            i11 += androidx.datastore.preferences.protobuf.AbstractC0818i.i(((java.lang.Double) list.get(i12)).doubleValue());
        }
        this.f9544a.O0(i11);
        while (i10 < list.size()) {
            this.f9544a.h0(((java.lang.Double) list.get(i10)).doubleValue());
            i10++;
        }
    }

    private void o(int i9, java.util.List list, boolean z9) {
        int i10 = 0;
        if (!z9) {
            while (i10 < list.size()) {
                this.f9544a.i0(i9, ((java.lang.Integer) list.get(i10)).intValue());
                i10++;
            }
            return;
        }
        this.f9544a.M0(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            i11 += androidx.datastore.preferences.protobuf.AbstractC0818i.k(((java.lang.Integer) list.get(i12)).intValue());
        }
        this.f9544a.O0(i11);
        while (i10 < list.size()) {
            this.f9544a.j0(((java.lang.Integer) list.get(i10)).intValue());
            i10++;
        }
    }

    private void p(int i9, java.util.List list, boolean z9) {
        int i10 = 0;
        if (!z9) {
            while (i10 < list.size()) {
                this.f9544a.k0(i9, ((java.lang.Integer) list.get(i10)).intValue());
                i10++;
            }
            return;
        }
        this.f9544a.M0(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            i11 += androidx.datastore.preferences.protobuf.AbstractC0818i.m(((java.lang.Integer) list.get(i12)).intValue());
        }
        this.f9544a.O0(i11);
        while (i10 < list.size()) {
            this.f9544a.l0(((java.lang.Integer) list.get(i10)).intValue());
            i10++;
        }
    }

    private void q(int i9, java.util.List list, boolean z9) {
        int i10 = 0;
        if (!z9) {
            while (i10 < list.size()) {
                this.f9544a.m0(i9, ((java.lang.Long) list.get(i10)).longValue());
                i10++;
            }
            return;
        }
        this.f9544a.M0(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            i11 += androidx.datastore.preferences.protobuf.AbstractC0818i.o(((java.lang.Long) list.get(i12)).longValue());
        }
        this.f9544a.O0(i11);
        while (i10 < list.size()) {
            this.f9544a.n0(((java.lang.Long) list.get(i10)).longValue());
            i10++;
        }
    }

    private void r(int i9, java.util.List list, boolean z9) {
        int i10 = 0;
        if (!z9) {
            while (i10 < list.size()) {
                this.f9544a.o0(i9, ((java.lang.Float) list.get(i10)).floatValue());
                i10++;
            }
            return;
        }
        this.f9544a.M0(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            i11 += androidx.datastore.preferences.protobuf.AbstractC0818i.q(((java.lang.Float) list.get(i12)).floatValue());
        }
        this.f9544a.O0(i11);
        while (i10 < list.size()) {
            this.f9544a.p0(((java.lang.Float) list.get(i10)).floatValue());
            i10++;
        }
    }

    private void s(int i9, java.util.List list, boolean z9) {
        int i10 = 0;
        if (!z9) {
            while (i10 < list.size()) {
                this.f9544a.u0(i9, ((java.lang.Integer) list.get(i10)).intValue());
                i10++;
            }
            return;
        }
        this.f9544a.M0(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            i11 += androidx.datastore.preferences.protobuf.AbstractC0818i.v(((java.lang.Integer) list.get(i12)).intValue());
        }
        this.f9544a.O0(i11);
        while (i10 < list.size()) {
            this.f9544a.v0(((java.lang.Integer) list.get(i10)).intValue());
            i10++;
        }
    }

    private void t(int i9, java.util.List list, boolean z9) {
        int i10 = 0;
        if (!z9) {
            while (i10 < list.size()) {
                this.f9544a.w0(i9, ((java.lang.Long) list.get(i10)).longValue());
                i10++;
            }
            return;
        }
        this.f9544a.M0(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            i11 += androidx.datastore.preferences.protobuf.AbstractC0818i.x(((java.lang.Long) list.get(i12)).longValue());
        }
        this.f9544a.O0(i11);
        while (i10 < list.size()) {
            this.f9544a.x0(((java.lang.Long) list.get(i10)).longValue());
            i10++;
        }
    }

    private void u(int i9, java.util.List list, boolean z9) {
        int i10 = 0;
        if (!z9) {
            while (i10 < list.size()) {
                this.f9544a.C0(i9, ((java.lang.Integer) list.get(i10)).intValue());
                i10++;
            }
            return;
        }
        this.f9544a.M0(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            i11 += androidx.datastore.preferences.protobuf.AbstractC0818i.F(((java.lang.Integer) list.get(i12)).intValue());
        }
        this.f9544a.O0(i11);
        while (i10 < list.size()) {
            this.f9544a.D0(((java.lang.Integer) list.get(i10)).intValue());
            i10++;
        }
    }

    private void v(int i9, java.util.List list, boolean z9) {
        int i10 = 0;
        if (!z9) {
            while (i10 < list.size()) {
                this.f9544a.E0(i9, ((java.lang.Long) list.get(i10)).longValue());
                i10++;
            }
            return;
        }
        this.f9544a.M0(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            i11 += androidx.datastore.preferences.protobuf.AbstractC0818i.H(((java.lang.Long) list.get(i12)).longValue());
        }
        this.f9544a.O0(i11);
        while (i10 < list.size()) {
            this.f9544a.F0(((java.lang.Long) list.get(i10)).longValue());
            i10++;
        }
    }

    private void x(int i9, java.util.List list, boolean z9) {
        int i10 = 0;
        if (!z9) {
            while (i10 < list.size()) {
                this.f9544a.I0(i9, ((java.lang.Long) list.get(i10)).longValue());
                i10++;
            }
            return;
        }
        this.f9544a.M0(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            i11 += androidx.datastore.preferences.protobuf.AbstractC0818i.L(((java.lang.Long) list.get(i12)).longValue());
        }
        this.f9544a.O0(i11);
        while (i10 < list.size()) {
            this.f9544a.J0(((java.lang.Long) list.get(i10)).longValue());
            i10++;
        }
    }

    private void z(int i9, java.util.List list, boolean z9) {
        int i10 = 0;
        if (!z9) {
            while (i10 < list.size()) {
                this.f9544a.P0(i9, ((java.lang.Long) list.get(i10)).longValue());
                i10++;
            }
            return;
        }
        this.f9544a.M0(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            i11 += androidx.datastore.preferences.protobuf.AbstractC0818i.S(((java.lang.Long) list.get(i12)).longValue());
        }
        this.f9544a.O0(i11);
        while (i10 < list.size()) {
            this.f9544a.Q0(((java.lang.Long) list.get(i10)).longValue());
            i10++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public void a(int i9, java.util.List list, androidx.datastore.preferences.protobuf.Y y9) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            d(i9, list.get(i10), y9);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public void b(int i9, java.util.List list, androidx.datastore.preferences.protobuf.Y y9) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            f(i9, list.get(i10), y9);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public void c(int i9, androidx.datastore.preferences.protobuf.AbstractC0815f abstractC0815f) {
        this.f9544a.e0(i9, abstractC0815f);
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public void d(int i9, java.lang.Object obj, androidx.datastore.preferences.protobuf.Y y9) {
        this.f9544a.y0(i9, (androidx.datastore.preferences.protobuf.J) obj, y9);
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public void e(int i9, androidx.datastore.preferences.protobuf.C.a aVar, java.util.Map map) {
        if (this.f9544a.X()) {
            l(i9, aVar, map);
            return;
        }
        for (java.util.Map.Entry entry : map.entrySet()) {
            this.f9544a.M0(i9, 2);
            this.f9544a.O0(androidx.datastore.preferences.protobuf.C.b(aVar, entry.getKey(), entry.getValue()));
            androidx.datastore.preferences.protobuf.C.e(this.f9544a, aVar, entry.getKey(), entry.getValue());
        }
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public void f(int i9, java.lang.Object obj, androidx.datastore.preferences.protobuf.Y y9) {
        this.f9544a.r0(i9, (androidx.datastore.preferences.protobuf.J) obj, y9);
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public androidx.datastore.preferences.protobuf.l0.a fieldOrder() {
        return androidx.datastore.preferences.protobuf.l0.a.ASCENDING;
    }

    public void w(int i9, java.util.List list, boolean z9) {
        int i10 = 0;
        if (!z9) {
            while (i10 < list.size()) {
                this.f9544a.G0(i9, ((java.lang.Integer) list.get(i10)).intValue());
                i10++;
            }
            return;
        }
        this.f9544a.M0(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            i11 += androidx.datastore.preferences.protobuf.AbstractC0818i.J(((java.lang.Integer) list.get(i12)).intValue());
        }
        this.f9544a.O0(i11);
        while (i10 < list.size()) {
            this.f9544a.H0(((java.lang.Integer) list.get(i10)).intValue());
            i10++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public void writeBool(int i9, boolean z9) {
        this.f9544a.a0(i9, z9);
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public void writeBoolList(int i9, java.util.List list, boolean z9) {
        h(i9, list, z9);
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public void writeBytesList(int i9, java.util.List list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            this.f9544a.e0(i9, (androidx.datastore.preferences.protobuf.AbstractC0815f) list.get(i10));
        }
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public void writeDouble(int i9, double d9) {
        this.f9544a.g0(i9, d9);
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public void writeDoubleList(int i9, java.util.List list, boolean z9) {
        n(i9, list, z9);
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public void writeEndGroup(int i9) {
        this.f9544a.M0(i9, 4);
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public void writeEnum(int i9, int i10) {
        this.f9544a.i0(i9, i10);
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public void writeEnumList(int i9, java.util.List list, boolean z9) {
        o(i9, list, z9);
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public void writeFixed32(int i9, int i10) {
        this.f9544a.k0(i9, i10);
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public void writeFixed32List(int i9, java.util.List list, boolean z9) {
        p(i9, list, z9);
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public void writeFixed64(int i9, long j9) {
        this.f9544a.m0(i9, j9);
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public void writeFixed64List(int i9, java.util.List list, boolean z9) {
        q(i9, list, z9);
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public void writeFloat(int i9, float f9) {
        this.f9544a.o0(i9, f9);
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public void writeFloatList(int i9, java.util.List list, boolean z9) {
        r(i9, list, z9);
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public void writeInt32(int i9, int i10) {
        this.f9544a.u0(i9, i10);
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public void writeInt32List(int i9, java.util.List list, boolean z9) {
        s(i9, list, z9);
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public void writeInt64(int i9, long j9) {
        this.f9544a.w0(i9, j9);
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public void writeInt64List(int i9, java.util.List list, boolean z9) {
        t(i9, list, z9);
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public final void writeMessageSetItem(int i9, java.lang.Object obj) {
        if (obj instanceof androidx.datastore.preferences.protobuf.AbstractC0815f) {
            this.f9544a.B0(i9, (androidx.datastore.preferences.protobuf.AbstractC0815f) obj);
        } else {
            this.f9544a.A0(i9, (androidx.datastore.preferences.protobuf.J) obj);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public void writeSFixed32(int i9, int i10) {
        this.f9544a.C0(i9, i10);
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public void writeSFixed32List(int i9, java.util.List list, boolean z9) {
        u(i9, list, z9);
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public void writeSFixed64(int i9, long j9) {
        this.f9544a.E0(i9, j9);
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public void writeSFixed64List(int i9, java.util.List list, boolean z9) {
        v(i9, list, z9);
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public void writeSInt32(int i9, int i10) {
        this.f9544a.G0(i9, i10);
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public void writeSInt32List(int i9, java.util.List list, boolean z9) {
        w(i9, list, z9);
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public void writeSInt64(int i9, long j9) {
        this.f9544a.I0(i9, j9);
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public void writeSInt64List(int i9, java.util.List list, boolean z9) {
        x(i9, list, z9);
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public void writeStartGroup(int i9) {
        this.f9544a.M0(i9, 3);
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public void writeString(int i9, java.lang.String str) {
        this.f9544a.K0(i9, str);
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public void writeStringList(int i9, java.util.List list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            this.f9544a.K0(i9, (java.lang.String) list.get(i10));
        }
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public void writeUInt32(int i9, int i10) {
        this.f9544a.N0(i9, i10);
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public void writeUInt32List(int i9, java.util.List list, boolean z9) {
        y(i9, list, z9);
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public void writeUInt64(int i9, long j9) {
        this.f9544a.P0(i9, j9);
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public void writeUInt64List(int i9, java.util.List list, boolean z9) {
        z(i9, list, z9);
    }

    public void y(int i9, java.util.List list, boolean z9) {
        int i10 = 0;
        if (!z9) {
            while (i10 < list.size()) {
                this.f9544a.N0(i9, ((java.lang.Integer) list.get(i10)).intValue());
                i10++;
            }
            return;
        }
        this.f9544a.M0(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            i11 += androidx.datastore.preferences.protobuf.AbstractC0818i.Q(((java.lang.Integer) list.get(i12)).intValue());
        }
        this.f9544a.O0(i11);
        while (i10 < list.size()) {
            this.f9544a.O0(((java.lang.Integer) list.get(i10)).intValue());
            i10++;
        }
    }
}
