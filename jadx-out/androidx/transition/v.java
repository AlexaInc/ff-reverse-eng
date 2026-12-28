package androidx.transition;

/* loaded from: /home/user/ff_apk/classes.dex */
public class v extends androidx.transition.AbstractC0880k {

    /* renamed from: r1, reason: collision with root package name */
    int f11425r1;

    /* renamed from: p1, reason: collision with root package name */
    java.util.ArrayList f11423p1 = new java.util.ArrayList();

    /* renamed from: q1, reason: collision with root package name */
    private boolean f11424q1 = true;

    /* renamed from: s1, reason: collision with root package name */
    boolean f11426s1 = false;

    /* renamed from: t1, reason: collision with root package name */
    private int f11427t1 = 0;

    class a extends androidx.transition.s {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.transition.AbstractC0880k f11428a;

        a(androidx.transition.AbstractC0880k abstractC0880k) {
            this.f11428a = abstractC0880k;
        }

        @Override // androidx.transition.AbstractC0880k.f
        public void d(androidx.transition.AbstractC0880k abstractC0880k) {
            this.f11428a.f0();
            abstractC0880k.b0(this);
        }
    }

    static class b extends androidx.transition.s {

        /* renamed from: a, reason: collision with root package name */
        androidx.transition.v f11430a;

        b(androidx.transition.v vVar) {
            this.f11430a = vVar;
        }

        @Override // androidx.transition.s, androidx.transition.AbstractC0880k.f
        public void a(androidx.transition.AbstractC0880k abstractC0880k) {
            androidx.transition.v vVar = this.f11430a;
            if (vVar.f11426s1) {
                return;
            }
            vVar.m0();
            this.f11430a.f11426s1 = true;
        }

        @Override // androidx.transition.AbstractC0880k.f
        public void d(androidx.transition.AbstractC0880k abstractC0880k) {
            androidx.transition.v vVar = this.f11430a;
            int i9 = vVar.f11425r1 - 1;
            vVar.f11425r1 = i9;
            if (i9 == 0) {
                vVar.f11426s1 = false;
                vVar.v();
            }
            abstractC0880k.b0(this);
        }
    }

    private void A0() {
        androidx.transition.v.b bVar = new androidx.transition.v.b(this);
        java.util.ArrayList arrayList = this.f11423p1;
        int size = arrayList.size();
        int i9 = 0;
        while (i9 < size) {
            java.lang.Object obj = arrayList.get(i9);
            i9++;
            ((androidx.transition.AbstractC0880k) obj).a(bVar);
        }
        this.f11425r1 = this.f11423p1.size();
    }

    private void r0(androidx.transition.AbstractC0880k abstractC0880k) {
        this.f11423p1.add(abstractC0880k);
        abstractC0880k.f11371Y = this;
    }

    @Override // androidx.transition.AbstractC0880k
    public void Z(android.view.View view) {
        super.Z(view);
        int size = this.f11423p1.size();
        for (int i9 = 0; i9 < size; i9++) {
            ((androidx.transition.AbstractC0880k) this.f11423p1.get(i9)).Z(view);
        }
    }

    @Override // androidx.transition.AbstractC0880k
    protected void cancel() {
        super.cancel();
        int size = this.f11423p1.size();
        for (int i9 = 0; i9 < size; i9++) {
            ((androidx.transition.AbstractC0880k) this.f11423p1.get(i9)).cancel();
        }
    }

    @Override // androidx.transition.AbstractC0880k
    public void d0(android.view.View view) {
        super.d0(view);
        int size = this.f11423p1.size();
        for (int i9 = 0; i9 < size; i9++) {
            ((androidx.transition.AbstractC0880k) this.f11423p1.get(i9)).d0(view);
        }
    }

    @Override // androidx.transition.AbstractC0880k
    protected void f0() {
        if (this.f11423p1.isEmpty()) {
            m0();
            v();
            return;
        }
        A0();
        int i9 = 0;
        if (this.f11424q1) {
            java.util.ArrayList arrayList = this.f11423p1;
            int size = arrayList.size();
            while (i9 < size) {
                java.lang.Object obj = arrayList.get(i9);
                i9++;
                ((androidx.transition.AbstractC0880k) obj).f0();
            }
            return;
        }
        for (int i10 = 1; i10 < this.f11423p1.size(); i10++) {
            ((androidx.transition.AbstractC0880k) this.f11423p1.get(i10 - 1)).a(new androidx.transition.v.a((androidx.transition.AbstractC0880k) this.f11423p1.get(i10)));
        }
        androidx.transition.AbstractC0880k abstractC0880k = (androidx.transition.AbstractC0880k) this.f11423p1.get(0);
        if (abstractC0880k != null) {
            abstractC0880k.f0();
        }
    }

