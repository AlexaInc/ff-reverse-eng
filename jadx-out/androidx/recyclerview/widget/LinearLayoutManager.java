package androidx.recyclerview.widget;

/* loaded from: /home/user/ff_apk/classes.dex */
public class LinearLayoutManager extends androidx.recyclerview.widget.RecyclerView.o implements androidx.recyclerview.widget.RecyclerView.x.b {

    /* renamed from: A, reason: collision with root package name */
    int f10688A;

    /* renamed from: B, reason: collision with root package name */
    int f10689B;

    /* renamed from: C, reason: collision with root package name */
    private boolean f10690C;

    /* renamed from: D, reason: collision with root package name */
    androidx.recyclerview.widget.LinearLayoutManager.SavedState f10691D;

    /* renamed from: E, reason: collision with root package name */
    final androidx.recyclerview.widget.LinearLayoutManager.a f10692E;

    /* renamed from: F, reason: collision with root package name */
    private final androidx.recyclerview.widget.LinearLayoutManager.b f10693F;

    /* renamed from: G, reason: collision with root package name */
    private int f10694G;

    /* renamed from: H, reason: collision with root package name */
    private int[] f10695H;

    /* renamed from: s, reason: collision with root package name */
    int f10696s;

    /* renamed from: t, reason: collision with root package name */
    private androidx.recyclerview.widget.LinearLayoutManager.c f10697t;

    /* renamed from: u, reason: collision with root package name */
    androidx.recyclerview.widget.i f10698u;

    /* renamed from: v, reason: collision with root package name */
    private boolean f10699v;

    /* renamed from: w, reason: collision with root package name */
    private boolean f10700w;

    /* renamed from: x, reason: collision with root package name */
    boolean f10701x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f10702y;

    /* renamed from: z, reason: collision with root package name */
    private boolean f10703z;

    @android.annotation.SuppressLint({"BanParcelableUsage"})
    public static class SavedState implements android.os.Parcelable {
        public static final android.os.Parcelable.Creator<androidx.recyclerview.widget.LinearLayoutManager.SavedState> CREATOR = new androidx.recyclerview.widget.LinearLayoutManager.SavedState.a();

        /* renamed from: a, reason: collision with root package name */
        int f10704a;

        /* renamed from: b, reason: collision with root package name */
        int f10705b;

        /* renamed from: c, reason: collision with root package name */
        boolean f10706c;

        static class a implements android.os.Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public androidx.recyclerview.widget.LinearLayoutManager.SavedState createFromParcel(android.os.Parcel parcel) {
                return new androidx.recyclerview.widget.LinearLayoutManager.SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public androidx.recyclerview.widget.LinearLayoutManager.SavedState[] newArray(int i9) {
                return new androidx.recyclerview.widget.LinearLayoutManager.SavedState[i9];
            }
        }

        public SavedState() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        boolean i() {
            return this.f10704a >= 0;
        }

        void l() {
            this.f10704a = -1;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(android.os.Parcel parcel, int i9) {
            parcel.writeInt(this.f10704a);
            parcel.writeInt(this.f10705b);
            parcel.writeInt(this.f10706c ? 1 : 0);
        }

        SavedState(android.os.Parcel parcel) {
            this.f10704a = parcel.readInt();
            this.f10705b = parcel.readInt();
            this.f10706c = parcel.readInt() == 1;
        }

        public SavedState(androidx.recyclerview.widget.LinearLayoutManager.SavedState savedState) {
            this.f10704a = savedState.f10704a;
            this.f10705b = savedState.f10705b;
            this.f10706c = savedState.f10706c;
        }
    }

    static class a {

        /* renamed from: a, reason: collision with root package name */
        androidx.recyclerview.widget.i f10707a;

        /* renamed from: b, reason: collision with root package name */
        int f10708b;

        /* renamed from: c, reason: collision with root package name */
        int f10709c;

        /* renamed from: d, reason: collision with root package name */
        boolean f10710d;

        /* renamed from: e, reason: collision with root package name */
        boolean f10711e;

        a() {
            e();
        }

        void a() {
            this.f10709c = this.f10710d ? this.f10707a.i() : this.f10707a.m();
        }

        public void b(android.view.View view, int i9) {
            if (this.f10710d) {
                this.f10709c = this.f10707a.d(view) + this.f10707a.o();
            } else {
                this.f10709c = this.f10707a.g(view);
            }
            this.f10708b = i9;
        }

        public void c(android.view.View view, int i9) {
            int o9 = this.f10707a.o();
            if (o9 >= 0) {
                b(view, i9);
                return;
            }
            this.f10708b = i9;
            if (this.f10710d) {
                int i10 = (this.f10707a.i() - o9) - this.f10707a.d(view);
                this.f10709c = this.f10707a.i() - i10;
                if (i10 > 0) {
                    int e9 = this.f10709c - this.f10707a.e(view);
                    int m9 = this.f10707a.m();
                    int min = e9 - (m9 + java.lang.Math.min(this.f10707a.g(view) - m9, 0));
                    if (min < 0) {
                        this.f10709c += java.lang.Math.min(i10, -min);
                        return;
                    }
                    return;
                }
                return;
            }
            int g9 = this.f10707a.g(view);
            int m10 = g9 - this.f10707a.m();
            this.f10709c = g9;
            if (m10 > 0) {
                int i11 = (this.f10707a.i() - java.lang.Math.min(0, (this.f10707a.i() - o9) - this.f10707a.d(view))) - (g9 + this.f10707a.e(view));
                if (i11 < 0) {
                    this.f10709c -= java.lang.Math.min(m10, -i11);
                }
            }
        }

        boolean d(android.view.View view, androidx.recyclerview.widget.RecyclerView.y yVar) {
            androidx.recyclerview.widget.RecyclerView.p pVar = (androidx.recyclerview.widget.RecyclerView.p) view.getLayoutParams();
            return !pVar.c() && pVar.a() >= 0 && pVar.a() < yVar.b();
        }

        void e() {
            this.f10708b = -1;
            this.f10709c = Integer.MIN_VALUE;
            this.f10710d = false;
            this.f10711e = false;
        }

        public java.lang.String toString() {
            return "AnchorInfo{mPosition=" + this.f10708b + ", mCoordinate=" + this.f10709c + ", mLayoutFromEnd=" + this.f10710d + ", mValid=" + this.f10711e + '}';
        }
    }

