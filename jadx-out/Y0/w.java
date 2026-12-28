package Y0;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class w {

    /* renamed from: A, reason: collision with root package name */
    public static final v.InterfaceC3331a f5709A;

    /* renamed from: y, reason: collision with root package name */
    public static final Y0.w.a f5710y = new Y0.w.a(null);

    /* renamed from: z, reason: collision with root package name */
    private static final java.lang.String f5711z;

    /* renamed from: a, reason: collision with root package name */
    public final java.lang.String f5712a;

    /* renamed from: b, reason: collision with root package name */
    public P0.L f5713b;

    /* renamed from: c, reason: collision with root package name */
    public java.lang.String f5714c;

    /* renamed from: d, reason: collision with root package name */
    public java.lang.String f5715d;

    /* renamed from: e, reason: collision with root package name */
    public androidx.work.b f5716e;

    /* renamed from: f, reason: collision with root package name */
    public androidx.work.b f5717f;

    /* renamed from: g, reason: collision with root package name */
    public long f5718g;

    /* renamed from: h, reason: collision with root package name */
    public long f5719h;

    /* renamed from: i, reason: collision with root package name */
    public long f5720i;

    /* renamed from: j, reason: collision with root package name */
    public P0.C0565d f5721j;

    /* renamed from: k, reason: collision with root package name */
    public int f5722k;

    /* renamed from: l, reason: collision with root package name */
    public P0.EnumC0562a f5723l;

    /* renamed from: m, reason: collision with root package name */
    public long f5724m;

    /* renamed from: n, reason: collision with root package name */
    public long f5725n;

    /* renamed from: o, reason: collision with root package name */
    public long f5726o;

    /* renamed from: p, reason: collision with root package name */
    public long f5727p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f5728q;

    /* renamed from: r, reason: collision with root package name */
    public P0.D f5729r;

    /* renamed from: s, reason: collision with root package name */
    private int f5730s;

    /* renamed from: t, reason: collision with root package name */
    private final int f5731t;

    /* renamed from: u, reason: collision with root package name */
    private long f5732u;

    /* renamed from: v, reason: collision with root package name */
    private int f5733v;

    /* renamed from: w, reason: collision with root package name */
    private final int f5734w;

    /* renamed from: x, reason: collision with root package name */
    private java.lang.String f5735x;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final long a(boolean z9, int i9, P0.EnumC0562a backoffPolicy, long j9, long j10, int i10, boolean z10, long j11, long j12, long j13, long j14) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(backoffPolicy, "backoffPolicy");
            if (j14 != Long.MAX_VALUE && z10) {
                return i10 == 0 ? j14 : kotlin.ranges.d.c(j14, 900000 + j10);
            }
            if (z9) {
                return kotlin.ranges.d.e(backoffPolicy == P0.EnumC0562a.LINEAR ? j9 * i9 : (long) java.lang.Math.scalb(j9, i9 - 1), 18000000L) + j10;
            }
            if (z10) {
                long j15 = i10 == 0 ? j10 + j11 : j10 + j13;
                return (j12 == j13 || i10 != 0) ? j15 : j15 + (j13 - j12);
            }
            if (j10 == -1) {
                return Long.MAX_VALUE;
            }
            return j10 + j11;
        }

        private a() {
        }
    }

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public java.lang.String f5736a;

        /* renamed from: b, reason: collision with root package name */
        public P0.L f5737b;

        public b(java.lang.String id, P0.L state) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(id, "id");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(state, "state");
            this.f5736a = id;
            this.f5737b = state;
        }

        public boolean equals(java.lang.Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Y0.w.b)) {
                return false;
            }
            Y0.w.b bVar = (Y0.w.b) obj;
            return kotlin.jvm.internal.Intrinsics.a(this.f5736a, bVar.f5736a) && this.f5737b == bVar.f5737b;
        }

        public int hashCode() {
            return (this.f5736a.hashCode() * 31) + this.f5737b.hashCode();
        }

        public java.lang.String toString() {
            return "IdAndState(id=" + this.f5736a + ", state=" + this.f5737b + ')';
        }
    }

    static {
        java.lang.String i9 = P0.AbstractC0581u.i("WorkSpec");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(i9, "tagWithPrefix(\"WorkSpec\")");
        f5711z = i9;
        f5709A = new v.InterfaceC3331a() { // from class: Y0.v
            @Override // v.InterfaceC3331a
            public final java.lang.Object apply(java.lang.Object obj) {
                java.util.List b9;
                b9 = Y0.w.b((java.util.List) obj);
                return b9;
            }
        };
    }

    public w(java.lang.String id, P0.L state, java.lang.String workerClassName, java.lang.String inputMergerClassName, androidx.work.b input, androidx.work.b output, long j9, long j10, long j11, P0.C0565d constraints, int i9, P0.EnumC0562a backoffPolicy, long j12, long j13, long j14, long j15, boolean z9, P0.D outOfQuotaPolicy, int i10, int i11, long j16, int i12, int i13, java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(id, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(state, "state");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(workerClassName, "workerClassName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(inputMergerClassName, "inputMergerClassName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(input, "input");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(output, "output");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(constraints, "constraints");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(backoffPolicy, "backoffPolicy");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(outOfQuotaPolicy, "outOfQuotaPolicy");
        this.f5712a = id;
        this.f5713b = state;
        this.f5714c = workerClassName;
        this.f5715d = inputMergerClassName;
        this.f5716e = input;
        this.f5717f = output;
        this.f5718g = j9;
        this.f5719h = j10;
        this.f5720i = j11;
        this.f5721j = constraints;
        this.f5722k = i9;
        this.f5723l = backoffPolicy;
        this.f5724m = j12;
        this.f5725n = j13;
        this.f5726o = j14;
        this.f5727p = j15;
        this.f5728q = z9;
        this.f5729r = outOfQuotaPolicy;
        this.f5730s = i10;
        this.f5731t = i11;
        this.f5732u = j16;
        this.f5733v = i12;
        this.f5734w = i13;
        this.f5735x = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.util.List b(java.util.List list) {
        if (list == null) {
            return null;
        }
        java.util.ArrayList arrayList = new java.util.ArrayList(kotlin.collections.CollectionsKt.v(list, 10));
        java.util.Iterator it = list.iterator();
        if (!it.hasNext()) {
            return arrayList;
        }
        android.support.v4.media.session.b.a(it.next());
        throw null;
    }

    public static /* synthetic */ Y0.w e(Y0.w wVar, java.lang.String str, P0.L l9, java.lang.String str2, java.lang.String str3, androidx.work.b bVar, androidx.work.b bVar2, long j9, long j10, long j11, P0.C0565d c0565d, int i9, P0.EnumC0562a enumC0562a, long j12, long j13, long j14, long j15, boolean z9, P0.D d9, int i10, int i11, long j16, int i12, int i13, java.lang.String str4, int i14, java.lang.Object obj) {
        java.lang.String str5;
        int i15;
        P0.EnumC0562a enumC0562a2;
        long j17;
        long j18;
        long j19;
        long j20;
        P0.D d10;
        int i16;
        int i17;
        long j21;
        P0.L l10;
        int i18;
        boolean z10;
        java.lang.String str6;
        java.lang.String str7;
        androidx.work.b bVar3;
        androidx.work.b bVar4;
        long j22;
        long j23;
        long j24;
        P0.C0565d c0565d2;
        int i19;
        java.lang.String str8 = (i14 & 1) != 0 ? wVar.f5712a : str;
        P0.L l11 = (i14 & 2) != 0 ? wVar.f5713b : l9;
        java.lang.String str9 = (i14 & 4) != 0 ? wVar.f5714c : str2;
        java.lang.String str10 = (i14 & 8) != 0 ? wVar.f5715d : str3;
        androidx.work.b bVar5 = (i14 & 16) != 0 ? wVar.f5716e : bVar;
        androidx.work.b bVar6 = (i14 & 32) != 0 ? wVar.f5717f : bVar2;
        long j25 = (i14 & 64) != 0 ? wVar.f5718g : j9;
        long j26 = (i14 & 128) != 0 ? wVar.f5719h : j10;
        long j27 = (i14 & 256) != 0 ? wVar.f5720i : j11;
        P0.C0565d c0565d3 = (i14 & 512) != 0 ? wVar.f5721j : c0565d;
        int i20 = (i14 & 1024) != 0 ? wVar.f5722k : i9;
        java.lang.String str11 = str8;
        P0.EnumC0562a enumC0562a3 = (i14 & 2048) != 0 ? wVar.f5723l : enumC0562a;
        P0.L l12 = l11;
        long j28 = (i14 & 4096) != 0 ? wVar.f5724m : j12;
        long j29 = (i14 & 8192) != 0 ? wVar.f5725n : j13;
        long j30 = (i14 & 16384) != 0 ? wVar.f5726o : j14;
        long j31 = (i14 & org.webrtc.PeerConnection.PORTALLOCATOR_ENABLE_ANY_ADDRESS_PORTS) != 0 ? wVar.f5727p : j15;
        boolean z11 = (i14 & 65536) != 0 ? wVar.f5728q : z9;
        long j32 = j31;
        P0.D d11 = (i14 & 131072) != 0 ? wVar.f5729r : d9;
        int i21 = (i14 & 262144) != 0 ? wVar.f5730s : i10;
        P0.D d12 = d11;
        int i22 = (i14 & 524288) != 0 ? wVar.f5731t : i11;
        int i23 = i21;
        long j33 = (i14 & protocommon.Common.EProtocol.ProtoSize.MAXUGCDEBUGPACKETSIZE_VALUE) != 0 ? wVar.f5732u : j16;
        int i24 = (i14 & 2097152) != 0 ? wVar.f5733v : i12;
        int i25 = (i14 & 4194304) != 0 ? wVar.f5734w : i13;
        if ((i14 & 8388608) != 0) {
            i15 = i24;
            str5 = wVar.f5735x;
            j17 = j28;
            j18 = j29;
            j19 = j30;
            j20 = j32;
            d10 = d12;
            i16 = i23;
            i17 = i22;
            j21 = j33;
            l10 = l12;
            i18 = i25;
            z10 = z11;
            str6 = str9;
            str7 = str10;
            bVar3 = bVar5;
            bVar4 = bVar6;
            j22 = j25;
            j23 = j26;
            j24 = j27;
            c0565d2 = c0565d3;
            i19 = i20;
            enumC0562a2 = enumC0562a3;
        } else {
            str5 = str4;
            i15 = i24;
            enumC0562a2 = enumC0562a3;
            j17 = j28;
            j18 = j29;
            j19 = j30;
            j20 = j32;
            d10 = d12;
            i16 = i23;
            i17 = i22;
            j21 = j33;
            l10 = l12;
            i18 = i25;
            z10 = z11;
            str6 = str9;
            str7 = str10;
            bVar3 = bVar5;
            bVar4 = bVar6;
            j22 = j25;
            j23 = j26;
            j24 = j27;
            c0565d2 = c0565d3;
            i19 = i20;
        }
        return wVar.d(str11, l10, str6, str7, bVar3, bVar4, j22, j23, j24, c0565d2, i19, enumC0562a2, j17, j18, j19, j20, z10, d10, i16, i17, j21, i15, i18, str5);
    }

    public final long c() {
        return f5710y.a(m(), this.f5722k, this.f5723l, this.f5724m, this.f5725n, this.f5730s, n(), this.f5718g, this.f5720i, this.f5719h, this.f5732u);
    }

    public final Y0.w d(java.lang.String id, P0.L state, java.lang.String workerClassName, java.lang.String inputMergerClassName, androidx.work.b input, androidx.work.b output, long j9, long j10, long j11, P0.C0565d constraints, int i9, P0.EnumC0562a backoffPolicy, long j12, long j13, long j14, long j15, boolean z9, P0.D outOfQuotaPolicy, int i10, int i11, long j16, int i12, int i13, java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(id, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(state, "state");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(workerClassName, "workerClassName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(inputMergerClassName, "inputMergerClassName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(input, "input");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(output, "output");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(constraints, "constraints");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(backoffPolicy, "backoffPolicy");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(outOfQuotaPolicy, "outOfQuotaPolicy");
        return new Y0.w(id, state, workerClassName, inputMergerClassName, input, output, j9, j10, j11, constraints, i9, backoffPolicy, j12, j13, j14, j15, z9, outOfQuotaPolicy, i10, i11, j16, i12, i13, str);
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Y0.w)) {
            return false;
        }
        Y0.w wVar = (Y0.w) obj;
        return kotlin.jvm.internal.Intrinsics.a(this.f5712a, wVar.f5712a) && this.f5713b == wVar.f5713b && kotlin.jvm.internal.Intrinsics.a(this.f5714c, wVar.f5714c) && kotlin.jvm.internal.Intrinsics.a(this.f5715d, wVar.f5715d) && kotlin.jvm.internal.Intrinsics.a(this.f5716e, wVar.f5716e) && kotlin.jvm.internal.Intrinsics.a(this.f5717f, wVar.f5717f) && this.f5718g == wVar.f5718g && this.f5719h == wVar.f5719h && this.f5720i == wVar.f5720i && kotlin.jvm.internal.Intrinsics.a(this.f5721j, wVar.f5721j) && this.f5722k == wVar.f5722k && this.f5723l == wVar.f5723l && this.f5724m == wVar.f5724m && this.f5725n == wVar.f5725n && this.f5726o == wVar.f5726o && this.f5727p == wVar.f5727p && this.f5728q == wVar.f5728q && this.f5729r == wVar.f5729r && this.f5730s == wVar.f5730s && this.f5731t == wVar.f5731t && this.f5732u == wVar.f5732u && this.f5733v == wVar.f5733v && this.f5734w == wVar.f5734w && kotlin.jvm.internal.Intrinsics.a(this.f5735x, wVar.f5735x);
    }

    public final int f() {
        return this.f5731t;
    }

    public final long g() {
        return this.f5732u;
    }

    public final int h() {
        return this.f5733v;
    }

    public int hashCode() {
        int hashCode = ((((((((((((((((((((((((((((((((((((((((((((this.f5712a.hashCode() * 31) + this.f5713b.hashCode()) * 31) + this.f5714c.hashCode()) * 31) + this.f5715d.hashCode()) * 31) + this.f5716e.hashCode()) * 31) + this.f5717f.hashCode()) * 31) + Y0.u.a(this.f5718g)) * 31) + Y0.u.a(this.f5719h)) * 31) + Y0.u.a(this.f5720i)) * 31) + this.f5721j.hashCode()) * 31) + this.f5722k) * 31) + this.f5723l.hashCode()) * 31) + Y0.u.a(this.f5724m)) * 31) + Y0.u.a(this.f5725n)) * 31) + Y0.u.a(this.f5726o)) * 31) + Y0.u.a(this.f5727p)) * 31) + P0.AbstractC0566e.a(this.f5728q)) * 31) + this.f5729r.hashCode()) * 31) + this.f5730s) * 31) + this.f5731t) * 31) + Y0.u.a(this.f5732u)) * 31) + this.f5733v) * 31) + this.f5734w) * 31;
        java.lang.String str = this.f5735x;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public final int i() {
        return this.f5730s;
    }

    public final int j() {
        return this.f5734w;
    }

    public final java.lang.String k() {
        return this.f5735x;
    }

    public final boolean l() {
        return !kotlin.jvm.internal.Intrinsics.a(P0.C0565d.f3236k, this.f5721j);
    }

    public final boolean m() {
        return this.f5713b == P0.L.ENQUEUED && this.f5722k > 0;
    }

    public final boolean n() {
        return this.f5719h != 0;
    }

    public final void o(java.lang.String str) {
        this.f5735x = str;
    }

    public java.lang.String toString() {
        return "{WorkSpec: " + this.f5712a + '}';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ w(java.lang.String r36, P0.L r37, java.lang.String r38, java.lang.String r39, androidx.work.b r40, androidx.work.b r41, long r42, long r44, long r46, P0.C0565d r48, int r49, P0.EnumC0562a r50, long r51, long r53, long r55, long r57, boolean r59, P0.D r60, int r61, int r62, long r63, int r65, int r66, java.lang.String r67, int r68, kotlin.jvm.internal.DefaultConstructorMarker r69) {
        /*
            Method dump skipped, instructions count: 251
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y0.w.<init>(java.lang.String, P0.L, java.lang.String, java.lang.String, androidx.work.b, androidx.work.b, long, long, long, P0.d, int, P0.a, long, long, long, long, boolean, P0.D, int, int, long, int, int, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public w(java.lang.String id, java.lang.String workerClassName_) {
        this(id, null, workerClassName_, null, null, null, 0L, 0L, 0L, null, 0, null, 0L, 0L, 0L, 0L, false, null, 0, 0, 0L, 0, 0, null, 16777210, null);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(id, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(workerClassName_, "workerClassName_");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public w(java.lang.String newId, Y0.w other) {
        this(newId, other.f5713b, other.f5714c, other.f5715d, new androidx.work.b(other.f5716e), new androidx.work.b(other.f5717f), other.f5718g, other.f5719h, other.f5720i, new P0.C0565d(other.f5721j), other.f5722k, other.f5723l, other.f5724m, other.f5725n, other.f5726o, other.f5727p, other.f5728q, other.f5729r, other.f5730s, 0, other.f5732u, other.f5733v, other.f5734w, other.f5735x, 524288, null);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(newId, "newId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(other, "other");
    }
}