    @Override // androidx.transition.AbstractC0880k
    public void g(androidx.transition.x xVar) {
        if (Q(xVar.f11433b)) {
            java.util.ArrayList arrayList = this.f11423p1;
            int size = arrayList.size();
            int i9 = 0;
            while (i9 < size) {
                java.lang.Object obj = arrayList.get(i9);
                i9++;
                androidx.transition.AbstractC0880k abstractC0880k = (androidx.transition.AbstractC0880k) obj;
                if (abstractC0880k.Q(xVar.f11433b)) {
                    abstractC0880k.g(xVar);
                    xVar.f11434c.add(abstractC0880k);
                }
            }
        }
    }

    @Override // androidx.transition.AbstractC0880k
    public void h0(androidx.transition.AbstractC0880k.e eVar) {
        super.h0(eVar);
        this.f11427t1 |= 8;
        int size = this.f11423p1.size();
        for (int i9 = 0; i9 < size; i9++) {
            ((androidx.transition.AbstractC0880k) this.f11423p1.get(i9)).h0(eVar);
        }
    }

    @Override // androidx.transition.AbstractC0880k
    void j(androidx.transition.x xVar) {
        super.j(xVar);
        int size = this.f11423p1.size();
        for (int i9 = 0; i9 < size; i9++) {
            ((androidx.transition.AbstractC0880k) this.f11423p1.get(i9)).j(xVar);
        }
    }

    @Override // androidx.transition.AbstractC0880k
    public void j0(androidx.transition.AbstractC0876g abstractC0876g) {
        super.j0(abstractC0876g);
        this.f11427t1 |= 4;
        if (this.f11423p1 != null) {
            for (int i9 = 0; i9 < this.f11423p1.size(); i9++) {
                ((androidx.transition.AbstractC0880k) this.f11423p1.get(i9)).j0(abstractC0876g);
            }
        }
    }

    @Override // androidx.transition.AbstractC0880k
    public void k(androidx.transition.x xVar) {
        if (Q(xVar.f11433b)) {
            java.util.ArrayList arrayList = this.f11423p1;
            int size = arrayList.size();
            int i9 = 0;
            while (i9 < size) {
                java.lang.Object obj = arrayList.get(i9);
                i9++;
                androidx.transition.AbstractC0880k abstractC0880k = (androidx.transition.AbstractC0880k) obj;
                if (abstractC0880k.Q(xVar.f11433b)) {
                    abstractC0880k.k(xVar);
                    xVar.f11434c.add(abstractC0880k);
                }
            }
        }
    }

    @Override // androidx.transition.AbstractC0880k
    public void k0(androidx.transition.u uVar) {
        super.k0(uVar);
        this.f11427t1 |= 2;
        int size = this.f11423p1.size();
        for (int i9 = 0; i9 < size; i9++) {
            ((androidx.transition.AbstractC0880k) this.f11423p1.get(i9)).k0(uVar);
        }
    }

    @Override // androidx.transition.AbstractC0880k
    java.lang.String n0(java.lang.String str) {
        java.lang.String n02 = super.n0(str);
        for (int i9 = 0; i9 < this.f11423p1.size(); i9++) {
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            sb.append(n02);
            sb.append("\n");
            sb.append(((androidx.transition.AbstractC0880k) this.f11423p1.get(i9)).n0(str + "  "));
            n02 = sb.toString();
        }
        return n02;
    }

    @Override // androidx.transition.AbstractC0880k
    /* renamed from: o0, reason: merged with bridge method [inline-methods] */
    public androidx.transition.v a(androidx.transition.AbstractC0880k.f fVar) {
        return (androidx.transition.v) super.a(fVar);
    }

    @Override // androidx.transition.AbstractC0880k
    /* renamed from: p0, reason: merged with bridge method [inline-methods] */
    public androidx.transition.v b(android.view.View view) {
        for (int i9 = 0; i9 < this.f11423p1.size(); i9++) {
            ((androidx.transition.AbstractC0880k) this.f11423p1.get(i9)).b(view);
        }
        return (androidx.transition.v) super.b(view);
    }