    protected static class b {

        /* renamed from: a, reason: collision with root package name */
        public int f10712a;

        /* renamed from: b, reason: collision with root package name */
        public boolean f10713b;

        /* renamed from: c, reason: collision with root package name */
        public boolean f10714c;

        /* renamed from: d, reason: collision with root package name */
        public boolean f10715d;

        protected b() {
        }

        void a() {
            this.f10712a = 0;
            this.f10713b = false;
            this.f10714c = false;
            this.f10715d = false;
        }
    }

    static class c {

        /* renamed from: b, reason: collision with root package name */
        int f10717b;

        /* renamed from: c, reason: collision with root package name */
        int f10718c;

        /* renamed from: d, reason: collision with root package name */
        int f10719d;

        /* renamed from: e, reason: collision with root package name */
        int f10720e;

        /* renamed from: f, reason: collision with root package name */
        int f10721f;

        /* renamed from: g, reason: collision with root package name */
        int f10722g;

        /* renamed from: k, reason: collision with root package name */
        int f10726k;

        /* renamed from: m, reason: collision with root package name */
        boolean f10728m;

        /* renamed from: a, reason: collision with root package name */
        boolean f10716a = true;

        /* renamed from: h, reason: collision with root package name */
        int f10723h = 0;

        /* renamed from: i, reason: collision with root package name */
        int f10724i = 0;

        /* renamed from: j, reason: collision with root package name */
        boolean f10725j = false;

        /* renamed from: l, reason: collision with root package name */
        java.util.List f10727l = null;

        c() {
        }

        private android.view.View e() {
            int size = this.f10727l.size();
            for (int i9 = 0; i9 < size; i9++) {
                android.view.View view = ((androidx.recyclerview.widget.RecyclerView.B) this.f10727l.get(i9)).f10817a;
                androidx.recyclerview.widget.RecyclerView.p pVar = (androidx.recyclerview.widget.RecyclerView.p) view.getLayoutParams();
                if (!pVar.c() && this.f10719d == pVar.a()) {
                    b(view);
                    return view;
                }
            }
            return null;
        }

        public void a() {
            b(null);
        }

        public void b(android.view.View view) {
            android.view.View f9 = f(view);
            if (f9 == null) {
                this.f10719d = -1;
            } else {
                this.f10719d = ((androidx.recyclerview.widget.RecyclerView.p) f9.getLayoutParams()).a();
            }
        }

        boolean c(androidx.recyclerview.widget.RecyclerView.y yVar) {
            int i9 = this.f10719d;
            return i9 >= 0 && i9 < yVar.b();
        }

        android.view.View d(androidx.recyclerview.widget.RecyclerView.u uVar) {
            if (this.f10727l != null) {
                return e();
            }
            android.view.View o9 = uVar.o(this.f10719d);
            this.f10719d += this.f10720e;
            return o9;
        }

        public android.view.View f(android.view.View view) {
            int a9;
            int size = this.f10727l.size();
            android.view.View view2 = null;
            int i9 = com.google.protobuf.Reader.READ_DONE;
            for (int i10 = 0; i10 < size; i10++) {
                android.view.View view3 = ((androidx.recyclerview.widget.RecyclerView.B) this.f10727l.get(i10)).f10817a;
                androidx.recyclerview.widget.RecyclerView.p pVar = (androidx.recyclerview.widget.RecyclerView.p) view3.getLayoutParams();
                if (view3 != view && !pVar.c() && (a9 = (pVar.a() - this.f10719d) * this.f10720e) >= 0 && a9 < i9) {
                    if (a9 == 0) {
                        return view3;
                    }
                    view2 = view3;
                    i9 = a9;
                }
            }
            return view2;
        }
    }

    public LinearLayoutManager(android.content.Context context, int i9, boolean z9) {
        this.f10696s = 1;
        this.f10700w = false;
        this.f10701x = false;
        this.f10702y = false;
        this.f10703z = true;
        this.f10688A = -1;
        this.f10689B = Integer.MIN_VALUE;
        this.f10691D = null;
        this.f10692E = new androidx.recyclerview.widget.LinearLayoutManager.a();
        this.f10693F = new androidx.recyclerview.widget.LinearLayoutManager.b();
        this.f10694G = 2;
        this.f10695H = new int[2];
        G2(i9);
        H2(z9);
    }

    private void A2(androidx.recyclerview.widget.RecyclerView.u uVar, int i9, int i10) {
        if (i9 == i10) {
            return;
        }
        if (i10 <= i9) {
            while (i9 > i10) {
                r1(i9, uVar);
                i9--;
            }
        } else {
            for (int i11 = i10 - 1; i11 >= i9; i11--) {
                r1(i11, uVar);
            }
        }
    }

    private void B2(androidx.recyclerview.widget.RecyclerView.u uVar, int i9, int i10) {
        int O9 = O();
        if (i9 < 0) {
            return;
        }
        int h9 = (this.f10698u.h() - i9) + i10;
        if (this.f10701x) {
            for (int i11 = 0; i11 < O9; i11++) {
                android.view.View N9 = N(i11);
                if (this.f10698u.g(N9) < h9 || this.f10698u.q(N9) < h9) {
                    A2(uVar, 0, i11);
                    return;
                }
            }
            return;
        }
        int i12 = O9 - 1;
        for (int i13 = i12; i13 >= 0; i13--) {
            android.view.View N10 = N(i13);
            if (this.f10698u.g(N10) < h9 || this.f10698u.q(N10) < h9) {
                A2(uVar, i12, i13);
                return;
            }
        }
    }

    private void C2(androidx.recyclerview.widget.RecyclerView.u uVar, int i9, int i10) {
        if (i9 < 0) {
            return;
        }
        int i11 = i9 - i10;
        int O9 = O();
        if (!this.f10701x) {
            for (int i12 = 0; i12 < O9; i12++) {
                android.view.View N9 = N(i12);
                if (this.f10698u.d(N9) > i11 || this.f10698u.p(N9) > i11) {
                    A2(uVar, 0, i12);
                    return;
                }
            }
            return;
        }
        int i13 = O9 - 1;
        for (int i14 = i13; i14 >= 0; i14--) {
            android.view.View N10 = N(i14);
            if (this.f10698u.d(N10) > i11 || this.f10698u.p(N10) > i11) {
                A2(uVar, i13, i14);
                return;
            }
        }
    }

