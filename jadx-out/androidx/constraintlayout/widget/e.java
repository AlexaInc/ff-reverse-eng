package androidx.constraintlayout.widget;

/* loaded from: /home/user/ff_apk/classes.dex */
public class e {

    /* renamed from: d, reason: collision with root package name */
    private static final int[] f8562d = {0, 4, 8};

    /* renamed from: e, reason: collision with root package name */
    private static android.util.SparseIntArray f8563e;

    /* renamed from: a, reason: collision with root package name */
    private java.util.HashMap f8564a = new java.util.HashMap();

    /* renamed from: b, reason: collision with root package name */
    private boolean f8565b = true;

    /* renamed from: c, reason: collision with root package name */
    private java.util.HashMap f8566c = new java.util.HashMap();

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        int f8567a;

        /* renamed from: b, reason: collision with root package name */
        public final androidx.constraintlayout.widget.e.d f8568b = new androidx.constraintlayout.widget.e.d();

        /* renamed from: c, reason: collision with root package name */
        public final androidx.constraintlayout.widget.e.c f8569c = new androidx.constraintlayout.widget.e.c();

        /* renamed from: d, reason: collision with root package name */
        public final androidx.constraintlayout.widget.e.b f8570d = new androidx.constraintlayout.widget.e.b();

        /* renamed from: e, reason: collision with root package name */
        public final androidx.constraintlayout.widget.e.C0155e f8571e = new androidx.constraintlayout.widget.e.C0155e();

        /* renamed from: f, reason: collision with root package name */
        public java.util.HashMap f8572f = new java.util.HashMap();

        /* JADX INFO: Access modifiers changed from: private */
        public void d(int i9, androidx.constraintlayout.widget.ConstraintLayout.b bVar) {
            this.f8567a = i9;
            androidx.constraintlayout.widget.e.b bVar2 = this.f8570d;
            bVar2.f8614h = bVar.f8476d;
            bVar2.f8616i = bVar.f8478e;
            bVar2.f8618j = bVar.f8480f;
            bVar2.f8620k = bVar.f8482g;
            bVar2.f8621l = bVar.f8484h;
            bVar2.f8622m = bVar.f8486i;
            bVar2.f8623n = bVar.f8488j;
            bVar2.f8624o = bVar.f8490k;
            bVar2.f8625p = bVar.f8492l;
            bVar2.f8626q = bVar.f8500p;
            bVar2.f8627r = bVar.f8501q;
            bVar2.f8628s = bVar.f8502r;
            bVar2.f8629t = bVar.f8503s;
            bVar2.f8630u = bVar.f8510z;
            bVar2.f8631v = bVar.f8444A;
            bVar2.f8632w = bVar.f8445B;
            bVar2.f8633x = bVar.f8494m;
            bVar2.f8634y = bVar.f8496n;
            bVar2.f8635z = bVar.f8498o;
            bVar2.f8574A = bVar.f8460Q;
            bVar2.f8575B = bVar.f8461R;
            bVar2.f8576C = bVar.f8462S;
            bVar2.f8612g = bVar.f8474c;
            bVar2.f8608e = bVar.f8470a;
            bVar2.f8610f = bVar.f8472b;
            bVar2.f8604c = ((android.view.ViewGroup.MarginLayoutParams) bVar).width;
            bVar2.f8606d = ((android.view.ViewGroup.MarginLayoutParams) bVar).height;
            bVar2.f8577D = ((android.view.ViewGroup.MarginLayoutParams) bVar).leftMargin;
            bVar2.f8578E = ((android.view.ViewGroup.MarginLayoutParams) bVar).rightMargin;
            bVar2.f8579F = ((android.view.ViewGroup.MarginLayoutParams) bVar).topMargin;
            bVar2.f8580G = ((android.view.ViewGroup.MarginLayoutParams) bVar).bottomMargin;
            bVar2.f8589P = bVar.f8449F;
            bVar2.f8590Q = bVar.f8448E;
            bVar2.f8592S = bVar.f8451H;
            bVar2.f8591R = bVar.f8450G;
            bVar2.f8615h0 = bVar.f8463T;
            bVar2.f8617i0 = bVar.f8464U;
            bVar2.f8593T = bVar.f8452I;
            bVar2.f8594U = bVar.f8453J;
            bVar2.f8595V = bVar.f8456M;
            bVar2.f8596W = bVar.f8457N;
            bVar2.f8597X = bVar.f8454K;
            bVar2.f8598Y = bVar.f8455L;
            bVar2.f8599Z = bVar.f8458O;
            bVar2.f8601a0 = bVar.f8459P;
            bVar2.f8613g0 = bVar.f8465V;
            bVar2.f8584K = bVar.f8505u;
            bVar2.f8586M = bVar.f8507w;
            bVar2.f8583J = bVar.f8504t;
            bVar2.f8585L = bVar.f8506v;
            bVar2.f8588O = bVar.f8508x;
            bVar2.f8587N = bVar.f8509y;
            bVar2.f8581H = bVar.getMarginEnd();
            this.f8570d.f8582I = bVar.getMarginStart();
        }