    public androidx.transition.v q0(androidx.transition.AbstractC0880k abstractC0880k) {
        r0(abstractC0880k);
        long j9 = this.f11379c;
        if (j9 >= 0) {
            abstractC0880k.g0(j9);
        }
        if ((this.f11427t1 & 1) != 0) {
            abstractC0880k.i0(y());
        }
        if ((this.f11427t1 & 2) != 0) {
            F();
            abstractC0880k.k0(null);
        }
        if ((this.f11427t1 & 4) != 0) {
            abstractC0880k.j0(D());
        }
        if ((this.f11427t1 & 8) != 0) {
            abstractC0880k.h0(x());
        }
        return this;
    }

    @Override // androidx.transition.AbstractC0880k
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public androidx.transition.AbstractC0880k clone() {
        androidx.transition.v vVar = (androidx.transition.v) super.clone();
        vVar.f11423p1 = new java.util.ArrayList();
        int size = this.f11423p1.size();
        for (int i9 = 0; i9 < size; i9++) {
            vVar.r0(((androidx.transition.AbstractC0880k) this.f11423p1.get(i9)).clone());
        }
        return vVar;
    }

    public androidx.transition.AbstractC0880k s0(int i9) {
        if (i9 < 0 || i9 >= this.f11423p1.size()) {
            return null;
        }
        return (androidx.transition.AbstractC0880k) this.f11423p1.get(i9);
    }

    public int t0() {
        return this.f11423p1.size();
    }

    @Override // androidx.transition.AbstractC0880k
    void u(android.view.ViewGroup viewGroup, androidx.transition.y yVar, androidx.transition.y yVar2, java.util.ArrayList arrayList, java.util.ArrayList arrayList2) {
        long I9 = I();
        int size = this.f11423p1.size();
        for (int i9 = 0; i9 < size; i9++) {
            androidx.transition.AbstractC0880k abstractC0880k = (androidx.transition.AbstractC0880k) this.f11423p1.get(i9);
            if (I9 > 0 && (this.f11424q1 || i9 == 0)) {
                long I10 = abstractC0880k.I();
                if (I10 > 0) {
                    abstractC0880k.l0(I10 + I9);
                } else {
                    abstractC0880k.l0(I9);
                }
            }
            abstractC0880k.u(viewGroup, yVar, yVar2, arrayList, arrayList2);
        }
    }

    @Override // androidx.transition.AbstractC0880k
    /* renamed from: u0, reason: merged with bridge method [inline-methods] */
    public androidx.transition.v b0(androidx.transition.AbstractC0880k.f fVar) {
        return (androidx.transition.v) super.b0(fVar);
    }

    @Override // androidx.transition.AbstractC0880k
    /* renamed from: v0, reason: merged with bridge method [inline-methods] */
    public androidx.transition.v c0(android.view.View view) {
        for (int i9 = 0; i9 < this.f11423p1.size(); i9++) {
            ((androidx.transition.AbstractC0880k) this.f11423p1.get(i9)).c0(view);
        }
        return (androidx.transition.v) super.c0(view);
    }

    @Override // androidx.transition.AbstractC0880k
    /* renamed from: w0, reason: merged with bridge method [inline-methods] */
    public androidx.transition.v g0(long j9) {
        java.util.ArrayList arrayList;
        super.g0(j9);
        if (this.f11379c >= 0 && (arrayList = this.f11423p1) != null) {
            int size = arrayList.size();
            for (int i9 = 0; i9 < size; i9++) {
                ((androidx.transition.AbstractC0880k) this.f11423p1.get(i9)).g0(j9);
            }
        }
        return this;
    }

    @Override // androidx.transition.AbstractC0880k
    /* renamed from: x0, reason: merged with bridge method [inline-methods] */
    public androidx.transition.v i0(android.animation.TimeInterpolator timeInterpolator) {
        this.f11427t1 |= 1;
        java.util.ArrayList arrayList = this.f11423p1;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i9 = 0; i9 < size; i9++) {
                ((androidx.transition.AbstractC0880k) this.f11423p1.get(i9)).i0(timeInterpolator);
            }
        }
        return (androidx.transition.v) super.i0(timeInterpolator);
    }

    public androidx.transition.v y0(int i9) {
        if (i9 == 0) {
            this.f11424q1 = true;
            return this;
        }
        if (i9 == 1) {
            this.f11424q1 = false;
            return this;
        }
        throw new android.util.AndroidRuntimeException("Invalid parameter for TransitionSet ordering: " + i9);
    }

    @Override // androidx.transition.AbstractC0880k
    /* renamed from: z0, reason: merged with bridge method [inline-methods] */
    public androidx.transition.v l0(long j9) {
        return (androidx.transition.v) super.l0(j9);
    }
}