    private void E2() {
        if (this.f10696s == 1 || !u2()) {
            this.f10701x = this.f10700w;
        } else {
            this.f10701x = !this.f10700w;
        }
    }

    private boolean J2(androidx.recyclerview.widget.RecyclerView.u uVar, androidx.recyclerview.widget.RecyclerView.y yVar, androidx.recyclerview.widget.LinearLayoutManager.a aVar) {
        if (O() == 0) {
            return false;
        }
        android.view.View a02 = a0();
        if (a02 != null && aVar.d(a02, yVar)) {
            aVar.c(a02, l0(a02));
            return true;
        }
        if (this.f10699v != this.f10702y) {
            return false;
        }
        android.view.View m22 = aVar.f10710d ? m2(uVar, yVar) : n2(uVar, yVar);
        if (m22 == null) {
            return false;
        }
        aVar.b(m22, l0(m22));
        if (!yVar.e() && P1() && (this.f10698u.g(m22) >= this.f10698u.i() || this.f10698u.d(m22) < this.f10698u.m())) {
            aVar.f10709c = aVar.f10710d ? this.f10698u.i() : this.f10698u.m();
        }
        return true;
    }

    private boolean K2(androidx.recyclerview.widget.RecyclerView.y yVar, androidx.recyclerview.widget.LinearLayoutManager.a aVar) {
        int i9;
        if (!yVar.e() && (i9 = this.f10688A) != -1) {
            if (i9 >= 0 && i9 < yVar.b()) {
                aVar.f10708b = this.f10688A;
                androidx.recyclerview.widget.LinearLayoutManager.SavedState savedState = this.f10691D;
                if (savedState != null && savedState.i()) {
                    boolean z9 = this.f10691D.f10706c;
                    aVar.f10710d = z9;
                    if (z9) {
                        aVar.f10709c = this.f10698u.i() - this.f10691D.f10705b;
                    } else {
                        aVar.f10709c = this.f10698u.m() + this.f10691D.f10705b;
                    }
                    return true;
                }
                if (this.f10689B != Integer.MIN_VALUE) {
                    boolean z10 = this.f10701x;
                    aVar.f10710d = z10;
                    if (z10) {
                        aVar.f10709c = this.f10698u.i() - this.f10689B;
                    } else {
                        aVar.f10709c = this.f10698u.m() + this.f10689B;
                    }
                    return true;
                }
                android.view.View H9 = H(this.f10688A);
                if (H9 == null) {
                    if (O() > 0) {
                        aVar.f10710d = (this.f10688A < l0(N(0))) == this.f10701x;
                    }
                    aVar.a();
                } else {
                    if (this.f10698u.e(H9) > this.f10698u.n()) {
                        aVar.a();
                        return true;
                    }
                    if (this.f10698u.g(H9) - this.f10698u.m() < 0) {
                        aVar.f10709c = this.f10698u.m();
                        aVar.f10710d = false;
                        return true;
                    }
                    if (this.f10698u.i() - this.f10698u.d(H9) < 0) {
                        aVar.f10709c = this.f10698u.i();
                        aVar.f10710d = true;
                        return true;
                    }
                    aVar.f10709c = aVar.f10710d ? this.f10698u.d(H9) + this.f10698u.o() : this.f10698u.g(H9);
                }
                return true;
            }
            this.f10688A = -1;
            this.f10689B = Integer.MIN_VALUE;
        }
        return false;
    }

    private void L2(androidx.recyclerview.widget.RecyclerView.u uVar, androidx.recyclerview.widget.RecyclerView.y yVar, androidx.recyclerview.widget.LinearLayoutManager.a aVar) {
        if (K2(yVar, aVar) || J2(uVar, yVar, aVar)) {
            return;
        }
        aVar.a();
        aVar.f10708b = this.f10702y ? yVar.b() - 1 : 0;
    }

    private void M2(int i9, int i10, boolean z9, androidx.recyclerview.widget.RecyclerView.y yVar) {
        int m9;
        this.f10697t.f10728m = D2();
        this.f10697t.f10721f = i9;
        int[] iArr = this.f10695H;
        iArr[0] = 0;
        iArr[1] = 0;
        Q1(yVar, iArr);
        int max = java.lang.Math.max(0, this.f10695H[0]);
        int max2 = java.lang.Math.max(0, this.f10695H[1]);
        boolean z10 = i9 == 1;
        androidx.recyclerview.widget.LinearLayoutManager.c cVar = this.f10697t;
        int i11 = z10 ? max2 : max;
        cVar.f10723h = i11;
        if (!z10) {
            max = max2;
        }
        cVar.f10724i = max;
        if (z10) {
            cVar.f10723h = i11 + this.f10698u.j();
            android.view.View q22 = q2();
            androidx.recyclerview.widget.LinearLayoutManager.c cVar2 = this.f10697t;
            cVar2.f10720e = this.f10701x ? -1 : 1;
            int l02 = l0(q22);
            androidx.recyclerview.widget.LinearLayoutManager.c cVar3 = this.f10697t;
            cVar2.f10719d = l02 + cVar3.f10720e;
            cVar3.f10717b = this.f10698u.d(q22);
            m9 = this.f10698u.d(q22) - this.f10698u.i();
        } else {
            android.view.View r22 = r2();
            this.f10697t.f10723h += this.f10698u.m();
            androidx.recyclerview.widget.LinearLayoutManager.c cVar4 = this.f10697t;
            cVar4.f10720e = this.f10701x ? 1 : -1;
            int l03 = l0(r22);
            androidx.recyclerview.widget.LinearLayoutManager.c cVar5 = this.f10697t;
            cVar4.f10719d = l03 + cVar5.f10720e;
            cVar5.f10717b = this.f10698u.g(r22);
            m9 = (-this.f10698u.g(r22)) + this.f10698u.m();
        }
        androidx.recyclerview.widget.LinearLayoutManager.c cVar6 = this.f10697t;
        cVar6.f10718c = i10;
        if (z9) {
            cVar6.f10718c = i10 - m9;
        }
        cVar6.f10722g = m9;
    }