        public void b(androidx.constraintlayout.widget.ConstraintLayout.b bVar) {
            androidx.constraintlayout.widget.e.b bVar2 = this.f8570d;
            bVar.f8476d = bVar2.f8614h;
            bVar.f8478e = bVar2.f8616i;
            bVar.f8480f = bVar2.f8618j;
            bVar.f8482g = bVar2.f8620k;
            bVar.f8484h = bVar2.f8621l;
            bVar.f8486i = bVar2.f8622m;
            bVar.f8488j = bVar2.f8623n;
            bVar.f8490k = bVar2.f8624o;
            bVar.f8492l = bVar2.f8625p;
            bVar.f8500p = bVar2.f8626q;
            bVar.f8501q = bVar2.f8627r;
            bVar.f8502r = bVar2.f8628s;
            bVar.f8503s = bVar2.f8629t;
            ((android.view.ViewGroup.MarginLayoutParams) bVar).leftMargin = bVar2.f8577D;
            ((android.view.ViewGroup.MarginLayoutParams) bVar).rightMargin = bVar2.f8578E;
            ((android.view.ViewGroup.MarginLayoutParams) bVar).topMargin = bVar2.f8579F;
            ((android.view.ViewGroup.MarginLayoutParams) bVar).bottomMargin = bVar2.f8580G;
            bVar.f8508x = bVar2.f8588O;
            bVar.f8509y = bVar2.f8587N;
            bVar.f8505u = bVar2.f8584K;
            bVar.f8507w = bVar2.f8586M;
            bVar.f8510z = bVar2.f8630u;
            bVar.f8444A = bVar2.f8631v;
            bVar.f8494m = bVar2.f8633x;
            bVar.f8496n = bVar2.f8634y;
            bVar.f8498o = bVar2.f8635z;
            bVar.f8445B = bVar2.f8632w;
            bVar.f8460Q = bVar2.f8574A;
            bVar.f8461R = bVar2.f8575B;
            bVar.f8449F = bVar2.f8589P;
            bVar.f8448E = bVar2.f8590Q;
            bVar.f8451H = bVar2.f8592S;
            bVar.f8450G = bVar2.f8591R;
            bVar.f8463T = bVar2.f8615h0;
            bVar.f8464U = bVar2.f8617i0;
            bVar.f8452I = bVar2.f8593T;
            bVar.f8453J = bVar2.f8594U;
            bVar.f8456M = bVar2.f8595V;
            bVar.f8457N = bVar2.f8596W;
            bVar.f8454K = bVar2.f8597X;
            bVar.f8455L = bVar2.f8598Y;
            bVar.f8458O = bVar2.f8599Z;
            bVar.f8459P = bVar2.f8601a0;
            bVar.f8462S = bVar2.f8576C;
            bVar.f8474c = bVar2.f8612g;
            bVar.f8470a = bVar2.f8608e;
            bVar.f8472b = bVar2.f8610f;
            ((android.view.ViewGroup.MarginLayoutParams) bVar).width = bVar2.f8604c;
            ((android.view.ViewGroup.MarginLayoutParams) bVar).height = bVar2.f8606d;
            java.lang.String str = bVar2.f8613g0;
            if (str != null) {
                bVar.f8465V = str;
            }
            bVar.setMarginStart(bVar2.f8582I);
            bVar.setMarginEnd(this.f8570d.f8581H);
            bVar.a();
        }

        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public androidx.constraintlayout.widget.e.a clone() {
            androidx.constraintlayout.widget.e.a aVar = new androidx.constraintlayout.widget.e.a();
            aVar.f8570d.a(this.f8570d);
            aVar.f8569c.a(this.f8569c);
            aVar.f8568b.a(this.f8568b);
            aVar.f8571e.a(this.f8571e);
            aVar.f8567a = this.f8567a;
            return aVar;
        }
    }

    public static class b {

        /* renamed from: k0, reason: collision with root package name */
        private static android.util.SparseIntArray f8573k0;

        /* renamed from: c, reason: collision with root package name */
        public int f8604c;

        /* renamed from: d, reason: collision with root package name */
        public int f8606d;

        /* renamed from: e0, reason: collision with root package name */
        public int[] f8609e0;

        /* renamed from: f0, reason: collision with root package name */
        public java.lang.String f8611f0;

        /* renamed from: g0, reason: collision with root package name */
        public java.lang.String f8613g0;

        /* renamed from: a, reason: collision with root package name */
        public boolean f8600a = false;

        /* renamed from: b, reason: collision with root package name */
        public boolean f8602b = false;

        /* renamed from: e, reason: collision with root package name */
        public int f8608e = -1;

        /* renamed from: f, reason: collision with root package name */
        public int f8610f = -1;

        /* renamed from: g, reason: collision with root package name */
        public float f8612g = -1.0f;

        /* renamed from: h, reason: collision with root package name */
        public int f8614h = -1;

        /* renamed from: i, reason: collision with root package name */
        public int f8616i = -1;

        /* renamed from: j, reason: collision with root package name */
        public int f8618j = -1;

        /* renamed from: k, reason: collision with root package name */
        public int f8620k = -1;

        /* renamed from: l, reason: collision with root package name */
        public int f8621l = -1;

        /* renamed from: m, reason: collision with root package name */
        public int f8622m = -1;

        /* renamed from: n, reason: collision with root package name */
        public int f8623n = -1;

        /* renamed from: o, reason: collision with root package name */
        public int f8624o = -1;

        /* renamed from: p, reason: collision with root package name */
        public int f8625p = -1;

        /* renamed from: q, reason: collision with root package name */
        public int f8626q = -1;

        /* renamed from: r, reason: collision with root package name */
        public int f8627r = -1;

        /* renamed from: s, reason: collision with root package name */
        public int f8628s = -1;

        /* renamed from: t, reason: collision with root package name */
        public int f8629t = -1;

        /* renamed from: u, reason: collision with root package name */
        public float f8630u = 0.5f;

        /* renamed from: v, reason: collision with root package name */
        public float f8631v = 0.5f;

        /* renamed from: w, reason: collision with root package name */
        public java.lang.String f8632w = null;

        /* renamed from: x, reason: collision with root package name */
        public int f8633x = -1;

        /* renamed from: y, reason: collision with root package name */
        public int f8634y = 0;

        /* renamed from: z, reason: collision with root package name */
        public float f8635z = 0.0f;

        /* renamed from: A, reason: collision with root package name */
        public int f8574A = -1;

        /* renamed from: B, reason: collision with root package name */
        public int f8575B = -1;

        /* renamed from: C, reason: collision with root package name */
        public int f8576C = -1;

        /* renamed from: D, reason: collision with root package name */
        public int f8577D = -1;

        /* renamed from: E, reason: collision with root package name */
        public int f8578E = -1;

        /* renamed from: F, reason: collision with root package name */
        public int f8579F = -1;

        /* renamed from: G, reason: collision with root package name */
        public int f8580G = -1;

        /* renamed from: H, reason: collision with root package name */
        public int f8581H = -1;

        /* renamed from: I, reason: collision with root package name */
        public int f8582I = -1;

        /* renamed from: J, reason: collision with root package name */
        public int f8583J = -1;

        /* renamed from: K, reason: collision with root package name */
        public int f8584K = -1;

        /* renamed from: L, reason: collision with root package name */
        public int f8585L = -1;

        /* renamed from: M, reason: collision with root package name */
        public int f8586M = -1;

        /* renamed from: N, reason: collision with root package name */
        public int f8587N = -1;

        /* renamed from: O, reason: collision with root package name */
        public int f8588O = -1;

        /* renamed from: P, reason: collision with root package name */
        public float f8589P = -1.0f;

        /* renamed from: Q, reason: collision with root package name */
        public float f8590Q = -1.0f;

        /* renamed from: R, reason: collision with root package name */
        public int f8591R = 0;

        /* renamed from: S, reason: collision with root package name */
        public int f8592S = 0;

        /* renamed from: T, reason: collision with root package name */
        public int f8593T = 0;

        /* renamed from: U, reason: collision with root package name */
        public int f8594U = 0;

        /* renamed from: V, reason: collision with root package name */
        public int f8595V = -1;

        /* renamed from: W, reason: collision with root package name */
        public int f8596W = -1;

        /* renamed from: X, reason: collision with root package name */
        public int f8597X = -1;

        /* renamed from: Y, reason: collision with root package name */
        public int f8598Y = -1;

        /* renamed from: Z, reason: collision with root package name */
        public float f8599Z = 1.0f;

        /* renamed from: a0, reason: collision with root package name */
        public float f8601a0 = 1.0f;

        /* renamed from: b0, reason: collision with root package name */
        public int f8603b0 = -1;

        /* renamed from: c0, reason: collision with root package name */
        public int f8605c0 = 0;

        /* renamed from: d0, reason: collision with root package name */
        public int f8607d0 = -1;

        /* renamed from: h0, reason: collision with root package name */
        public boolean f8615h0 = false;

        /* renamed from: i0, reason: collision with root package name */
        public boolean f8617i0 = false;

        /* renamed from: j0, reason: collision with root package name */
        public boolean f8619j0 = true;

        static {
            android.util.SparseIntArray sparseIntArray = new android.util.SparseIntArray();
            f8573k0 = sparseIntArray;
            sparseIntArray.append(androidx.constraintlayout.widget.i.f8769R3, 24);
            f8573k0.append(androidx.constraintlayout.widget.i.f8775S3, 25);
            f8573k0.append(androidx.constraintlayout.widget.i.f8787U3, 28);
            f8573k0.append(androidx.constraintlayout.widget.i.f8793V3, 29);
            f8573k0.append(androidx.constraintlayout.widget.i.f8824a4, 35);
            f8573k0.append(androidx.constraintlayout.widget.i.f8817Z3, 34);
            f8573k0.append(androidx.constraintlayout.widget.i.f8679C3, 4);
            f8573k0.append(androidx.constraintlayout.widget.i.f8673B3, 3);
            f8573k0.append(androidx.constraintlayout.widget.i.f8995z3, 1);
            f8573k0.append(androidx.constraintlayout.widget.i.f8859f4, 6);
            f8573k0.append(androidx.constraintlayout.widget.i.f8866g4, 7);
            f8573k0.append(androidx.constraintlayout.widget.i.f8721J3, 17);
            f8573k0.append(androidx.constraintlayout.widget.i.f8727K3, 18);
            f8573k0.append(androidx.constraintlayout.widget.i.f8733L3, 19);
            f8573k0.append(androidx.constraintlayout.widget.i.f8893k3, 26);
            f8573k0.append(androidx.constraintlayout.widget.i.f8799W3, 31);
            f8573k0.append(androidx.constraintlayout.widget.i.f8805X3, 32);
            f8573k0.append(androidx.constraintlayout.widget.i.f8715I3, 10);
            f8573k0.append(androidx.constraintlayout.widget.i.f8709H3, 9);
            f8573k0.append(androidx.constraintlayout.widget.i.f8887j4, 13);
            f8573k0.append(androidx.constraintlayout.widget.i.f8908m4, 16);
            f8573k0.append(androidx.constraintlayout.widget.i.f8894k4, 14);
            f8573k0.append(androidx.constraintlayout.widget.i.f8873h4, 11);
            f8573k0.append(androidx.constraintlayout.widget.i.f8901l4, 15);
            f8573k0.append(androidx.constraintlayout.widget.i.f8880i4, 12);
            f8573k0.append(androidx.constraintlayout.widget.i.f8845d4, 38);
            f8573k0.append(androidx.constraintlayout.widget.i.f8757P3, 37);
            f8573k0.append(androidx.constraintlayout.widget.i.f8751O3, 39);
            f8573k0.append(androidx.constraintlayout.widget.i.f8838c4, 40);
            f8573k0.append(androidx.constraintlayout.widget.i.f8745N3, 20);
            f8573k0.append(androidx.constraintlayout.widget.i.f8831b4, 36);
            f8573k0.append(androidx.constraintlayout.widget.i.f8703G3, 5);
            f8573k0.append(androidx.constraintlayout.widget.i.f8763Q3, 76);
            f8573k0.append(androidx.constraintlayout.widget.i.f8811Y3, 76);
            f8573k0.append(androidx.constraintlayout.widget.i.f8781T3, 76);
            f8573k0.append(androidx.constraintlayout.widget.i.f8667A3, 76);
            f8573k0.append(androidx.constraintlayout.widget.i.f8989y3, 76);
            f8573k0.append(androidx.constraintlayout.widget.i.f8914n3, 23);
            f8573k0.append(androidx.constraintlayout.widget.i.f8928p3, 27);
            f8573k0.append(androidx.constraintlayout.widget.i.f8942r3, 30);
            f8573k0.append(androidx.constraintlayout.widget.i.f8949s3, 8);
            f8573k0.append(androidx.constraintlayout.widget.i.f8921o3, 33);
            f8573k0.append(androidx.constraintlayout.widget.i.f8935q3, 2);
            f8573k0.append(androidx.constraintlayout.widget.i.f8900l3, 22);
            f8573k0.append(androidx.constraintlayout.widget.i.f8907m3, 21);
            f8573k0.append(androidx.constraintlayout.widget.i.f8685D3, 61);
            f8573k0.append(androidx.constraintlayout.widget.i.f8697F3, 62);
            f8573k0.append(androidx.constraintlayout.widget.i.f8691E3, 63);
            f8573k0.append(androidx.constraintlayout.widget.i.f8852e4, 69);
            f8573k0.append(androidx.constraintlayout.widget.i.f8739M3, 70);
            f8573k0.append(androidx.constraintlayout.widget.i.f8977w3, 71);
            f8573k0.append(androidx.constraintlayout.widget.i.f8963u3, 72);
            f8573k0.append(androidx.constraintlayout.widget.i.f8970v3, 73);
            f8573k0.append(androidx.constraintlayout.widget.i.f8983x3, 74);
            f8573k0.append(androidx.constraintlayout.widget.i.f8956t3, 75);
        }

        public void a(androidx.constraintlayout.widget.e.b bVar) {
            this.f8600a = bVar.f8600a;
            this.f8604c = bVar.f8604c;
            this.f8602b = bVar.f8602b;
            this.f8606d = bVar.f8606d;
            this.f8608e = bVar.f8608e;
            this.f8610f = bVar.f8610f;
            this.f8612g = bVar.f8612g;
            this.f8614h = bVar.f8614h;
            this.f8616i = bVar.f8616i;
            this.f8618j = bVar.f8618j;
            this.f8620k = bVar.f8620k;
            this.f8621l = bVar.f8621l;
            this.f8622m = bVar.f8622m;
            this.f8623n = bVar.f8623n;
            this.f8624o = bVar.f8624o;
            this.f8625p = bVar.f8625p;
            this.f8626q = bVar.f8626q;
            this.f8627r = bVar.f8627r;
            this.f8628s = bVar.f8628s;
            this.f8629t = bVar.f8629t;
            this.f8630u = bVar.f8630u;
            this.f8631v = bVar.f8631v;
            this.f8632w = bVar.f8632w;
            this.f8633x = bVar.f8633x;
            this.f8634y = bVar.f8634y;
            this.f8635z = bVar.f8635z;
            this.f8574A = bVar.f8574A;
            this.f8575B = bVar.f8575B;
            this.f8576C = bVar.f8576C;
            this.f8577D = bVar.f8577D;
            this.f8578E = bVar.f8578E;
            this.f8579F = bVar.f8579F;
            this.f8580G = bVar.f8580G;
            this.f8581H = bVar.f8581H;
            this.f8582I = bVar.f8582I;
            this.f8583J = bVar.f8583J;
            this.f8584K = bVar.f8584K;
            this.f8585L = bVar.f8585L;
            this.f8586M = bVar.f8586M;
            this.f8587N = bVar.f8587N;
            this.f8588O = bVar.f8588O;
            this.f8589P = bVar.f8589P;
            this.f8590Q = bVar.f8590Q;
            this.f8591R = bVar.f8591R;
            this.f8592S = bVar.f8592S;
            this.f8593T = bVar.f8593T;
            this.f8594U = bVar.f8594U;
            this.f8595V = bVar.f8595V;
            this.f8596W = bVar.f8596W;
            this.f8597X = bVar.f8597X;
            this.f8598Y = bVar.f8598Y;
            this.f8599Z = bVar.f8599Z;
            this.f8601a0 = bVar.f8601a0;
            this.f8603b0 = bVar.f8603b0;
            this.f8605c0 = bVar.f8605c0;
            this.f8607d0 = bVar.f8607d0;
            this.f8613g0 = bVar.f8613g0;
            int[] iArr = bVar.f8609e0;
            if (iArr != null) {
                this.f8609e0 = java.util.Arrays.copyOf(iArr, iArr.length);
            } else {
                this.f8609e0 = null;
            }
            this.f8611f0 = bVar.f8611f0;
            this.f8615h0 = bVar.f8615h0;
            this.f8617i0 = bVar.f8617i0;
            this.f8619j0 = bVar.f8619j0;
        }

        void b(android.content.Context context, android.util.AttributeSet attributeSet) {
            android.content.res.TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.i.f8886j3);
            this.f8602b = true;
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i9 = 0; i9 < indexCount; i9++) {
                int index = obtainStyledAttributes.getIndex(i9);
                int i10 = f8573k0.get(index);
                if (i10 == 80) {
                    this.f8615h0 = obtainStyledAttributes.getBoolean(index, this.f8615h0);
                } else if (i10 != 81) {
                    switch (i10) {
                        case 1:
                            this.f8625p = androidx.constraintlayout.widget.e.m(obtainStyledAttributes, index, this.f8625p);
                            break;
                        case 2:
                            this.f8580G = obtainStyledAttributes.getDimensionPixelSize(index, this.f8580G);
                            break;
                        case 3:
                            this.f8624o = androidx.constraintlayout.widget.e.m(obtainStyledAttributes, index, this.f8624o);
                            break;
                        case 4:
                            this.f8623n = androidx.constraintlayout.widget.e.m(obtainStyledAttributes, index, this.f8623n);
                            break;
                        case 5:
                            this.f8632w = obtainStyledAttributes.getString(index);
                            break;
                        case 6:
                            this.f8574A = obtainStyledAttributes.getDimensionPixelOffset(index, this.f8574A);
                            break;
                        case 7:
                            this.f8575B = obtainStyledAttributes.getDimensionPixelOffset(index, this.f8575B);
                            break;
                        case 8:
                            this.f8581H = obtainStyledAttributes.getDimensionPixelSize(index, this.f8581H);
                            break;
                        case 9:
                            this.f8629t = androidx.constraintlayout.widget.e.m(obtainStyledAttributes, index, this.f8629t);
                            break;
                        case 10:
                            this.f8628s = androidx.constraintlayout.widget.e.m(obtainStyledAttributes, index, this.f8628s);
                            break;
                        case 11:
                            this.f8586M = obtainStyledAttributes.getDimensionPixelSize(index, this.f8586M);
                            break;
                        case 12:
                            this.f8587N = obtainStyledAttributes.getDimensionPixelSize(index, this.f8587N);
                            break;
                        case 13:
                            this.f8583J = obtainStyledAttributes.getDimensionPixelSize(index, this.f8583J);
                            break;
                        case 14:
                            this.f8585L = obtainStyledAttributes.getDimensionPixelSize(index, this.f8585L);
                            break;
                        case 15:
                            this.f8588O = obtainStyledAttributes.getDimensionPixelSize(index, this.f8588O);
                            break;
                        case 16:
                            this.f8584K = obtainStyledAttributes.getDimensionPixelSize(index, this.f8584K);
                            break;
                        case 17:
                            this.f8608e = obtainStyledAttributes.getDimensionPixelOffset(index, this.f8608e);
                            break;
                        case 18:
                            this.f8610f = obtainStyledAttributes.getDimensionPixelOffset(index, this.f8610f);
                            break;
                        case 19:
                            this.f8612g = obtainStyledAttributes.getFloat(index, this.f8612g);
                            break;
                        case 20:
                            this.f8630u = obtainStyledAttributes.getFloat(index, this.f8630u);
                            break;
                        case 21:
                            this.f8606d = obtainStyledAttributes.getLayoutDimension(index, this.f8606d);
                            break;
                        case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MY_MIC_LEVEL /* 22 */:
                            this.f8604c = obtainStyledAttributes.getLayoutDimension(index, this.f8604c);
                            break;
                        case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MIC_CTR_ON /* 23 */:
                            this.f8577D = obtainStyledAttributes.getDimensionPixelSize(index, this.f8577D);
                            break;
                        case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MIC_CTR_OFF /* 24 */:
                            this.f8614h = androidx.constraintlayout.widget.e.m(obtainStyledAttributes, index, this.f8614h);
                            break;
                        case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SPEAKER_CTR_ON /* 25 */:
                            this.f8616i = androidx.constraintlayout.widget.e.m(obtainStyledAttributes, index, this.f8616i);
                            break;
                        case 26:
                            this.f8576C = obtainStyledAttributes.getInt(index, this.f8576C);
                            break;
                        case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LISTEN_OTHER_ON /* 27 */:
                            this.f8578E = obtainStyledAttributes.getDimensionPixelSize(index, this.f8578E);
                            break;
                        case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LISTEN_OTHER_OFF /* 28 */:
                            this.f8618j = androidx.constraintlayout.widget.e.m(obtainStyledAttributes, index, this.f8618j);
                            break;
                        case 29:
                            this.f8620k = androidx.constraintlayout.widget.e.m(obtainStyledAttributes, index, this.f8620k);
                            break;
                        case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LOCAL_MIC_OFF /* 30 */:
                            this.f8582I = obtainStyledAttributes.getDimensionPixelSize(index, this.f8582I);
                            break;
                        case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LOCAL_SPEAKER_ON /* 31 */:
                            this.f8626q = androidx.constraintlayout.widget.e.m(obtainStyledAttributes, index, this.f8626q);
                            break;
                        case 32:
                            this.f8627r = androidx.constraintlayout.widget.e.m(obtainStyledAttributes, index, this.f8627r);
                            break;
                        case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_START_OK /* 33 */:
                            this.f8579F = obtainStyledAttributes.getDimensionPixelSize(index, this.f8579F);
                            break;
                        case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_START_FAILED /* 34 */:
                            this.f8622m = androidx.constraintlayout.widget.e.m(obtainStyledAttributes, index, this.f8622m);
                            break;
                        case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_STOP_OK /* 35 */:
                            this.f8621l = androidx.constraintlayout.widget.e.m(obtainStyledAttributes, index, this.f8621l);
                            break;
                        case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_STOP_FAILED /* 36 */:
                            this.f8631v = obtainStyledAttributes.getFloat(index, this.f8631v);
                            break;
                        case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_REQUEST_OK /* 37 */:
                            this.f8590Q = obtainStyledAttributes.getFloat(index, this.f8590Q);
                            break;
                        case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_REQUEST_FAILED /* 38 */:
                            this.f8589P = obtainStyledAttributes.getFloat(index, this.f8589P);
                            break;
                        case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_REQUEST_WAIT /* 39 */:
                            this.f8591R = obtainStyledAttributes.getInt(index, this.f8591R);
                            break;
                        case 40:
                            this.f8592S = obtainStyledAttributes.getInt(index, this.f8592S);
                            break;
                        default:
                            switch (i10) {
                                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_STOP_FAILED /* 54 */:
                                    this.f8593T = obtainStyledAttributes.getInt(index, this.f8593T);
                                    break;
                                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_CAN_TALK /* 55 */:
                                    this.f8594U = obtainStyledAttributes.getInt(index, this.f8594U);
                                    break;
                                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_CANNOT_TALK /* 56 */:
                                    this.f8595V = obtainStyledAttributes.getDimensionPixelSize(index, this.f8595V);
                                    break;
                                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_NOTIFY_CALL /* 57 */:
                                    this.f8596W = obtainStyledAttributes.getDimensionPixelSize(index, this.f8596W);
                                    break;
                                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_NOTIFY_ANSWER /* 58 */:
                                    this.f8597X = obtainStyledAttributes.getDimensionPixelSize(index, this.f8597X);
                                    break;
                                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_NOTIFY_CANCEL /* 59 */:
                                    this.f8598Y = obtainStyledAttributes.getDimensionPixelSize(index, this.f8598Y);
                                    break;
                                default:
                                    switch (i10) {
                                        case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MESSAGE_NOTIFY /* 61 */:
                                            this.f8633x = androidx.constraintlayout.widget.e.m(obtainStyledAttributes, index, this.f8633x);
                                            break;
                                        case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SET_WHITE_USER_LIST_OK /* 62 */:
                                            this.f8634y = obtainStyledAttributes.getDimensionPixelSize(index, this.f8634y);
                                            break;
                                        case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SET_WHITE_USER_LIST_FAILED /* 63 */:
                                            this.f8635z = obtainStyledAttributes.getFloat(index, this.f8635z);
                                            break;
                                        default:
                                            switch (i10) {
                                                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SPEAK_RECORD_OFF /* 69 */:
                                                    this.f8599Z = obtainStyledAttributes.getFloat(index, 1.0f);
                                                    break;
                                                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SPEAK_RECORD_RESET /* 70 */:
                                                    this.f8601a0 = obtainStyledAttributes.getFloat(index, 1.0f);
                                                    break;
                                                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EFFECT_PLAY_COMPLETE /* 71 */:
                                                    android.util.Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                                                    break;
                                                case 72:
                                                    this.f8603b0 = obtainStyledAttributes.getInt(index, this.f8603b0);
                                                    break;
                                                case 73:
                                                    this.f8605c0 = obtainStyledAttributes.getDimensionPixelSize(index, this.f8605c0);
                                                    break;
                                                case 74:
                                                    this.f8611f0 = obtainStyledAttributes.getString(index);
                                                    break;
                                                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SWITCH_OUTPUT /* 75 */:
                                                    this.f8619j0 = obtainStyledAttributes.getBoolean(index, this.f8619j0);
                                                    break;
                                                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_CHECK_DEVICE_MUTE_RESULT /* 76 */:
                                                    android.util.Log.w("ConstraintSet", "unused attribute 0x" + java.lang.Integer.toHexString(index) + "   " + f8573k0.get(index));
                                                    break;
                                                case 77:
                                                    this.f8613g0 = obtainStyledAttributes.getString(index);
                                                    break;
                                                default:
                                                    android.util.Log.w("ConstraintSet", "Unknown attribute 0x" + java.lang.Integer.toHexString(index) + "   " + f8573k0.get(index));
                                                    break;
                                            }
                                    }
                            }
                    }
                } else {
                    this.f8617i0 = obtainStyledAttributes.getBoolean(index, this.f8617i0);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    public static class c {

        /* renamed from: h, reason: collision with root package name */
        private static android.util.SparseIntArray f8636h;

        /* renamed from: a, reason: collision with root package name */
        public boolean f8637a = false;

        /* renamed from: b, reason: collision with root package name */
        public int f8638b = -1;

        /* renamed from: c, reason: collision with root package name */
        public java.lang.String f8639c = null;

        /* renamed from: d, reason: collision with root package name */
        public int f8640d = -1;

        /* renamed from: e, reason: collision with root package name */
        public int f8641e = 0;

        /* renamed from: f, reason: collision with root package name */
        public float f8642f = Float.NaN;

        /* renamed from: g, reason: collision with root package name */
        public float f8643g = Float.NaN;

        static {
            android.util.SparseIntArray sparseIntArray = new android.util.SparseIntArray();
            f8636h = sparseIntArray;
            sparseIntArray.append(androidx.constraintlayout.widget.i.f8984x4, 1);
            f8636h.append(androidx.constraintlayout.widget.i.f8996z4, 2);
            f8636h.append(androidx.constraintlayout.widget.i.f8668A4, 3);
            f8636h.append(androidx.constraintlayout.widget.i.f8978w4, 4);
            f8636h.append(androidx.constraintlayout.widget.i.f8971v4, 5);
            f8636h.append(androidx.constraintlayout.widget.i.f8990y4, 6);
        }

        public void a(androidx.constraintlayout.widget.e.c cVar) {
            this.f8637a = cVar.f8637a;
            this.f8638b = cVar.f8638b;
            this.f8639c = cVar.f8639c;
            this.f8640d = cVar.f8640d;
            this.f8641e = cVar.f8641e;
            this.f8643g = cVar.f8643g;
            this.f8642f = cVar.f8642f;
        }

        void b(android.content.Context context, android.util.AttributeSet attributeSet) {
            android.content.res.TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.i.f8964u4);
            this.f8637a = true;
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i9 = 0; i9 < indexCount; i9++) {
                int index = obtainStyledAttributes.getIndex(i9);
                switch (f8636h.get(index)) {
                    case 1:
                        this.f8643g = obtainStyledAttributes.getFloat(index, this.f8643g);
                        break;
                    case 2:
                        this.f8640d = obtainStyledAttributes.getInt(index, this.f8640d);
                        break;
                    case 3:
                        if (obtainStyledAttributes.peekValue(index).type == 3) {
                            this.f8639c = obtainStyledAttributes.getString(index);
                            break;
                        } else {
                            this.f8639c = D.a.f528c[obtainStyledAttributes.getInteger(index, 0)];
                            break;
                        }
                    case 4:
                        this.f8641e = obtainStyledAttributes.getInt(index, 0);
                        break;
                    case 5:
                        this.f8638b = androidx.constraintlayout.widget.e.m(obtainStyledAttributes, index, this.f8638b);
                        break;
                    case 6:
                        this.f8642f = obtainStyledAttributes.getFloat(index, this.f8642f);
                        break;
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    public static class d {

        /* renamed from: a, reason: collision with root package name */
        public boolean f8644a = false;

        /* renamed from: b, reason: collision with root package name */
        public int f8645b = 0;

        /* renamed from: c, reason: collision with root package name */
        public int f8646c = 0;

        /* renamed from: d, reason: collision with root package name */
        public float f8647d = 1.0f;

        /* renamed from: e, reason: collision with root package name */
        public float f8648e = Float.NaN;

        public void a(androidx.constraintlayout.widget.e.d dVar) {
            this.f8644a = dVar.f8644a;
            this.f8645b = dVar.f8645b;
            this.f8647d = dVar.f8647d;
            this.f8648e = dVar.f8648e;
            this.f8646c = dVar.f8646c;
        }

        void b(android.content.Context context, android.util.AttributeSet attributeSet) {
            android.content.res.TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.i.f8722J4);
            this.f8644a = true;
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i9 = 0; i9 < indexCount; i9++) {
                int index = obtainStyledAttributes.getIndex(i9);
                if (index == androidx.constraintlayout.widget.i.f8734L4) {
                    this.f8647d = obtainStyledAttributes.getFloat(index, this.f8647d);
                } else if (index == androidx.constraintlayout.widget.i.f8728K4) {
                    this.f8645b = obtainStyledAttributes.getInt(index, this.f8645b);
                    this.f8645b = androidx.constraintlayout.widget.e.f8562d[this.f8645b];
                } else if (index == androidx.constraintlayout.widget.i.f8746N4) {
                    this.f8646c = obtainStyledAttributes.getInt(index, this.f8646c);
                } else if (index == androidx.constraintlayout.widget.i.f8740M4) {
                    this.f8648e = obtainStyledAttributes.getFloat(index, this.f8648e);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: androidx.constraintlayout.widget.e$e, reason: collision with other inner class name */
    public static class C0155e {

        /* renamed from: n, reason: collision with root package name */
        private static android.util.SparseIntArray f8649n;

        /* renamed from: a, reason: collision with root package name */
        public boolean f8650a = false;

        /* renamed from: b, reason: collision with root package name */
        public float f8651b = 0.0f;

        /* renamed from: c, reason: collision with root package name */
        public float f8652c = 0.0f;

        /* renamed from: d, reason: collision with root package name */
        public float f8653d = 0.0f;

        /* renamed from: e, reason: collision with root package name */
        public float f8654e = 1.0f;

        /* renamed from: f, reason: collision with root package name */
        public float f8655f = 1.0f;

        /* renamed from: g, reason: collision with root package name */
        public float f8656g = Float.NaN;

        /* renamed from: h, reason: collision with root package name */
        public float f8657h = Float.NaN;

        /* renamed from: i, reason: collision with root package name */
        public float f8658i = 0.0f;

        /* renamed from: j, reason: collision with root package name */
        public float f8659j = 0.0f;

        /* renamed from: k, reason: collision with root package name */
        public float f8660k = 0.0f;

        /* renamed from: l, reason: collision with root package name */
        public boolean f8661l = false;

        /* renamed from: m, reason: collision with root package name */
        public float f8662m = 0.0f;

        static {
            android.util.SparseIntArray sparseIntArray = new android.util.SparseIntArray();
            f8649n = sparseIntArray;
            sparseIntArray.append(androidx.constraintlayout.widget.i.f8874h5, 1);
            f8649n.append(androidx.constraintlayout.widget.i.f8881i5, 2);
            f8649n.append(androidx.constraintlayout.widget.i.f8888j5, 3);
            f8649n.append(androidx.constraintlayout.widget.i.f8860f5, 4);
            f8649n.append(androidx.constraintlayout.widget.i.f8867g5, 5);
            f8649n.append(androidx.constraintlayout.widget.i.f8832b5, 6);
            f8649n.append(androidx.constraintlayout.widget.i.f8839c5, 7);
            f8649n.append(androidx.constraintlayout.widget.i.f8846d5, 8);
            f8649n.append(androidx.constraintlayout.widget.i.f8853e5, 9);
            f8649n.append(androidx.constraintlayout.widget.i.f8895k5, 10);
            f8649n.append(androidx.constraintlayout.widget.i.f8902l5, 11);
        }

        public void a(androidx.constraintlayout.widget.e.C0155e c0155e) {
            this.f8650a = c0155e.f8650a;
            this.f8651b = c0155e.f8651b;
            this.f8652c = c0155e.f8652c;
            this.f8653d = c0155e.f8653d;
            this.f8654e = c0155e.f8654e;
            this.f8655f = c0155e.f8655f;
            this.f8656g = c0155e.f8656g;
            this.f8657h = c0155e.f8657h;
            this.f8658i = c0155e.f8658i;
            this.f8659j = c0155e.f8659j;
            this.f8660k = c0155e.f8660k;
            this.f8661l = c0155e.f8661l;
            this.f8662m = c0155e.f8662m;
        }

        void b(android.content.Context context, android.util.AttributeSet attributeSet) {
            android.content.res.TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.i.f8825a5);
            this.f8650a = true;
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i9 = 0; i9 < indexCount; i9++) {
                int index = obtainStyledAttributes.getIndex(i9);
                switch (f8649n.get(index)) {
                    case 1:
                        this.f8651b = obtainStyledAttributes.getFloat(index, this.f8651b);
                        break;
                    case 2:
                        this.f8652c = obtainStyledAttributes.getFloat(index, this.f8652c);
                        break;
                    case 3:
                        this.f8653d = obtainStyledAttributes.getFloat(index, this.f8653d);
                        break;
                    case 4:
                        this.f8654e = obtainStyledAttributes.getFloat(index, this.f8654e);
                        break;
                    case 5:
                        this.f8655f = obtainStyledAttributes.getFloat(index, this.f8655f);
                        break;
                    case 6:
                        this.f8656g = obtainStyledAttributes.getDimension(index, this.f8656g);
                        break;
                    case 7:
                        this.f8657h = obtainStyledAttributes.getDimension(index, this.f8657h);
                        break;
                    case 8:
                        this.f8658i = obtainStyledAttributes.getDimension(index, this.f8658i);
                        break;
                    case 9:
                        this.f8659j = obtainStyledAttributes.getDimension(index, this.f8659j);
                        break;
                    case 10:
                        this.f8660k = obtainStyledAttributes.getDimension(index, this.f8660k);
                        break;
                    case 11:
                        this.f8661l = true;
                        this.f8662m = obtainStyledAttributes.getDimension(index, this.f8662m);
                        break;
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    static {
        android.util.SparseIntArray sparseIntArray = new android.util.SparseIntArray();
        f8563e = sparseIntArray;
        sparseIntArray.append(androidx.constraintlayout.widget.i.f8960u0, 25);
        f8563e.append(androidx.constraintlayout.widget.i.f8967v0, 26);
        f8563e.append(androidx.constraintlayout.widget.i.f8980x0, 29);
        f8563e.append(androidx.constraintlayout.widget.i.f8986y0, 30);
        f8563e.append(androidx.constraintlayout.widget.i.f8688E0, 36);
        f8563e.append(androidx.constraintlayout.widget.i.f8682D0, 35);
        f8563e.append(androidx.constraintlayout.widget.i.f8834c0, 4);
        f8563e.append(androidx.constraintlayout.widget.i.f8827b0, 3);
        f8563e.append(androidx.constraintlayout.widget.i.f8813Z, 1);
        f8563e.append(androidx.constraintlayout.widget.i.f8736M0, 6);
        f8563e.append(androidx.constraintlayout.widget.i.f8742N0, 7);
        f8563e.append(androidx.constraintlayout.widget.i.f8883j0, 17);
        f8563e.append(androidx.constraintlayout.widget.i.f8890k0, 18);
        f8563e.append(androidx.constraintlayout.widget.i.f8897l0, 19);
        f8563e.append(androidx.constraintlayout.widget.i.f8945s, 27);
        f8563e.append(androidx.constraintlayout.widget.i.f8992z0, 32);
        f8563e.append(androidx.constraintlayout.widget.i.f8664A0, 33);
        f8563e.append(androidx.constraintlayout.widget.i.f8876i0, 10);
        f8563e.append(androidx.constraintlayout.widget.i.f8869h0, 9);
        f8563e.append(androidx.constraintlayout.widget.i.f8760Q0, 13);
        f8563e.append(androidx.constraintlayout.widget.i.f8778T0, 16);
        f8563e.append(androidx.constraintlayout.widget.i.f8766R0, 14);
        f8563e.append(androidx.constraintlayout.widget.i.f8748O0, 11);
        f8563e.append(androidx.constraintlayout.widget.i.f8772S0, 15);
        f8563e.append(androidx.constraintlayout.widget.i.f8754P0, 12);
        f8563e.append(androidx.constraintlayout.widget.i.f8706H0, 40);
        f8563e.append(androidx.constraintlayout.widget.i.f8946s0, 39);
        f8563e.append(androidx.constraintlayout.widget.i.f8939r0, 41);
        f8563e.append(androidx.constraintlayout.widget.i.f8700G0, 42);
        f8563e.append(androidx.constraintlayout.widget.i.f8932q0, 20);
        f8563e.append(androidx.constraintlayout.widget.i.f8694F0, 37);
        f8563e.append(androidx.constraintlayout.widget.i.f8862g0, 5);
        f8563e.append(androidx.constraintlayout.widget.i.f8953t0, 82);
        f8563e.append(androidx.constraintlayout.widget.i.f8676C0, 82);
        f8563e.append(androidx.constraintlayout.widget.i.f8974w0, 82);
        f8563e.append(androidx.constraintlayout.widget.i.f8820a0, 82);
        f8563e.append(androidx.constraintlayout.widget.i.f8807Y, 82);
        f8563e.append(androidx.constraintlayout.widget.i.f8979x, 24);
        f8563e.append(androidx.constraintlayout.widget.i.f8991z, 28);
        f8563e.append(androidx.constraintlayout.widget.i.f8729L, 31);
        f8563e.append(androidx.constraintlayout.widget.i.f8735M, 8);
        f8563e.append(androidx.constraintlayout.widget.i.f8985y, 34);
        f8563e.append(androidx.constraintlayout.widget.i.f8663A, 2);
        f8563e.append(androidx.constraintlayout.widget.i.f8966v, 23);
        f8563e.append(androidx.constraintlayout.widget.i.f8973w, 21);
        f8563e.append(androidx.constraintlayout.widget.i.f8959u, 22);
        f8563e.append(androidx.constraintlayout.widget.i.f8669B, 43);
        f8563e.append(androidx.constraintlayout.widget.i.f8747O, 44);
        f8563e.append(androidx.constraintlayout.widget.i.f8717J, 45);
        f8563e.append(androidx.constraintlayout.widget.i.f8723K, 46);
        f8563e.append(androidx.constraintlayout.widget.i.f8711I, 60);
        f8563e.append(androidx.constraintlayout.widget.i.f8699G, 47);
        f8563e.append(androidx.constraintlayout.widget.i.f8705H, 48);
        f8563e.append(androidx.constraintlayout.widget.i.f8675C, 49);
        f8563e.append(androidx.constraintlayout.widget.i.f8681D, 50);
        f8563e.append(androidx.constraintlayout.widget.i.f8687E, 51);
        f8563e.append(androidx.constraintlayout.widget.i.f8693F, 52);
        f8563e.append(androidx.constraintlayout.widget.i.f8741N, 53);
        f8563e.append(androidx.constraintlayout.widget.i.f8712I0, 54);
        f8563e.append(androidx.constraintlayout.widget.i.f8904m0, 55);
        f8563e.append(androidx.constraintlayout.widget.i.f8718J0, 56);
        f8563e.append(androidx.constraintlayout.widget.i.f8911n0, 57);
        f8563e.append(androidx.constraintlayout.widget.i.f8724K0, 58);
        f8563e.append(androidx.constraintlayout.widget.i.f8918o0, 59);
        f8563e.append(androidx.constraintlayout.widget.i.f8841d0, 61);
        f8563e.append(androidx.constraintlayout.widget.i.f8855f0, 62);
        f8563e.append(androidx.constraintlayout.widget.i.f8848e0, 63);
        f8563e.append(androidx.constraintlayout.widget.i.f8753P, 64);
        f8563e.append(androidx.constraintlayout.widget.i.f8802X0, 65);
        f8563e.append(androidx.constraintlayout.widget.i.f8789V, 66);
        f8563e.append(androidx.constraintlayout.widget.i.f8808Y0, 67);
        f8563e.append(androidx.constraintlayout.widget.i.f8790V0, 79);
        f8563e.append(androidx.constraintlayout.widget.i.f8952t, 38);
        f8563e.append(androidx.constraintlayout.widget.i.f8784U0, 68);
        f8563e.append(androidx.constraintlayout.widget.i.f8730L0, 69);
        f8563e.append(androidx.constraintlayout.widget.i.f8925p0, 70);
        f8563e.append(androidx.constraintlayout.widget.i.f8777T, 71);
        f8563e.append(androidx.constraintlayout.widget.i.f8765R, 72);
        f8563e.append(androidx.constraintlayout.widget.i.f8771S, 73);
        f8563e.append(androidx.constraintlayout.widget.i.f8783U, 74);
        f8563e.append(androidx.constraintlayout.widget.i.f8759Q, 75);
        f8563e.append(androidx.constraintlayout.widget.i.f8796W0, 76);
        f8563e.append(androidx.constraintlayout.widget.i.f8670B0, 77);
        f8563e.append(androidx.constraintlayout.widget.i.f8814Z0, 78);
        f8563e.append(androidx.constraintlayout.widget.i.f8801X, 80);
        f8563e.append(androidx.constraintlayout.widget.i.f8795W, 81);
    }

    private int[] h(android.view.View view, java.lang.String str) {
        int i9;
        java.lang.Object f9;
        java.lang.String[] split = str.split(",");
        android.content.Context context = view.getContext();
        int[] iArr = new int[split.length];
        int i10 = 0;
        int i11 = 0;
        while (i10 < split.length) {
            java.lang.String trim = split[i10].trim();
            try {
                i9 = androidx.constraintlayout.widget.h.class.getField(trim).getInt(null);
            } catch (java.lang.Exception unused) {
                i9 = 0;
            }
            if (i9 == 0) {
                i9 = context.getResources().getIdentifier(trim, "id", context.getPackageName());
            }
            if (i9 == 0 && view.isInEditMode() && (view.getParent() instanceof androidx.constraintlayout.widget.ConstraintLayout) && (f9 = ((androidx.constraintlayout.widget.ConstraintLayout) view.getParent()).f(0, trim)) != null && (f9 instanceof java.lang.Integer)) {
                i9 = ((java.lang.Integer) f9).intValue();
            }
            iArr[i11] = i9;
            i10++;
            i11++;
        }
        return i11 != split.length ? java.util.Arrays.copyOf(iArr, i11) : iArr;
    }

    private androidx.constraintlayout.widget.e.a i(android.content.Context context, android.util.AttributeSet attributeSet) {
        androidx.constraintlayout.widget.e.a aVar = new androidx.constraintlayout.widget.e.a();
        android.content.res.TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.i.f8938r);
        n(context, aVar, obtainStyledAttributes);
        obtainStyledAttributes.recycle();
        return aVar;
    }

    private androidx.constraintlayout.widget.e.a j(int i9) {
        if (!this.f8566c.containsKey(java.lang.Integer.valueOf(i9))) {
            this.f8566c.put(java.lang.Integer.valueOf(i9), new androidx.constraintlayout.widget.e.a());
        }
        return (androidx.constraintlayout.widget.e.a) this.f8566c.get(java.lang.Integer.valueOf(i9));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int m(android.content.res.TypedArray typedArray, int i9, int i10) {
        int resourceId = typedArray.getResourceId(i9, i10);
        return resourceId == -1 ? typedArray.getInt(i9, -1) : resourceId;
    }

    private void n(android.content.Context context, androidx.constraintlayout.widget.e.a aVar, android.content.res.TypedArray typedArray) {
        int indexCount = typedArray.getIndexCount();
        for (int i9 = 0; i9 < indexCount; i9++) {
            int index = typedArray.getIndex(i9);
            if (index != androidx.constraintlayout.widget.i.f8952t && androidx.constraintlayout.widget.i.f8729L != index && androidx.constraintlayout.widget.i.f8735M != index) {
                aVar.f8569c.f8637a = true;
                aVar.f8570d.f8602b = true;
                aVar.f8568b.f8644a = true;
                aVar.f8571e.f8650a = true;
            }
            switch (f8563e.get(index)) {
                case 1:
                    androidx.constraintlayout.widget.e.b bVar = aVar.f8570d;
                    bVar.f8625p = m(typedArray, index, bVar.f8625p);
                    break;
                case 2:
                    androidx.constraintlayout.widget.e.b bVar2 = aVar.f8570d;
                    bVar2.f8580G = typedArray.getDimensionPixelSize(index, bVar2.f8580G);
                    break;
                case 3:
                    androidx.constraintlayout.widget.e.b bVar3 = aVar.f8570d;
                    bVar3.f8624o = m(typedArray, index, bVar3.f8624o);
                    break;
                case 4:
                    androidx.constraintlayout.widget.e.b bVar4 = aVar.f8570d;
                    bVar4.f8623n = m(typedArray, index, bVar4.f8623n);
                    break;
                case 5:
                    aVar.f8570d.f8632w = typedArray.getString(index);
                    break;
                case 6:
                    androidx.constraintlayout.widget.e.b bVar5 = aVar.f8570d;
                    bVar5.f8574A = typedArray.getDimensionPixelOffset(index, bVar5.f8574A);
                    break;
                case 7:
                    androidx.constraintlayout.widget.e.b bVar6 = aVar.f8570d;
                    bVar6.f8575B = typedArray.getDimensionPixelOffset(index, bVar6.f8575B);
                    break;
                case 8:
                    androidx.constraintlayout.widget.e.b bVar7 = aVar.f8570d;
                    bVar7.f8581H = typedArray.getDimensionPixelSize(index, bVar7.f8581H);
                    break;
                case 9:
                    androidx.constraintlayout.widget.e.b bVar8 = aVar.f8570d;
                    bVar8.f8629t = m(typedArray, index, bVar8.f8629t);
                    break;
                case 10:
                    androidx.constraintlayout.widget.e.b bVar9 = aVar.f8570d;
                    bVar9.f8628s = m(typedArray, index, bVar9.f8628s);
                    break;
                case 11:
                    androidx.constraintlayout.widget.e.b bVar10 = aVar.f8570d;
                    bVar10.f8586M = typedArray.getDimensionPixelSize(index, bVar10.f8586M);
                    break;
                case 12:
                    androidx.constraintlayout.widget.e.b bVar11 = aVar.f8570d;
                    bVar11.f8587N = typedArray.getDimensionPixelSize(index, bVar11.f8587N);
                    break;
                case 13:
                    androidx.constraintlayout.widget.e.b bVar12 = aVar.f8570d;
                    bVar12.f8583J = typedArray.getDimensionPixelSize(index, bVar12.f8583J);
                    break;
                case 14:
                    androidx.constraintlayout.widget.e.b bVar13 = aVar.f8570d;
                    bVar13.f8585L = typedArray.getDimensionPixelSize(index, bVar13.f8585L);
                    break;
                case 15:
                    androidx.constraintlayout.widget.e.b bVar14 = aVar.f8570d;
                    bVar14.f8588O = typedArray.getDimensionPixelSize(index, bVar14.f8588O);
                    break;
                case 16:
                    androidx.constraintlayout.widget.e.b bVar15 = aVar.f8570d;
                    bVar15.f8584K = typedArray.getDimensionPixelSize(index, bVar15.f8584K);
                    break;
                case 17:
                    androidx.constraintlayout.widget.e.b bVar16 = aVar.f8570d;
                    bVar16.f8608e = typedArray.getDimensionPixelOffset(index, bVar16.f8608e);
                    break;
                case 18:
                    androidx.constraintlayout.widget.e.b bVar17 = aVar.f8570d;
                    bVar17.f8610f = typedArray.getDimensionPixelOffset(index, bVar17.f8610f);
                    break;
                case 19:
                    androidx.constraintlayout.widget.e.b bVar18 = aVar.f8570d;
                    bVar18.f8612g = typedArray.getFloat(index, bVar18.f8612g);
                    break;
                case 20:
                    androidx.constraintlayout.widget.e.b bVar19 = aVar.f8570d;
                    bVar19.f8630u = typedArray.getFloat(index, bVar19.f8630u);
                    break;
                case 21:
                    androidx.constraintlayout.widget.e.b bVar20 = aVar.f8570d;
                    bVar20.f8606d = typedArray.getLayoutDimension(index, bVar20.f8606d);
                    break;
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MY_MIC_LEVEL /* 22 */:
                    androidx.constraintlayout.widget.e.d dVar = aVar.f8568b;
                    dVar.f8645b = typedArray.getInt(index, dVar.f8645b);
                    androidx.constraintlayout.widget.e.d dVar2 = aVar.f8568b;
                    dVar2.f8645b = f8562d[dVar2.f8645b];
                    break;
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MIC_CTR_ON /* 23 */:
                    androidx.constraintlayout.widget.e.b bVar21 = aVar.f8570d;
                    bVar21.f8604c = typedArray.getLayoutDimension(index, bVar21.f8604c);
                    break;
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MIC_CTR_OFF /* 24 */:
                    androidx.constraintlayout.widget.e.b bVar22 = aVar.f8570d;
                    bVar22.f8577D = typedArray.getDimensionPixelSize(index, bVar22.f8577D);
                    break;
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SPEAKER_CTR_ON /* 25 */:
                    androidx.constraintlayout.widget.e.b bVar23 = aVar.f8570d;
                    bVar23.f8614h = m(typedArray, index, bVar23.f8614h);
                    break;
                case 26:
                    androidx.constraintlayout.widget.e.b bVar24 = aVar.f8570d;
                    bVar24.f8616i = m(typedArray, index, bVar24.f8616i);
                    break;
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LISTEN_OTHER_ON /* 27 */:
                    androidx.constraintlayout.widget.e.b bVar25 = aVar.f8570d;
                    bVar25.f8576C = typedArray.getInt(index, bVar25.f8576C);
                    break;
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LISTEN_OTHER_OFF /* 28 */:
                    androidx.constraintlayout.widget.e.b bVar26 = aVar.f8570d;
                    bVar26.f8578E = typedArray.getDimensionPixelSize(index, bVar26.f8578E);
                    break;
                case 29:
                    androidx.constraintlayout.widget.e.b bVar27 = aVar.f8570d;
                    bVar27.f8618j = m(typedArray, index, bVar27.f8618j);
                    break;
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LOCAL_MIC_OFF /* 30 */:
                    androidx.constraintlayout.widget.e.b bVar28 = aVar.f8570d;
                    bVar28.f8620k = m(typedArray, index, bVar28.f8620k);
                    break;
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LOCAL_SPEAKER_ON /* 31 */:
                    androidx.constraintlayout.widget.e.b bVar29 = aVar.f8570d;
                    bVar29.f8582I = typedArray.getDimensionPixelSize(index, bVar29.f8582I);
                    break;
                case 32:
                    androidx.constraintlayout.widget.e.b bVar30 = aVar.f8570d;
                    bVar30.f8626q = m(typedArray, index, bVar30.f8626q);
                    break;
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_START_OK /* 33 */:
                    androidx.constraintlayout.widget.e.b bVar31 = aVar.f8570d;
                    bVar31.f8627r = m(typedArray, index, bVar31.f8627r);
                    break;
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_START_FAILED /* 34 */:
                    androidx.constraintlayout.widget.e.b bVar32 = aVar.f8570d;
                    bVar32.f8579F = typedArray.getDimensionPixelSize(index, bVar32.f8579F);
                    break;
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_STOP_OK /* 35 */:
                    androidx.constraintlayout.widget.e.b bVar33 = aVar.f8570d;
                    bVar33.f8622m = m(typedArray, index, bVar33.f8622m);
                    break;
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_STOP_FAILED /* 36 */:
                    androidx.constraintlayout.widget.e.b bVar34 = aVar.f8570d;
                    bVar34.f8621l = m(typedArray, index, bVar34.f8621l);
                    break;
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_REQUEST_OK /* 37 */:
                    androidx.constraintlayout.widget.e.b bVar35 = aVar.f8570d;
                    bVar35.f8631v = typedArray.getFloat(index, bVar35.f8631v);
                    break;
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_REQUEST_FAILED /* 38 */:
                    aVar.f8567a = typedArray.getResourceId(index, aVar.f8567a);
                    break;
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_REQUEST_WAIT /* 39 */:
                    androidx.constraintlayout.widget.e.b bVar36 = aVar.f8570d;
                    bVar36.f8590Q = typedArray.getFloat(index, bVar36.f8590Q);
                    break;
                case 40:
                    androidx.constraintlayout.widget.e.b bVar37 = aVar.f8570d;
                    bVar37.f8589P = typedArray.getFloat(index, bVar37.f8589P);
                    break;
                case 41:
                    androidx.constraintlayout.widget.e.b bVar38 = aVar.f8570d;
                    bVar38.f8591R = typedArray.getInt(index, bVar38.f8591R);
                    break;
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_ENDMIC /* 42 */:
                    androidx.constraintlayout.widget.e.b bVar39 = aVar.f8570d;
                    bVar39.f8592S = typedArray.getInt(index, bVar39.f8592S);
                    break;
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_NOTIFY_START /* 43 */:
                    androidx.constraintlayout.widget.e.d dVar3 = aVar.f8568b;
                    dVar3.f8647d = typedArray.getFloat(index, dVar3.f8647d);
                    break;
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_NOTIFY_STOP /* 44 */:
                    androidx.constraintlayout.widget.e.C0155e c0155e = aVar.f8571e;
                    c0155e.f8661l = true;
                    c0155e.f8662m = typedArray.getDimension(index, c0155e.f8662m);
                    break;
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_NOTIFY_HASMIC /* 45 */:
                    androidx.constraintlayout.widget.e.C0155e c0155e2 = aVar.f8571e;
                    c0155e2.f8652c = typedArray.getFloat(index, c0155e2.f8652c);
                    break;
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_NOTIFY_NOMIC /* 46 */:
                    androidx.constraintlayout.widget.e.C0155e c0155e3 = aVar.f8571e;
                    c0155e3.f8653d = typedArray.getFloat(index, c0155e3.f8653d);
                    break;
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_SETOPT_OK /* 47 */:
                    androidx.constraintlayout.widget.e.C0155e c0155e4 = aVar.f8571e;
                    c0155e4.f8654e = typedArray.getFloat(index, c0155e4.f8654e);
                    break;
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_SETOPT_FAILED /* 48 */:
                    androidx.constraintlayout.widget.e.C0155e c0155e5 = aVar.f8571e;
                    c0155e5.f8655f = typedArray.getFloat(index, c0155e5.f8655f);
                    break;
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_REQUEST_OK /* 49 */:
                    androidx.constraintlayout.widget.e.C0155e c0155e6 = aVar.f8571e;
                    c0155e6.f8656g = typedArray.getDimension(index, c0155e6.f8656g);
                    break;
                case 50:
                    androidx.constraintlayout.widget.e.C0155e c0155e7 = aVar.f8571e;
                    c0155e7.f8657h = typedArray.getDimension(index, c0155e7.f8657h);
                    break;
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_RESPONSE_OK /* 51 */:
                    androidx.constraintlayout.widget.e.C0155e c0155e8 = aVar.f8571e;
                    c0155e8.f8658i = typedArray.getDimension(index, c0155e8.f8658i);
                    break;
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_RESPONSE_FAILED /* 52 */:
                    androidx.constraintlayout.widget.e.C0155e c0155e9 = aVar.f8571e;
                    c0155e9.f8659j = typedArray.getDimension(index, c0155e9.f8659j);
                    break;
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_STOP_OK /* 53 */:
                    androidx.constraintlayout.widget.e.C0155e c0155e10 = aVar.f8571e;
                    c0155e10.f8660k = typedArray.getDimension(index, c0155e10.f8660k);
                    break;
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_STOP_FAILED /* 54 */:
                    androidx.constraintlayout.widget.e.b bVar40 = aVar.f8570d;
                    bVar40.f8593T = typedArray.getInt(index, bVar40.f8593T);
                    break;
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_CAN_TALK /* 55 */:
                    androidx.constraintlayout.widget.e.b bVar41 = aVar.f8570d;
                    bVar41.f8594U = typedArray.getInt(index, bVar41.f8594U);
                    break;
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_CANNOT_TALK /* 56 */:
                    androidx.constraintlayout.widget.e.b bVar42 = aVar.f8570d;
                    bVar42.f8595V = typedArray.getDimensionPixelSize(index, bVar42.f8595V);
                    break;
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_NOTIFY_CALL /* 57 */:
                    androidx.constraintlayout.widget.e.b bVar43 = aVar.f8570d;
                    bVar43.f8596W = typedArray.getDimensionPixelSize(index, bVar43.f8596W);
                    break;
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_NOTIFY_ANSWER /* 58 */:
                    androidx.constraintlayout.widget.e.b bVar44 = aVar.f8570d;
                    bVar44.f8597X = typedArray.getDimensionPixelSize(index, bVar44.f8597X);
                    break;
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_NOTIFY_CANCEL /* 59 */:
                    androidx.constraintlayout.widget.e.b bVar45 = aVar.f8570d;
                    bVar45.f8598Y = typedArray.getDimensionPixelSize(index, bVar45.f8598Y);
                    break;
                case 60:
                    androidx.constraintlayout.widget.e.C0155e c0155e11 = aVar.f8571e;
                    c0155e11.f8651b = typedArray.getFloat(index, c0155e11.f8651b);
                    break;
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MESSAGE_NOTIFY /* 61 */:
                    androidx.constraintlayout.widget.e.b bVar46 = aVar.f8570d;
                    bVar46.f8633x = m(typedArray, index, bVar46.f8633x);
                    break;
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SET_WHITE_USER_LIST_OK /* 62 */:
                    androidx.constraintlayout.widget.e.b bVar47 = aVar.f8570d;
                    bVar47.f8634y = typedArray.getDimensionPixelSize(index, bVar47.f8634y);
                    break;
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SET_WHITE_USER_LIST_FAILED /* 63 */:
                    androidx.constraintlayout.widget.e.b bVar48 = aVar.f8570d;
                    bVar48.f8635z = typedArray.getFloat(index, bVar48.f8635z);
                    break;
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_KICK_RESULT /* 64 */:
                    androidx.constraintlayout.widget.e.c cVar = aVar.f8569c;
                    cVar.f8638b = m(typedArray, index, cVar.f8638b);
                    break;
                case 65:
                    if (typedArray.peekValue(index).type == 3) {
                        aVar.f8569c.f8639c = typedArray.getString(index);
                        break;
                    } else {
                        aVar.f8569c.f8639c = D.a.f528c[typedArray.getInteger(index, 0)];
                        break;
                    }
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_FAREND_VOICE_LEVEL /* 66 */:
                    aVar.f8569c.f8641e = typedArray.getInt(index, 0);
                    break;
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_OTHERS_BE_KICKED /* 67 */:
                    androidx.constraintlayout.widget.e.c cVar2 = aVar.f8569c;
                    cVar2.f8643g = typedArray.getFloat(index, cVar2.f8643g);
                    break;
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SPEAK_RECORD_ON /* 68 */:
                    androidx.constraintlayout.widget.e.d dVar4 = aVar.f8568b;
                    dVar4.f8648e = typedArray.getFloat(index, dVar4.f8648e);
                    break;
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SPEAK_RECORD_OFF /* 69 */:
                    aVar.f8570d.f8599Z = typedArray.getFloat(index, 1.0f);
                    break;
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SPEAK_RECORD_RESET /* 70 */:
                    aVar.f8570d.f8601a0 = typedArray.getFloat(index, 1.0f);
                    break;
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EFFECT_PLAY_COMPLETE /* 71 */:
                    android.util.Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                    break;
                case 72:
                    androidx.constraintlayout.widget.e.b bVar49 = aVar.f8570d;
                    bVar49.f8603b0 = typedArray.getInt(index, bVar49.f8603b0);
                    break;
                case 73:
                    androidx.constraintlayout.widget.e.b bVar50 = aVar.f8570d;
                    bVar50.f8605c0 = typedArray.getDimensionPixelSize(index, bVar50.f8605c0);
                    break;
                case 74:
                    aVar.f8570d.f8611f0 = typedArray.getString(index);
                    break;
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SWITCH_OUTPUT /* 75 */:
                    androidx.constraintlayout.widget.e.b bVar51 = aVar.f8570d;
                    bVar51.f8619j0 = typedArray.getBoolean(index, bVar51.f8619j0);
                    break;
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_CHECK_DEVICE_MUTE_RESULT /* 76 */:
                    androidx.constraintlayout.widget.e.c cVar3 = aVar.f8569c;
                    cVar3.f8640d = typedArray.getInt(index, cVar3.f8640d);
                    break;
                case 77:
                    aVar.f8570d.f8613g0 = typedArray.getString(index);
                    break;
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_REPORT_AUDIO /* 78 */:
                    androidx.constraintlayout.widget.e.d dVar5 = aVar.f8568b;
                    dVar5.f8646c = typedArray.getInt(index, dVar5.f8646c);
                    break;
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SEND_REPORT_REQ_ACK /* 79 */:
                    androidx.constraintlayout.widget.e.c cVar4 = aVar.f8569c;
                    cVar4.f8642f = typedArray.getFloat(index, cVar4.f8642f);
                    break;
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_REPORT_AUDIO_SERVER_NOTIFY /* 80 */:
                    androidx.constraintlayout.widget.e.b bVar52 = aVar.f8570d;
                    bVar52.f8615h0 = typedArray.getBoolean(index, bVar52.f8615h0);
                    break;
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_REPORT_AUDIO_MASK_NOTIFY /* 81 */:
                    androidx.constraintlayout.widget.e.b bVar53 = aVar.f8570d;
                    bVar53.f8617i0 = typedArray.getBoolean(index, bVar53.f8617i0);
                    break;
                case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_REPORT_USER_AUDIO_FAILED /* 82 */:
                    android.util.Log.w("ConstraintSet", "unused attribute 0x" + java.lang.Integer.toHexString(index) + "   " + f8563e.get(index));
                    break;
                default:
                    android.util.Log.w("ConstraintSet", "Unknown attribute 0x" + java.lang.Integer.toHexString(index) + "   " + f8563e.get(index));
                    break;
            }
        }
    }

    public void c(androidx.constraintlayout.widget.ConstraintLayout constraintLayout) {
        d(constraintLayout, true);
        constraintLayout.setConstraintSet(null);
        constraintLayout.requestLayout();
    }

    void d(androidx.constraintlayout.widget.ConstraintLayout constraintLayout, boolean z9) {
        int childCount = constraintLayout.getChildCount();
        java.util.HashSet hashSet = new java.util.HashSet(this.f8566c.keySet());
        for (int i9 = 0; i9 < childCount; i9++) {
            android.view.View childAt = constraintLayout.getChildAt(i9);
            int id = childAt.getId();
            if (!this.f8566c.containsKey(java.lang.Integer.valueOf(id))) {
                android.util.Log.w("ConstraintSet", "id unknown " + E.a.a(childAt));
            } else {
                if (this.f8565b && id == -1) {
                    throw new java.lang.RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (id != -1) {
                    if (this.f8566c.containsKey(java.lang.Integer.valueOf(id))) {
                        hashSet.remove(java.lang.Integer.valueOf(id));
                        androidx.constraintlayout.widget.e.a aVar = (androidx.constraintlayout.widget.e.a) this.f8566c.get(java.lang.Integer.valueOf(id));
                        if (childAt instanceof androidx.constraintlayout.widget.a) {
                            aVar.f8570d.f8607d0 = 1;
                        }
                        int i10 = aVar.f8570d.f8607d0;
                        if (i10 != -1 && i10 == 1) {
                            androidx.constraintlayout.widget.a aVar2 = (androidx.constraintlayout.widget.a) childAt;
                            aVar2.setId(id);
                            aVar2.setType(aVar.f8570d.f8603b0);
                            aVar2.setMargin(aVar.f8570d.f8605c0);
                            aVar2.setAllowsGoneWidget(aVar.f8570d.f8619j0);
                            androidx.constraintlayout.widget.e.b bVar = aVar.f8570d;
                            int[] iArr = bVar.f8609e0;
                            if (iArr != null) {
                                aVar2.setReferencedIds(iArr);
                            } else {
                                java.lang.String str = bVar.f8611f0;
                                if (str != null) {
                                    bVar.f8609e0 = h(aVar2, str);
                                    aVar2.setReferencedIds(aVar.f8570d.f8609e0);
                                }
                            }
                        }
                        androidx.constraintlayout.widget.ConstraintLayout.b bVar2 = (androidx.constraintlayout.widget.ConstraintLayout.b) childAt.getLayoutParams();
                        bVar2.a();
                        aVar.b(bVar2);
                        if (z9) {
                            androidx.constraintlayout.widget.b.c(childAt, aVar.f8572f);
                        }
                        childAt.setLayoutParams(bVar2);
                        androidx.constraintlayout.widget.e.d dVar = aVar.f8568b;
                        if (dVar.f8646c == 0) {
                            childAt.setVisibility(dVar.f8645b);
                        }
                        childAt.setAlpha(aVar.f8568b.f8647d);
                        childAt.setRotation(aVar.f8571e.f8651b);
                        childAt.setRotationX(aVar.f8571e.f8652c);
                        childAt.setRotationY(aVar.f8571e.f8653d);
                        childAt.setScaleX(aVar.f8571e.f8654e);
                        childAt.setScaleY(aVar.f8571e.f8655f);
                        if (!java.lang.Float.isNaN(aVar.f8571e.f8656g)) {
                            childAt.setPivotX(aVar.f8571e.f8656g);
                        }
                        if (!java.lang.Float.isNaN(aVar.f8571e.f8657h)) {
                            childAt.setPivotY(aVar.f8571e.f8657h);
                        }
                        childAt.setTranslationX(aVar.f8571e.f8658i);
                        childAt.setTranslationY(aVar.f8571e.f8659j);
                        childAt.setTranslationZ(aVar.f8571e.f8660k);
                        androidx.constraintlayout.widget.e.C0155e c0155e = aVar.f8571e;
                        if (c0155e.f8661l) {
                            childAt.setElevation(c0155e.f8662m);
                        }
                    } else {
                        android.util.Log.v("ConstraintSet", "WARNING NO CONSTRAINTS for view " + id);
                    }
                }
            }
        }
        java.util.Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            java.lang.Integer num = (java.lang.Integer) it.next();
            androidx.constraintlayout.widget.e.a aVar3 = (androidx.constraintlayout.widget.e.a) this.f8566c.get(num);
            int i11 = aVar3.f8570d.f8607d0;
            if (i11 != -1 && i11 == 1) {
                androidx.constraintlayout.widget.a aVar4 = new androidx.constraintlayout.widget.a(constraintLayout.getContext());
                aVar4.setId(num.intValue());
                androidx.constraintlayout.widget.e.b bVar3 = aVar3.f8570d;
                int[] iArr2 = bVar3.f8609e0;
                if (iArr2 != null) {
                    aVar4.setReferencedIds(iArr2);
                } else {
                    java.lang.String str2 = bVar3.f8611f0;
                    if (str2 != null) {
                        bVar3.f8609e0 = h(aVar4, str2);
                        aVar4.setReferencedIds(aVar3.f8570d.f8609e0);
                    }
                }
                aVar4.setType(aVar3.f8570d.f8603b0);
                aVar4.setMargin(aVar3.f8570d.f8605c0);
                androidx.constraintlayout.widget.ConstraintLayout.b generateDefaultLayoutParams = constraintLayout.generateDefaultLayoutParams();
                aVar4.m();
                aVar3.b(generateDefaultLayoutParams);
                constraintLayout.addView(aVar4, generateDefaultLayoutParams);
            }
            if (aVar3.f8570d.f8600a) {
                android.view.View gVar = new androidx.constraintlayout.widget.g(constraintLayout.getContext());
                gVar.setId(num.intValue());
                androidx.constraintlayout.widget.ConstraintLayout.b generateDefaultLayoutParams2 = constraintLayout.generateDefaultLayoutParams();
                aVar3.b(generateDefaultLayoutParams2);
                constraintLayout.addView(gVar, generateDefaultLayoutParams2);
            }
        }
    }

    public void e(android.content.Context context, int i9) {
        f((androidx.constraintlayout.widget.ConstraintLayout) android.view.LayoutInflater.from(context).inflate(i9, (android.view.ViewGroup) null));
    }

    public void f(androidx.constraintlayout.widget.ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        this.f8566c.clear();
        for (int i9 = 0; i9 < childCount; i9++) {
            android.view.View childAt = constraintLayout.getChildAt(i9);
            androidx.constraintlayout.widget.ConstraintLayout.b bVar = (androidx.constraintlayout.widget.ConstraintLayout.b) childAt.getLayoutParams();
            int id = childAt.getId();
            if (this.f8565b && id == -1) {
                throw new java.lang.RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.f8566c.containsKey(java.lang.Integer.valueOf(id))) {
                this.f8566c.put(java.lang.Integer.valueOf(id), new androidx.constraintlayout.widget.e.a());
            }
            androidx.constraintlayout.widget.e.a aVar = (androidx.constraintlayout.widget.e.a) this.f8566c.get(java.lang.Integer.valueOf(id));
            aVar.f8572f = androidx.constraintlayout.widget.b.a(this.f8564a, childAt);
            aVar.d(id, bVar);
            aVar.f8568b.f8645b = childAt.getVisibility();
            aVar.f8568b.f8647d = childAt.getAlpha();
            aVar.f8571e.f8651b = childAt.getRotation();
            aVar.f8571e.f8652c = childAt.getRotationX();
            aVar.f8571e.f8653d = childAt.getRotationY();
            aVar.f8571e.f8654e = childAt.getScaleX();
            aVar.f8571e.f8655f = childAt.getScaleY();
            float pivotX = childAt.getPivotX();
            float pivotY = childAt.getPivotY();
            if (pivotX != 0.0d || pivotY != 0.0d) {
                androidx.constraintlayout.widget.e.C0155e c0155e = aVar.f8571e;
                c0155e.f8656g = pivotX;
                c0155e.f8657h = pivotY;
            }
            aVar.f8571e.f8658i = childAt.getTranslationX();
            aVar.f8571e.f8659j = childAt.getTranslationY();
            aVar.f8571e.f8660k = childAt.getTranslationZ();
            androidx.constraintlayout.widget.e.C0155e c0155e2 = aVar.f8571e;
            if (c0155e2.f8661l) {
                c0155e2.f8662m = childAt.getElevation();
            }
            if (childAt instanceof androidx.constraintlayout.widget.a) {
                androidx.constraintlayout.widget.a aVar2 = (androidx.constraintlayout.widget.a) childAt;
                aVar.f8570d.f8619j0 = aVar2.n();
                aVar.f8570d.f8609e0 = aVar2.getReferencedIds();
                aVar.f8570d.f8603b0 = aVar2.getType();
                aVar.f8570d.f8605c0 = aVar2.getMargin();
            }
        }
    }

    public void g(int i9, int i10, int i11, float f9) {
        androidx.constraintlayout.widget.e.b bVar = j(i9).f8570d;
        bVar.f8633x = i10;
        bVar.f8634y = i11;
        bVar.f8635z = f9;
    }

    public void k(android.content.Context context, int i9) {
        android.content.res.XmlResourceParser xml = context.getResources().getXml(i9);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    java.lang.String name = xml.getName();
                    androidx.constraintlayout.widget.e.a i10 = i(context, android.util.Xml.asAttributeSet(xml));
                    if (name.equalsIgnoreCase("Guideline")) {
                        i10.f8570d.f8600a = true;
                    }
                    this.f8566c.put(java.lang.Integer.valueOf(i10.f8567a), i10);
                }
            }
        } catch (java.io.IOException e9) {
            e9.printStackTrace();
        } catch (org.xmlpull.v1.XmlPullParserException e10) {
            e10.printStackTrace();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:65:0x017e, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void l(android.content.Context r9, org.xmlpull.v1.XmlPullParser r10) {
        /*
            Method dump skipped, instructions count: 450
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.e.l(android.content.Context, org.xmlpull.v1.XmlPullParser):void");
    }
}