    private void N2(int i9, int i10) {
        this.f10697t.f10718c = this.f10698u.i() - i10;
        androidx.recyclerview.widget.LinearLayoutManager.c cVar = this.f10697t;
        cVar.f10720e = this.f10701x ? -1 : 1;
        cVar.f10719d = i9;
        cVar.f10721f = 1;
        cVar.f10717b = i10;
        cVar.f10722g = Integer.MIN_VALUE;
    }

    private void O2(androidx.recyclerview.widget.LinearLayoutManager.a aVar) {
        N2(aVar.f10708b, aVar.f10709c);
    }

    private void P2(int i9, int i10) {
        this.f10697t.f10718c = i10 - this.f10698u.m();
        androidx.recyclerview.widget.LinearLayoutManager.c cVar = this.f10697t;
        cVar.f10719d = i9;
        cVar.f10720e = this.f10701x ? 1 : -1;
        cVar.f10721f = -1;
        cVar.f10717b = i10;
        cVar.f10722g = Integer.MIN_VALUE;
    }

    private void Q2(androidx.recyclerview.widget.LinearLayoutManager.a aVar) {
        P2(aVar.f10708b, aVar.f10709c);
    }

    private int S1(androidx.recyclerview.widget.RecyclerView.y yVar) {
        if (O() == 0) {
            return 0;
        }
        X1();
        return androidx.recyclerview.widget.m.a(yVar, this.f10698u, c2(!this.f10703z, true), b2(!this.f10703z, true), this, this.f10703z);
    }

    private int T1(androidx.recyclerview.widget.RecyclerView.y yVar) {
        if (O() == 0) {
            return 0;
        }
        X1();
        return androidx.recyclerview.widget.m.b(yVar, this.f10698u, c2(!this.f10703z, true), b2(!this.f10703z, true), this, this.f10703z, this.f10701x);
    }

    private int U1(androidx.recyclerview.widget.RecyclerView.y yVar) {
        if (O() == 0) {
            return 0;
        }
        X1();
        return androidx.recyclerview.widget.m.c(yVar, this.f10698u, c2(!this.f10703z, true), b2(!this.f10703z, true), this, this.f10703z);
    }

    private android.view.View Z1() {
        return h2(0, O());
    }

    private android.view.View a2(androidx.recyclerview.widget.RecyclerView.u uVar, androidx.recyclerview.widget.RecyclerView.y yVar) {
        return l2(uVar, yVar, 0, O(), yVar.b());
    }

    private android.view.View e2() {
        return h2(O() - 1, -1);
    }

    private android.view.View f2(androidx.recyclerview.widget.RecyclerView.u uVar, androidx.recyclerview.widget.RecyclerView.y yVar) {
        return l2(uVar, yVar, O() - 1, -1, yVar.b());
    }

    private android.view.View j2() {
        return this.f10701x ? Z1() : e2();
    }

    private android.view.View k2() {
        return this.f10701x ? e2() : Z1();
    }

    private android.view.View m2(androidx.recyclerview.widget.RecyclerView.u uVar, androidx.recyclerview.widget.RecyclerView.y yVar) {
        return this.f10701x ? a2(uVar, yVar) : f2(uVar, yVar);
    }

    private android.view.View n2(androidx.recyclerview.widget.RecyclerView.u uVar, androidx.recyclerview.widget.RecyclerView.y yVar) {
        return this.f10701x ? f2(uVar, yVar) : a2(uVar, yVar);
    }

    private int o2(int i9, androidx.recyclerview.widget.RecyclerView.u uVar, androidx.recyclerview.widget.RecyclerView.y yVar, boolean z9) {
        int i10;
        int i11 = this.f10698u.i() - i9;
        if (i11 <= 0) {
            return 0;
        }
        int i12 = -F2(-i11, uVar, yVar);
        int i13 = i9 + i12;
        if (!z9 || (i10 = this.f10698u.i() - i13) <= 0) {
            return i12;
        }
        this.f10698u.r(i10);
        return i10 + i12;
    }

    private int p2(int i9, androidx.recyclerview.widget.RecyclerView.u uVar, androidx.recyclerview.widget.RecyclerView.y yVar, boolean z9) {
        int m9;
        int m10 = i9 - this.f10698u.m();
        if (m10 <= 0) {
            return 0;
        }
        int i10 = -F2(m10, uVar, yVar);
        int i11 = i9 + i10;
        if (!z9 || (m9 = i11 - this.f10698u.m()) <= 0) {
            return i10;
        }
        this.f10698u.r(-m9);
        return i10 - m9;
    }

    private android.view.View q2() {
        return N(this.f10701x ? 0 : O() - 1);
    }

    private android.view.View r2() {
        return N(this.f10701x ? O() - 1 : 0);
    }

    private void x2(androidx.recyclerview.widget.RecyclerView.u uVar, androidx.recyclerview.widget.RecyclerView.y yVar, int i9, int i10) {
        if (!yVar.g() || O() == 0 || yVar.e() || !P1()) {
            return;
        }
        java.util.List k9 = uVar.k();
        int size = k9.size();
        int l02 = l0(N(0));
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < size; i13++) {
            androidx.recyclerview.widget.RecyclerView.B b9 = (androidx.recyclerview.widget.RecyclerView.B) k9.get(i13);
            if (!b9.v()) {
                if ((b9.m() < l02) != this.f10701x) {
                    i11 += this.f10698u.e(b9.f10817a);
                } else {
                    i12 += this.f10698u.e(b9.f10817a);
                }
            }
        }
        this.f10697t.f10727l = k9;
        if (i11 > 0) {
            P2(l0(r2()), i9);
            androidx.recyclerview.widget.LinearLayoutManager.c cVar = this.f10697t;
            cVar.f10723h = i11;
            cVar.f10718c = 0;
            cVar.a();
            Y1(uVar, this.f10697t, yVar, false);
        }
        if (i12 > 0) {
            N2(l0(q2()), i10);
            androidx.recyclerview.widget.LinearLayoutManager.c cVar2 = this.f10697t;
            cVar2.f10723h = i12;
            cVar2.f10718c = 0;
            cVar2.a();
            Y1(uVar, this.f10697t, yVar, false);
        }
        this.f10697t.f10727l = null;
    }

    private void z2(androidx.recyclerview.widget.RecyclerView.u uVar, androidx.recyclerview.widget.LinearLayoutManager.c cVar) {
        if (!cVar.f10716a || cVar.f10728m) {
            return;
        }
        int i9 = cVar.f10722g;
        int i10 = cVar.f10724i;
        if (cVar.f10721f == -1) {
            B2(uVar, i9, i10);
        } else {
            C2(uVar, i9, i10);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int A(androidx.recyclerview.widget.RecyclerView.y yVar) {
        return U1(yVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int A1(int i9, androidx.recyclerview.widget.RecyclerView.u uVar, androidx.recyclerview.widget.RecyclerView.y yVar) {
        if (this.f10696s == 1) {
            return 0;
        }
        return F2(i9, uVar, yVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void B1(int i9) {
        this.f10688A = i9;
        this.f10689B = Integer.MIN_VALUE;
        androidx.recyclerview.widget.LinearLayoutManager.SavedState savedState = this.f10691D;
        if (savedState != null) {
            savedState.l();
        }
        x1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int C1(int i9, androidx.recyclerview.widget.RecyclerView.u uVar, androidx.recyclerview.widget.RecyclerView.y yVar) {
        if (this.f10696s == 0) {
            return 0;
        }
        return F2(i9, uVar, yVar);
    }

    boolean D2() {
        return this.f10698u.k() == 0 && this.f10698u.h() == 0;
    }

    int F2(int i9, androidx.recyclerview.widget.RecyclerView.u uVar, androidx.recyclerview.widget.RecyclerView.y yVar) {
        if (O() == 0 || i9 == 0) {
            return 0;
        }
        X1();
        this.f10697t.f10716a = true;
        int i10 = i9 > 0 ? 1 : -1;
        int abs = java.lang.Math.abs(i9);
        M2(i10, abs, true, yVar);
        androidx.recyclerview.widget.LinearLayoutManager.c cVar = this.f10697t;
        int Y12 = cVar.f10722g + Y1(uVar, cVar, yVar, false);
        if (Y12 < 0) {
            return 0;
        }
        if (abs > Y12) {
            i9 = i10 * Y12;
        }
        this.f10698u.r(-i9);
        this.f10697t.f10726k = i9;
        return i9;
    }

    public void G2(int i9) {
        if (i9 != 0 && i9 != 1) {
            throw new java.lang.IllegalArgumentException("invalid orientation:" + i9);
        }
        l(null);
        if (i9 != this.f10696s || this.f10698u == null) {
            androidx.recyclerview.widget.i b9 = androidx.recyclerview.widget.i.b(this, i9);
            this.f10698u = b9;
            this.f10692E.f10707a = b9;
            this.f10696s = i9;
            x1();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public android.view.View H(int i9) {
        int O9 = O();
        if (O9 == 0) {
            return null;
        }
        int l02 = i9 - l0(N(0));
        if (l02 >= 0 && l02 < O9) {
            android.view.View N9 = N(l02);
            if (l0(N9) == i9) {
                return N9;
            }
        }
        return super.H(i9);
    }

    public void H2(boolean z9) {
        l(null);
        if (z9 == this.f10700w) {
            return;
        }
        this.f10700w = z9;
        x1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public androidx.recyclerview.widget.RecyclerView.p I() {
        return new androidx.recyclerview.widget.RecyclerView.p(-2, -2);
    }

    public void I2(boolean z9) {
        l(null);
        if (this.f10702y == z9) {
            return;
        }
        this.f10702y = z9;
        x1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    boolean K1() {
        return (c0() == 1073741824 || t0() == 1073741824 || !u0()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void M0(androidx.recyclerview.widget.RecyclerView recyclerView, androidx.recyclerview.widget.RecyclerView.u uVar) {
        super.M0(recyclerView, uVar);
        if (this.f10690C) {
            o1(uVar);
            uVar.c();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void M1(androidx.recyclerview.widget.RecyclerView recyclerView, androidx.recyclerview.widget.RecyclerView.y yVar, int i9) {
        androidx.recyclerview.widget.g gVar = new androidx.recyclerview.widget.g(recyclerView.getContext());
        gVar.p(i9);
        N1(gVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public android.view.View N0(android.view.View view, int i9, androidx.recyclerview.widget.RecyclerView.u uVar, androidx.recyclerview.widget.RecyclerView.y yVar) {
        int V12;
        E2();
        if (O() == 0 || (V12 = V1(i9)) == Integer.MIN_VALUE) {
            return null;
        }
        X1();
        M2(V12, (int) (this.f10698u.n() * 0.33333334f), false, yVar);
        androidx.recyclerview.widget.LinearLayoutManager.c cVar = this.f10697t;
        cVar.f10722g = Integer.MIN_VALUE;
        cVar.f10716a = false;
        Y1(uVar, cVar, yVar, true);
        android.view.View k22 = V12 == -1 ? k2() : j2();
        android.view.View r22 = V12 == -1 ? r2() : q2();
        if (!r22.hasFocusable()) {
            return k22;
        }
        if (k22 == null) {
            return null;
        }
        return r22;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void O0(android.view.accessibility.AccessibilityEvent accessibilityEvent) {
        super.O0(accessibilityEvent);
        if (O() > 0) {
            accessibilityEvent.setFromIndex(d2());
            accessibilityEvent.setToIndex(g2());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean P1() {
        return this.f10691D == null && this.f10699v == this.f10702y;
    }

    protected void Q1(androidx.recyclerview.widget.RecyclerView.y yVar, int[] iArr) {
        int i9;
        int s22 = s2(yVar);
        if (this.f10697t.f10721f == -1) {
            i9 = 0;
        } else {
            i9 = s22;
            s22 = 0;
        }
        iArr[0] = s22;
        iArr[1] = i9;
    }

    void R1(androidx.recyclerview.widget.RecyclerView.y yVar, androidx.recyclerview.widget.LinearLayoutManager.c cVar, androidx.recyclerview.widget.RecyclerView.o.c cVar2) {
        int i9 = cVar.f10719d;
        if (i9 < 0 || i9 >= yVar.b()) {
            return;
        }
        cVar2.a(i9, java.lang.Math.max(0, cVar.f10722g));
    }

    int V1(int i9) {
        return i9 != 1 ? i9 != 2 ? i9 != 17 ? i9 != 33 ? i9 != 66 ? (i9 == 130 && this.f10696s == 1) ? 1 : Integer.MIN_VALUE : this.f10696s == 0 ? 1 : Integer.MIN_VALUE : this.f10696s == 1 ? -1 : Integer.MIN_VALUE : this.f10696s == 0 ? -1 : Integer.MIN_VALUE : (this.f10696s != 1 && u2()) ? -1 : 1 : (this.f10696s != 1 && u2()) ? 1 : -1;
    }

    androidx.recyclerview.widget.LinearLayoutManager.c W1() {
        return new androidx.recyclerview.widget.LinearLayoutManager.c();
    }

    void X1() {
        if (this.f10697t == null) {
            this.f10697t = W1();
        }
    }

    int Y1(androidx.recyclerview.widget.RecyclerView.u uVar, androidx.recyclerview.widget.LinearLayoutManager.c cVar, androidx.recyclerview.widget.RecyclerView.y yVar, boolean z9) {
        int i9 = cVar.f10718c;
        int i10 = cVar.f10722g;
        if (i10 != Integer.MIN_VALUE) {
            if (i9 < 0) {
                cVar.f10722g = i10 + i9;
            }
            z2(uVar, cVar);
        }
        int i11 = cVar.f10718c + cVar.f10723h;
        androidx.recyclerview.widget.LinearLayoutManager.b bVar = this.f10693F;
        while (true) {
            if ((!cVar.f10728m && i11 <= 0) || !cVar.c(yVar)) {
                break;
            }
            bVar.a();
            w2(uVar, yVar, cVar, bVar);
            if (!bVar.f10713b) {
                cVar.f10717b += bVar.f10712a * cVar.f10721f;
                if (!bVar.f10714c || cVar.f10727l != null || !yVar.e()) {
                    int i12 = cVar.f10718c;
                    int i13 = bVar.f10712a;
                    cVar.f10718c = i12 - i13;
                    i11 -= i13;
                }
                int i14 = cVar.f10722g;
                if (i14 != Integer.MIN_VALUE) {
                    int i15 = i14 + bVar.f10712a;
                    cVar.f10722g = i15;
                    int i16 = cVar.f10718c;
                    if (i16 < 0) {
                        cVar.f10722g = i15 + i16;
                    }
                    z2(uVar, cVar);
                }
                if (z9 && bVar.f10715d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i9 - cVar.f10718c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void b1(androidx.recyclerview.widget.RecyclerView.u uVar, androidx.recyclerview.widget.RecyclerView.y yVar) {
        int i9;
        int i10;
        int i11;
        int i12;
        int o22;
        int i13;
        android.view.View H9;
        int g9;
        int i14;
        int i15 = -1;
        if (!(this.f10691D == null && this.f10688A == -1) && yVar.b() == 0) {
            o1(uVar);
            return;
        }
        androidx.recyclerview.widget.LinearLayoutManager.SavedState savedState = this.f10691D;
        if (savedState != null && savedState.i()) {
            this.f10688A = this.f10691D.f10704a;
        }
        X1();
        this.f10697t.f10716a = false;
        E2();
        android.view.View a02 = a0();
        androidx.recyclerview.widget.LinearLayoutManager.a aVar = this.f10692E;
        if (!aVar.f10711e || this.f10688A != -1 || this.f10691D != null) {
            aVar.e();
            androidx.recyclerview.widget.LinearLayoutManager.a aVar2 = this.f10692E;
            aVar2.f10710d = this.f10701x ^ this.f10702y;
            L2(uVar, yVar, aVar2);
            this.f10692E.f10711e = true;
        } else if (a02 != null && (this.f10698u.g(a02) >= this.f10698u.i() || this.f10698u.d(a02) <= this.f10698u.m())) {
            this.f10692E.c(a02, l0(a02));
        }
        androidx.recyclerview.widget.LinearLayoutManager.c cVar = this.f10697t;
        cVar.f10721f = cVar.f10726k >= 0 ? 1 : -1;
        int[] iArr = this.f10695H;
        iArr[0] = 0;
        iArr[1] = 0;
        Q1(yVar, iArr);
        int max = java.lang.Math.max(0, this.f10695H[0]) + this.f10698u.m();
        int max2 = java.lang.Math.max(0, this.f10695H[1]) + this.f10698u.j();
        if (yVar.e() && (i13 = this.f10688A) != -1 && this.f10689B != Integer.MIN_VALUE && (H9 = H(i13)) != null) {
            if (this.f10701x) {
                i14 = this.f10698u.i() - this.f10698u.d(H9);
                g9 = this.f10689B;
            } else {
                g9 = this.f10698u.g(H9) - this.f10698u.m();
                i14 = this.f10689B;
            }
            int i16 = i14 - g9;
            if (i16 > 0) {
                max += i16;
            } else {
                max2 -= i16;
            }
        }
        androidx.recyclerview.widget.LinearLayoutManager.a aVar3 = this.f10692E;
        if (!aVar3.f10710d ? !this.f10701x : this.f10701x) {
            i15 = 1;
        }
        y2(uVar, yVar, aVar3, i15);
        B(uVar);
        this.f10697t.f10728m = D2();
        this.f10697t.f10725j = yVar.e();
        this.f10697t.f10724i = 0;
        androidx.recyclerview.widget.LinearLayoutManager.a aVar4 = this.f10692E;
        if (aVar4.f10710d) {
            Q2(aVar4);
            androidx.recyclerview.widget.LinearLayoutManager.c cVar2 = this.f10697t;
            cVar2.f10723h = max;
            Y1(uVar, cVar2, yVar, false);
            androidx.recyclerview.widget.LinearLayoutManager.c cVar3 = this.f10697t;
            i10 = cVar3.f10717b;
            int i17 = cVar3.f10719d;
            int i18 = cVar3.f10718c;
            if (i18 > 0) {
                max2 += i18;
            }
            O2(this.f10692E);
            androidx.recyclerview.widget.LinearLayoutManager.c cVar4 = this.f10697t;
            cVar4.f10723h = max2;
            cVar4.f10719d += cVar4.f10720e;
            Y1(uVar, cVar4, yVar, false);
            androidx.recyclerview.widget.LinearLayoutManager.c cVar5 = this.f10697t;
            i9 = cVar5.f10717b;
            int i19 = cVar5.f10718c;
            if (i19 > 0) {
                P2(i17, i10);
                androidx.recyclerview.widget.LinearLayoutManager.c cVar6 = this.f10697t;
                cVar6.f10723h = i19;
                Y1(uVar, cVar6, yVar, false);
                i10 = this.f10697t.f10717b;
            }
        } else {
            O2(aVar4);
            androidx.recyclerview.widget.LinearLayoutManager.c cVar7 = this.f10697t;
            cVar7.f10723h = max2;
            Y1(uVar, cVar7, yVar, false);
            androidx.recyclerview.widget.LinearLayoutManager.c cVar8 = this.f10697t;
            i9 = cVar8.f10717b;
            int i20 = cVar8.f10719d;
            int i21 = cVar8.f10718c;
            if (i21 > 0) {
                max += i21;
            }
            Q2(this.f10692E);
            androidx.recyclerview.widget.LinearLayoutManager.c cVar9 = this.f10697t;
            cVar9.f10723h = max;
            cVar9.f10719d += cVar9.f10720e;
            Y1(uVar, cVar9, yVar, false);
            androidx.recyclerview.widget.LinearLayoutManager.c cVar10 = this.f10697t;
            i10 = cVar10.f10717b;
            int i22 = cVar10.f10718c;
            if (i22 > 0) {
                N2(i20, i9);
                androidx.recyclerview.widget.LinearLayoutManager.c cVar11 = this.f10697t;
                cVar11.f10723h = i22;
                Y1(uVar, cVar11, yVar, false);
                i9 = this.f10697t.f10717b;
            }
        }
        if (O() > 0) {
            if (this.f10701x ^ this.f10702y) {
                int o23 = o2(i9, uVar, yVar, true);
                i11 = i10 + o23;
                i12 = i9 + o23;
                o22 = p2(i11, uVar, yVar, false);
            } else {
                int p22 = p2(i10, uVar, yVar, true);
                i11 = i10 + p22;
                i12 = i9 + p22;
                o22 = o2(i12, uVar, yVar, false);
            }
            i10 = i11 + o22;
            i9 = i12 + o22;
        }
        x2(uVar, yVar, i10, i9);
        if (yVar.e()) {
            this.f10692E.e();
        } else {
            this.f10698u.s();
        }
        this.f10699v = this.f10702y;
    }

    android.view.View b2(boolean z9, boolean z10) {
        return this.f10701x ? i2(0, O(), z9, z10) : i2(O() - 1, -1, z9, z10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.x.b
    public android.graphics.PointF c(int i9) {
        if (O() == 0) {
            return null;
        }
        int i10 = (i9 < l0(N(0))) != this.f10701x ? -1 : 1;
        return this.f10696s == 0 ? new android.graphics.PointF(i10, 0.0f) : new android.graphics.PointF(0.0f, i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void c1(androidx.recyclerview.widget.RecyclerView.y yVar) {
        super.c1(yVar);
        this.f10691D = null;
        this.f10688A = -1;
        this.f10689B = Integer.MIN_VALUE;
        this.f10692E.e();
    }

    android.view.View c2(boolean z9, boolean z10) {
        return this.f10701x ? i2(O() - 1, -1, z9, z10) : i2(0, O(), z9, z10);
    }

    public int d2() {
        android.view.View i22 = i2(0, O(), false, true);
        if (i22 == null) {
            return -1;
        }
        return l0(i22);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void g1(android.os.Parcelable parcelable) {
        if (parcelable instanceof androidx.recyclerview.widget.LinearLayoutManager.SavedState) {
            this.f10691D = (androidx.recyclerview.widget.LinearLayoutManager.SavedState) parcelable;
            x1();
        }
    }

    public int g2() {
        android.view.View i22 = i2(O() - 1, -1, false, true);
        if (i22 == null) {
            return -1;
        }
        return l0(i22);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public android.os.Parcelable h1() {
        if (this.f10691D != null) {
            return new androidx.recyclerview.widget.LinearLayoutManager.SavedState(this.f10691D);
        }
        androidx.recyclerview.widget.LinearLayoutManager.SavedState savedState = new androidx.recyclerview.widget.LinearLayoutManager.SavedState();
        if (O() <= 0) {
            savedState.l();
            return savedState;
        }
        X1();
        boolean z9 = this.f10699v ^ this.f10701x;
        savedState.f10706c = z9;
        if (z9) {
            android.view.View q22 = q2();
            savedState.f10705b = this.f10698u.i() - this.f10698u.d(q22);
            savedState.f10704a = l0(q22);
            return savedState;
        }
        android.view.View r22 = r2();
        savedState.f10704a = l0(r22);
        savedState.f10705b = this.f10698u.g(r22) - this.f10698u.m();
        return savedState;
    }

    android.view.View h2(int i9, int i10) {
        int i11;
        int i12;
        X1();
        if (i10 <= i9 && i10 >= i9) {
            return N(i9);
        }
        if (this.f10698u.g(N(i9)) < this.f10698u.m()) {
            i11 = 16644;
            i12 = 16388;
        } else {
            i11 = 4161;
            i12 = com.appff.haptic.base.Utils.TRANSIENT_EVENT;
        }
        return this.f10696s == 0 ? this.f10858e.a(i9, i10, i11, i12) : this.f10859f.a(i9, i10, i11, i12);
    }

    android.view.View i2(int i9, int i10, boolean z9, boolean z10) {
        X1();
        int i11 = z9 ? 24579 : 320;
        int i12 = z10 ? 320 : 0;
        return this.f10696s == 0 ? this.f10858e.a(i9, i10, i11, i12) : this.f10859f.a(i9, i10, i11, i12);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void l(java.lang.String str) {
        if (this.f10691D == null) {
            super.l(str);
        }
    }

    android.view.View l2(androidx.recyclerview.widget.RecyclerView.u uVar, androidx.recyclerview.widget.RecyclerView.y yVar, int i9, int i10, int i11) {
        X1();
        int m9 = this.f10698u.m();
        int i12 = this.f10698u.i();
        int i13 = i10 > i9 ? 1 : -1;
        android.view.View view = null;
        android.view.View view2 = null;
        while (i9 != i10) {
            android.view.View N9 = N(i9);
            int l02 = l0(N9);
            if (l02 >= 0 && l02 < i11) {
                if (((androidx.recyclerview.widget.RecyclerView.p) N9.getLayoutParams()).c()) {
                    if (view2 == null) {
                        view2 = N9;
                    }
                } else {
                    if (this.f10698u.g(N9) < i12 && this.f10698u.d(N9) >= m9) {
                        return N9;
                    }
                    if (view == null) {
                        view = N9;
                    }
                }
            }
            i9 += i13;
        }
        return view != null ? view : view2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean p() {
        return this.f10696s == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean q() {
        return this.f10696s == 1;
    }

    protected int s2(androidx.recyclerview.widget.RecyclerView.y yVar) {
        if (yVar.d()) {
            return this.f10698u.n();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void t(int i9, int i10, androidx.recyclerview.widget.RecyclerView.y yVar, androidx.recyclerview.widget.RecyclerView.o.c cVar) {
        if (this.f10696s != 0) {
            i9 = i10;
        }
        if (O() == 0 || i9 == 0) {
            return;
        }
        X1();
        M2(i9 > 0 ? 1 : -1, java.lang.Math.abs(i9), true, yVar);
        R1(yVar, this.f10697t, cVar);
    }

    public int t2() {
        return this.f10696s;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void u(int i9, androidx.recyclerview.widget.RecyclerView.o.c cVar) {
        boolean z9;
        int i10;
        androidx.recyclerview.widget.LinearLayoutManager.SavedState savedState = this.f10691D;
        if (savedState == null || !savedState.i()) {
            E2();
            z9 = this.f10701x;
            i10 = this.f10688A;
            if (i10 == -1) {
                i10 = z9 ? i9 - 1 : 0;
            }
        } else {
            androidx.recyclerview.widget.LinearLayoutManager.SavedState savedState2 = this.f10691D;
            z9 = savedState2.f10706c;
            i10 = savedState2.f10704a;
        }
        int i11 = z9 ? -1 : 1;
        for (int i12 = 0; i12 < this.f10694G && i10 >= 0 && i10 < i9; i12++) {
            cVar.a(i10, 0);
            i10 += i11;
        }
    }

    protected boolean u2() {
        return d0() == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int v(androidx.recyclerview.widget.RecyclerView.y yVar) {
        return S1(yVar);
    }

    public boolean v2() {
        return this.f10703z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int w(androidx.recyclerview.widget.RecyclerView.y yVar) {
        return T1(yVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean w0() {
        return true;
    }

    void w2(androidx.recyclerview.widget.RecyclerView.u uVar, androidx.recyclerview.widget.RecyclerView.y yVar, androidx.recyclerview.widget.LinearLayoutManager.c cVar, androidx.recyclerview.widget.LinearLayoutManager.b bVar) {
        int i9;
        int i10;
        int i11;
        int i12;
        int i02;
        int f9;
        int i13;
        int i14;
        android.view.View d9 = cVar.d(uVar);
        if (d9 == null) {
            bVar.f10713b = true;
            return;
        }
        androidx.recyclerview.widget.RecyclerView.p pVar = (androidx.recyclerview.widget.RecyclerView.p) d9.getLayoutParams();
        if (cVar.f10727l == null) {
            if (this.f10701x == (cVar.f10721f == -1)) {
                i(d9);
            } else {
                j(d9, 0);
            }
        } else {
            if (this.f10701x == (cVar.f10721f == -1)) {
                g(d9);
            } else {
                h(d9, 0);
            }
        }
        E0(d9, 0, 0);
        bVar.f10712a = this.f10698u.e(d9);
        if (this.f10696s == 1) {
            if (u2()) {
                f9 = s0() - j0();
                i02 = f9 - this.f10698u.f(d9);
            } else {
                i02 = i0();
                f9 = this.f10698u.f(d9) + i02;
            }
            if (cVar.f10721f == -1) {
                i14 = cVar.f10717b;
                i13 = i14 - bVar.f10712a;
            } else {
                i13 = cVar.f10717b;
                i14 = bVar.f10712a + i13;
            }
            int i15 = i02;
            i12 = i13;
            i11 = i15;
            i10 = i14;
            i9 = f9;
        } else {
            int k02 = k0();
            int f10 = this.f10698u.f(d9) + k02;
            if (cVar.f10721f == -1) {
                int i16 = cVar.f10717b;
                i11 = i16 - bVar.f10712a;
                i9 = i16;
                i10 = f10;
            } else {
                int i17 = cVar.f10717b;
                i9 = bVar.f10712a + i17;
                i10 = f10;
                i11 = i17;
            }
            i12 = k02;
        }
        D0(d9, i11, i12, i9, i10);
        if (pVar.c() || pVar.b()) {
            bVar.f10714c = true;
        }
        bVar.f10715d = d9.hasFocusable();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int x(androidx.recyclerview.widget.RecyclerView.y yVar) {
        return U1(yVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int y(androidx.recyclerview.widget.RecyclerView.y yVar) {
        return S1(yVar);
    }

    void y2(androidx.recyclerview.widget.RecyclerView.u uVar, androidx.recyclerview.widget.RecyclerView.y yVar, androidx.recyclerview.widget.LinearLayoutManager.a aVar, int i9) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int z(androidx.recyclerview.widget.RecyclerView.y yVar) {
        return T1(yVar);
    }

    public LinearLayoutManager(android.content.Context context, android.util.AttributeSet attributeSet, int i9, int i10) {
        this.f10696s = 1;
        this.f10700w = false;
        this.f10701x = false;
        this.f10702y = false;
        this.f10703z = true;
        this.f10688A = -1;
        this.f10689B = Integer.MIN_VALUE;
        this.f10691D = null;
        this.f10692E = new androidx.recyclerview.widget.LinearLayoutManager.a();
        this.f10693F = new androidx.recyclerview.widget.LinearLayoutManager.b();
        this.f10694G = 2;
        this.f10695H = new int[2];
        androidx.recyclerview.widget.RecyclerView.o.d m02 = androidx.recyclerview.widget.RecyclerView.o.m0(context, attributeSet, i9, i10);
        G2(m02.f10874a);
        H2(m02.f10876c);
        I2(m02.f10877d);
    }
}
