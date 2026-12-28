package com.google.android.material.carousel;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.carousel.CarouselLayoutManager;
import com.google.android.material.carousel.f;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import w4.AbstractC2445c;
import w4.j;
import x4.AbstractC2500a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class CarouselLayoutManager extends RecyclerView.o implements RecyclerView.x.b, com.google.android.material.carousel.b {

    /* renamed from: A, reason: collision with root package name */
    private int f17153A;

    /* renamed from: B, reason: collision with root package name */
    private Map f17154B;

    /* renamed from: C, reason: collision with root package name */
    private com.google.android.material.carousel.c f17155C;

    /* renamed from: D, reason: collision with root package name */
    private final View.OnLayoutChangeListener f17156D;

    /* renamed from: E, reason: collision with root package name */
    private int f17157E;

    /* renamed from: F, reason: collision with root package name */
    private int f17158F;

    /* renamed from: G, reason: collision with root package name */
    private int f17159G;

    /* renamed from: s, reason: collision with root package name */
    int f17160s;

    /* renamed from: t, reason: collision with root package name */
    int f17161t;

    /* renamed from: u, reason: collision with root package name */
    int f17162u;

    /* renamed from: v, reason: collision with root package name */
    private boolean f17163v;

    /* renamed from: w, reason: collision with root package name */
    private final c f17164w;

    /* renamed from: x, reason: collision with root package name */
    private com.google.android.material.carousel.d f17165x;

    /* renamed from: y, reason: collision with root package name */
    private g f17166y;

    /* renamed from: z, reason: collision with root package name */
    private f f17167z;

    class a extends androidx.recyclerview.widget.g {
        a(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.x
        public PointF a(int i5) {
            return CarouselLayoutManager.this.c(i5);
        }

        @Override // androidx.recyclerview.widget.g
        public int t(View view, int i5) {
            if (CarouselLayoutManager.this.f17166y == null || !CarouselLayoutManager.this.f()) {
                return 0;
            }
            CarouselLayoutManager carouselLayoutManager = CarouselLayoutManager.this;
            return carouselLayoutManager.g2(carouselLayoutManager.l0(view));
        }

        @Override // androidx.recyclerview.widget.g
        public int u(View view, int i5) {
            if (CarouselLayoutManager.this.f17166y == null || CarouselLayoutManager.this.f()) {
                return 0;
            }
            CarouselLayoutManager carouselLayoutManager = CarouselLayoutManager.this;
            return carouselLayoutManager.g2(carouselLayoutManager.l0(view));
        }
    }

    private static final class b {

        /* renamed from: a, reason: collision with root package name */
        final View f17169a;

        /* renamed from: b, reason: collision with root package name */
        final float f17170b;

        /* renamed from: c, reason: collision with root package name */
        final float f17171c;

        /* renamed from: d, reason: collision with root package name */
        final d f17172d;

        b(View view, float f5, float f6, d dVar) {
            this.f17169a = view;
            this.f17170b = f5;
            this.f17171c = f6;
            this.f17172d = dVar;
        }
    }

    private static class c extends RecyclerView.n {

        /* renamed from: a, reason: collision with root package name */
        private final Paint f17173a;

        /* renamed from: b, reason: collision with root package name */
        private List f17174b;

        c() {
            Paint paint = new Paint();
            this.f17173a = paint;
            this.f17174b = DesugarCollections.unmodifiableList(new ArrayList());
            paint.setStrokeWidth(5.0f);
            paint.setColor(-65281);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.n
        public void i(Canvas canvas, RecyclerView recyclerView, RecyclerView.y yVar) {
            super.i(canvas, recyclerView, yVar);
            this.f17173a.setStrokeWidth(recyclerView.getResources().getDimension(AbstractC2445c.f23378n));
            for (f.c cVar : this.f17174b) {
                this.f17173a.setColor(M.a.c(-65281, -16776961, cVar.f17205c));
                if (((CarouselLayoutManager) recyclerView.getLayoutManager()).f()) {
                    canvas.drawLine(cVar.f17204b, ((CarouselLayoutManager) recyclerView.getLayoutManager()).A2(), cVar.f17204b, ((CarouselLayoutManager) recyclerView.getLayoutManager()).v2(), this.f17173a);
                } else {
                    canvas.drawLine(((CarouselLayoutManager) recyclerView.getLayoutManager()).x2(), cVar.f17204b, ((CarouselLayoutManager) recyclerView.getLayoutManager()).y2(), cVar.f17204b, this.f17173a);
                }
            }
        }

        void j(List list) {
            this.f17174b = DesugarCollections.unmodifiableList(list);
        }
    }

    private static class d {

        /* renamed from: a, reason: collision with root package name */
        final f.c f17175a;

        /* renamed from: b, reason: collision with root package name */
        final f.c f17176b;

        d(f.c cVar, f.c cVar2) {
            V.g.a(cVar.f17203a <= cVar2.f17203a);
            this.f17175a = cVar;
            this.f17176b = cVar2;
        }
    }

    public CarouselLayoutManager() {
        this(new h());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int A2() {
        return this.f17155C.j();
    }

    private int B2() {
        if (R() || !this.f17165x.f()) {
            return 0;
        }
        return u2() == 1 ? h0() : j0();
    }

    private int C2(int i5, f fVar) {
        return F2() ? (int) (((n2() - fVar.h().f17203a) - (i5 * fVar.f())) - (fVar.f() / 2.0f)) : (int) (((i5 * fVar.f()) - fVar.a().f17203a) + (fVar.f() / 2.0f));
    }

    private int D2(int i5, f fVar) {
        int i6 = Integer.MAX_VALUE;
        for (f.c cVar : fVar.e()) {
            float f5 = (i5 * fVar.f()) + (fVar.f() / 2.0f);
            int n22 = (F2() ? (int) ((n2() - cVar.f17203a) - f5) : (int) (f5 - cVar.f17203a)) - this.f17160s;
            if (Math.abs(i6) > Math.abs(n22)) {
                i6 = n22;
            }
        }
        return i6;
    }

    private static d E2(List list, float f5, boolean z5) {
        float f6 = Float.MAX_VALUE;
        float f7 = Float.MAX_VALUE;
        float f8 = Float.MAX_VALUE;
        float f9 = -3.4028235E38f;
        int i5 = -1;
        int i6 = -1;
        int i7 = -1;
        int i8 = -1;
        for (int i9 = 0; i9 < list.size(); i9++) {
            f.c cVar = (f.c) list.get(i9);
            float f10 = z5 ? cVar.f17204b : cVar.f17203a;
            float abs = Math.abs(f10 - f5);
            if (f10 <= f5 && abs <= f6) {
                i5 = i9;
                f6 = abs;
            }
            if (f10 > f5 && abs <= f7) {
                i7 = i9;
                f7 = abs;
            }
            if (f10 <= f8) {
                i6 = i9;
                f8 = f10;
            }
            if (f10 > f9) {
                i8 = i9;
                f9 = f10;
            }
        }
        if (i5 == -1) {
            i5 = i6;
        }
        if (i7 == -1) {
            i7 = i8;
        }
        return new d((f.c) list.get(i5), (f.c) list.get(i7));
    }

    private boolean G2(float f5, d dVar) {
        float Z12 = Z1(f5, s2(f5, dVar) / 2.0f);
        return F2() ? Z12 < 0.0f : Z12 > ((float) n2());
    }

    private boolean H2(float f5, d dVar) {
        float Y12 = Y1(f5, s2(f5, dVar) / 2.0f);
        return F2() ? Y12 > ((float) n2()) : Y12 < 0.0f;
    }

    private void I2() {
        if (this.f17163v && Log.isLoggable("CarouselLayoutManager", 3)) {
            Log.d("CarouselLayoutManager", "internal representation of views on the screen");
            for (int i5 = 0; i5 < O(); i5++) {
                View N5 = N(i5);
                Log.d("CarouselLayoutManager", "item position " + l0(N5) + ", center:" + o2(N5) + ", child index:" + i5);
            }
            Log.d("CarouselLayoutManager", "==============");
        }
    }

    private b J2(RecyclerView.u uVar, float f5, int i5) {
        View o5 = uVar.o(i5);
        E0(o5, 0, 0);
        float Y12 = Y1(f5, this.f17167z.f() / 2.0f);
        d E22 = E2(this.f17167z.g(), Y12, false);
        return new b(o5, Y12, d2(o5, Y12, E22), E22);
    }

    private float K2(View view, float f5, float f6, Rect rect) {
        float Y12 = Y1(f5, f6);
        d E22 = E2(this.f17167z.g(), Y12, false);
        float d22 = d2(view, Y12, E22);
        super.U(view, rect);
        U2(view, Y12, E22);
        this.f17155C.l(view, rect, f6, d22);
        return d22;
    }

    private void L2(RecyclerView.u uVar) {
        View o5 = uVar.o(0);
        E0(o5, 0, 0);
        f g5 = this.f17165x.g(this, o5);
        if (F2()) {
            g5 = f.n(g5, n2());
        }
        this.f17166y = g.f(this, g5, p2(), r2(), B2());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M2() {
        this.f17166y = null;
        x1();
    }

    private void N2(RecyclerView.u uVar) {
        while (O() > 0) {
            View N5 = N(0);
            float o22 = o2(N5);
            if (!H2(o22, E2(this.f17167z.g(), o22, true))) {
                break;
            } else {
                q1(N5, uVar);
            }
        }
        while (O() - 1 >= 0) {
            View N6 = N(O() - 1);
            float o23 = o2(N6);
            if (!G2(o23, E2(this.f17167z.g(), o23, true))) {
                return;
            } else {
                q1(N6, uVar);
            }
        }
    }

    private int O2(int i5, RecyclerView.u uVar, RecyclerView.y yVar) {
        if (O() == 0 || i5 == 0) {
            return 0;
        }
        if (this.f17166y == null) {
            L2(uVar);
        }
        int h22 = h2(i5, this.f17160s, this.f17161t, this.f17162u);
        this.f17160s += h22;
        V2(this.f17166y);
        float f5 = this.f17167z.f() / 2.0f;
        float e22 = e2(l0(N(0)));
        Rect rect = new Rect();
        float f6 = F2() ? this.f17167z.h().f17204b : this.f17167z.a().f17204b;
        float f7 = Float.MAX_VALUE;
        for (int i6 = 0; i6 < O(); i6++) {
            View N5 = N(i6);
            float abs = Math.abs(f6 - K2(N5, e22, f5, rect));
            if (N5 != null && abs < f7) {
                this.f17158F = l0(N5);
                f7 = abs;
            }
            e22 = Y1(e22, this.f17167z.f());
        }
        k2(uVar, yVar);
        return h22;
    }

    private void P2(RecyclerView recyclerView, int i5) {
        if (f()) {
            recyclerView.scrollBy(i5, 0);
        } else {
            recyclerView.scrollBy(0, i5);
        }
    }

    public static /* synthetic */ void R1(final CarouselLayoutManager carouselLayoutManager, View view, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12) {
        carouselLayoutManager.getClass();
        if (i5 == i9 && i6 == i10 && i7 == i11 && i8 == i12) {
            return;
        }
        view.post(new Runnable() { // from class: A4.b
            @Override // java.lang.Runnable
            public final void run() {
                CarouselLayoutManager.this.M2();
            }
        });
    }

    private void R2(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j.f23743k0);
            Q2(obtainStyledAttributes.getInt(j.f23749l0, 0));
            T2(obtainStyledAttributes.getInt(j.f23777p4, 0));
            obtainStyledAttributes.recycle();
        }
    }

    private void U2(View view, float f5, d dVar) {
    }

    private void V2(g gVar) {
        int i5 = this.f17162u;
        int i6 = this.f17161t;
        if (i5 <= i6) {
            this.f17167z = F2() ? gVar.h() : gVar.l();
        } else {
            this.f17167z = gVar.j(this.f17160s, i6, i5);
        }
        this.f17164w.j(this.f17167z.g());
    }

    private void W2() {
        int e5 = e();
        int i5 = this.f17157E;
        if (e5 == i5 || this.f17166y == null) {
            return;
        }
        if (this.f17165x.h(this, i5)) {
            M2();
        }
        this.f17157E = e5;
    }

    private void X1(View view, int i5, b bVar) {
        float f5 = this.f17167z.f() / 2.0f;
        j(view, i5);
        float f6 = bVar.f17171c;
        this.f17155C.k(view, (int) (f6 - f5), (int) (f6 + f5));
        U2(view, bVar.f17170b, bVar.f17172d);
    }

    private void X2() {
        if (!this.f17163v || O() < 1) {
            return;
        }
        int i5 = 0;
        while (i5 < O() - 1) {
            int l02 = l0(N(i5));
            int i6 = i5 + 1;
            int l03 = l0(N(i6));
            if (l02 > l03) {
                I2();
                throw new IllegalStateException("Detected invalid child order. Child at index [" + i5 + "] had adapter position [" + l02 + "] and child at index [" + i6 + "] had adapter position [" + l03 + "].");
            }
            i5 = i6;
        }
    }

    private float Y1(float f5, float f6) {
        return F2() ? f5 - f6 : f5 + f6;
    }

    private float Z1(float f5, float f6) {
        return F2() ? f5 + f6 : f5 - f6;
    }

    private void a2(RecyclerView.u uVar, int i5, int i6) {
        if (i5 < 0 || i5 >= e()) {
            return;
        }
        b J22 = J2(uVar, e2(i5), i5);
        X1(J22.f17169a, i6, J22);
    }

    private void b2(RecyclerView.u uVar, RecyclerView.y yVar, int i5) {
        float e22 = e2(i5);
        while (i5 < yVar.b()) {
            b J22 = J2(uVar, e22, i5);
            if (G2(J22.f17171c, J22.f17172d)) {
                return;
            }
            e22 = Y1(e22, this.f17167z.f());
            if (!H2(J22.f17171c, J22.f17172d)) {
                X1(J22.f17169a, -1, J22);
            }
            i5++;
        }
    }

    private void c2(RecyclerView.u uVar, int i5) {
        float e22 = e2(i5);
        while (i5 >= 0) {
            b J22 = J2(uVar, e22, i5);
            if (H2(J22.f17171c, J22.f17172d)) {
                return;
            }
            e22 = Z1(e22, this.f17167z.f());
            if (!G2(J22.f17171c, J22.f17172d)) {
                X1(J22.f17169a, 0, J22);
            }
            i5--;
        }
    }

    private float d2(View view, float f5, d dVar) {
        f.c cVar = dVar.f17175a;
        float f6 = cVar.f17204b;
        f.c cVar2 = dVar.f17176b;
        float b5 = AbstractC2500a.b(f6, cVar2.f17204b, cVar.f17203a, cVar2.f17203a, f5);
        if (dVar.f17176b != this.f17167z.c() && dVar.f17175a != this.f17167z.j()) {
            return b5;
        }
        float d5 = this.f17155C.d((RecyclerView.p) view.getLayoutParams()) / this.f17167z.f();
        f.c cVar3 = dVar.f17176b;
        return b5 + ((f5 - cVar3.f17203a) * ((1.0f - cVar3.f17205c) + d5));
    }

    private float e2(int i5) {
        return Y1(z2() - this.f17160s, this.f17167z.f() * i5);
    }

    private int f2(RecyclerView.y yVar, g gVar) {
        boolean F22 = F2();
        f l5 = F22 ? gVar.l() : gVar.h();
        f.c a5 = F22 ? l5.a() : l5.h();
        int b5 = (int) (((((yVar.b() - 1) * l5.f()) * (F22 ? -1.0f : 1.0f)) - (a5.f17203a - z2())) + (w2() - a5.f17203a) + (F22 ? -a5.f17209g : a5.f17210h));
        return F22 ? Math.min(0, b5) : Math.max(0, b5);
    }

    private static int h2(int i5, int i6, int i7, int i8) {
        int i9 = i6 + i5;
        return i9 < i7 ? i7 - i6 : i9 > i8 ? i8 - i6 : i5;
    }

    private int i2(g gVar) {
        boolean F22 = F2();
        f h5 = F22 ? gVar.h() : gVar.l();
        return (int) (z2() - Z1((F22 ? h5.h() : h5.a()).f17203a, h5.f() / 2.0f));
    }

    private int j2(int i5) {
        int u22 = u2();
        if (i5 == 1) {
            return -1;
        }
        if (i5 == 2) {
            return 1;
        }
        if (i5 == 17) {
            if (u22 == 0) {
                return F2() ? 1 : -1;
            }
            return Integer.MIN_VALUE;
        }
        if (i5 == 33) {
            return u22 == 1 ? -1 : Integer.MIN_VALUE;
        }
        if (i5 == 66) {
            if (u22 == 0) {
                return F2() ? -1 : 1;
            }
            return Integer.MIN_VALUE;
        }
        if (i5 == 130) {
            return u22 == 1 ? 1 : Integer.MIN_VALUE;
        }
        Log.d("CarouselLayoutManager", "Unknown focus request:" + i5);
        return Integer.MIN_VALUE;
    }

    private void k2(RecyclerView.u uVar, RecyclerView.y yVar) {
        N2(uVar);
        if (O() == 0) {
            c2(uVar, this.f17153A - 1);
            b2(uVar, yVar, this.f17153A);
        } else {
            int l02 = l0(N(0));
            int l03 = l0(N(O() - 1));
            c2(uVar, l02 - 1);
            b2(uVar, yVar, l03 + 1);
        }
        X2();
    }

    private View l2() {
        return N(F2() ? 0 : O() - 1);
    }

    private View m2() {
        return N(F2() ? O() - 1 : 0);
    }

    private int n2() {
        return f() ? a() : b();
    }

    private float o2(View view) {
        super.U(view, new Rect());
        return f() ? r0.centerX() : r0.centerY();
    }

    private int p2() {
        int i5;
        int i6;
        if (O() <= 0) {
            return 0;
        }
        RecyclerView.p pVar = (RecyclerView.p) N(0).getLayoutParams();
        if (this.f17155C.f17185a == 0) {
            i5 = ((ViewGroup.MarginLayoutParams) pVar).leftMargin;
            i6 = ((ViewGroup.MarginLayoutParams) pVar).rightMargin;
        } else {
            i5 = ((ViewGroup.MarginLayoutParams) pVar).topMargin;
            i6 = ((ViewGroup.MarginLayoutParams) pVar).bottomMargin;
        }
        return i5 + i6;
    }

    private f q2(int i5) {
        f fVar;
        Map map = this.f17154B;
        return (map == null || (fVar = (f) map.get(Integer.valueOf(P.a.b(i5, 0, Math.max(0, e() + (-1)))))) == null) ? this.f17166y.g() : fVar;
    }

    private int r2() {
        if (R() || !this.f17165x.f()) {
            return 0;
        }
        return u2() == 1 ? k0() : i0();
    }

    private float s2(float f5, d dVar) {
        f.c cVar = dVar.f17175a;
        float f6 = cVar.f17206d;
        f.c cVar2 = dVar.f17176b;
        return AbstractC2500a.b(f6, cVar2.f17206d, cVar.f17204b, cVar2.f17204b, f5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int v2() {
        return this.f17155C.e();
    }

    private int w2() {
        return this.f17155C.f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int x2() {
        return this.f17155C.g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int y2() {
        return this.f17155C.h();
    }

    private int z2() {
        return this.f17155C.i();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int A(RecyclerView.y yVar) {
        return this.f17162u - this.f17161t;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int A1(int i5, RecyclerView.u uVar, RecyclerView.y yVar) {
        if (p()) {
            return O2(i5, uVar, yVar);
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void B1(int i5) {
        this.f17158F = i5;
        if (this.f17166y == null) {
            return;
        }
        this.f17160s = C2(i5, q2(i5));
        this.f17153A = P.a.b(i5, 0, Math.max(0, e() - 1));
        V2(this.f17166y);
        x1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int C1(int i5, RecyclerView.u uVar, RecyclerView.y yVar) {
        if (q()) {
            return O2(i5, uVar, yVar);
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void E0(View view, int i5, int i6) {
        throw new IllegalStateException("All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup.");
    }

    boolean F2() {
        return f() && d0() == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.p I() {
        return new RecyclerView.p(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void K0(RecyclerView recyclerView) {
        super.K0(recyclerView);
        this.f17165x.e(recyclerView.getContext());
        M2();
        recyclerView.addOnLayoutChangeListener(this.f17156D);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void M0(RecyclerView recyclerView, RecyclerView.u uVar) {
        super.M0(recyclerView, uVar);
        recyclerView.removeOnLayoutChangeListener(this.f17156D);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void M1(RecyclerView recyclerView, RecyclerView.y yVar, int i5) {
        a aVar = new a(recyclerView.getContext());
        aVar.p(i5);
        N1(aVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public View N0(View view, int i5, RecyclerView.u uVar, RecyclerView.y yVar) {
        int j22;
        if (O() == 0 || (j22 = j2(i5)) == Integer.MIN_VALUE) {
            return null;
        }
        if (j22 == -1) {
            if (l0(view) == 0) {
                return null;
            }
            a2(uVar, l0(N(0)) - 1, 0);
            return m2();
        }
        if (l0(view) == e() - 1) {
            return null;
        }
        a2(uVar, l0(N(O() - 1)) + 1, -1);
        return l2();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void O0(AccessibilityEvent accessibilityEvent) {
        super.O0(accessibilityEvent);
        if (O() > 0) {
            accessibilityEvent.setFromIndex(l0(N(0)));
            accessibilityEvent.setToIndex(l0(N(O() - 1)));
        }
    }

    public void Q2(int i5) {
        this.f17159G = i5;
        M2();
    }

    public void S2(com.google.android.material.carousel.d dVar) {
        this.f17165x = dVar;
        M2();
    }

    public void T2(int i5) {
        if (i5 != 0 && i5 != 1) {
            throw new IllegalArgumentException("invalid orientation:" + i5);
        }
        l(null);
        com.google.android.material.carousel.c cVar = this.f17155C;
        if (cVar == null || i5 != cVar.f17185a) {
            this.f17155C = com.google.android.material.carousel.c.b(this, i5);
            M2();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void U(View view, Rect rect) {
        super.U(view, rect);
        float centerY = rect.centerY();
        if (f()) {
            centerY = rect.centerX();
        }
        float s22 = s2(centerY, E2(this.f17167z.g(), centerY, true));
        float width = f() ? (rect.width() - s22) / 2.0f : 0.0f;
        float height = f() ? 0.0f : (rect.height() - s22) / 2.0f;
        rect.set((int) (rect.left + width), (int) (rect.top + height), (int) (rect.right - width), (int) (rect.bottom - height));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void V0(RecyclerView recyclerView, int i5, int i6) {
        super.V0(recyclerView, i5, i6);
        W2();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void Y0(RecyclerView recyclerView, int i5, int i6) {
        super.Y0(recyclerView, i5, i6);
        W2();
    }

    @Override // com.google.android.material.carousel.b
    public int a() {
        return s0();
    }

    @Override // com.google.android.material.carousel.b
    public int b() {
        return b0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void b1(RecyclerView.u uVar, RecyclerView.y yVar) {
        if (yVar.b() <= 0 || n2() <= 0.0f) {
            o1(uVar);
            this.f17153A = 0;
            return;
        }
        boolean F22 = F2();
        boolean z5 = this.f17166y == null;
        if (z5) {
            L2(uVar);
        }
        int i22 = i2(this.f17166y);
        int f22 = f2(yVar, this.f17166y);
        this.f17161t = F22 ? f22 : i22;
        if (F22) {
            f22 = i22;
        }
        this.f17162u = f22;
        if (z5) {
            this.f17160s = i22;
            this.f17154B = this.f17166y.i(e(), this.f17161t, this.f17162u, F2());
            int i5 = this.f17158F;
            if (i5 != -1) {
                this.f17160s = C2(i5, q2(i5));
            }
        }
        int i6 = this.f17160s;
        this.f17160s = i6 + h2(0, i6, this.f17161t, this.f17162u);
        this.f17153A = P.a.b(this.f17153A, 0, yVar.b());
        V2(this.f17166y);
        B(uVar);
        k2(uVar, yVar);
        this.f17157E = e();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.x.b
    public PointF c(int i5) {
        if (this.f17166y == null) {
            return null;
        }
        int t22 = t2(i5, q2(i5));
        return f() ? new PointF(t22, 0.0f) : new PointF(0.0f, t22);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void c1(RecyclerView.y yVar) {
        super.c1(yVar);
        if (O() == 0) {
            this.f17153A = 0;
        } else {
            this.f17153A = l0(N(0));
        }
        X2();
    }

    @Override // com.google.android.material.carousel.b
    public int d() {
        return this.f17159G;
    }

    @Override // com.google.android.material.carousel.b
    public boolean f() {
        return this.f17155C.f17185a == 0;
    }

    int g2(int i5) {
        return (int) (this.f17160s - C2(i5, q2(i5)));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean p() {
        return f();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean q() {
        return !f();
    }

    int t2(int i5, f fVar) {
        return C2(i5, fVar) - this.f17160s;
    }

    public int u2() {
        return this.f17155C.f17185a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int v(RecyclerView.y yVar) {
        if (O() == 0 || this.f17166y == null || e() <= 1) {
            return 0;
        }
        return (int) (s0() * (this.f17166y.g().f() / x(yVar)));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int w(RecyclerView.y yVar) {
        return this.f17160s;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean w0() {
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean w1(RecyclerView recyclerView, View view, Rect rect, boolean z5, boolean z6) {
        int D22;
        if (this.f17166y == null || (D22 = D2(l0(view), q2(l0(view)))) == 0) {
            return false;
        }
        P2(recyclerView, D2(l0(view), this.f17166y.j(this.f17160s + h2(D22, this.f17160s, this.f17161t, this.f17162u), this.f17161t, this.f17162u)));
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int x(RecyclerView.y yVar) {
        return this.f17162u - this.f17161t;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int y(RecyclerView.y yVar) {
        if (O() == 0 || this.f17166y == null || e() <= 1) {
            return 0;
        }
        return (int) (b0() * (this.f17166y.g().f() / A(yVar)));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int z(RecyclerView.y yVar) {
        return this.f17160s;
    }

    public CarouselLayoutManager(com.google.android.material.carousel.d dVar) {
        this(dVar, 0);
    }

    public CarouselLayoutManager(com.google.android.material.carousel.d dVar, int i5) {
        this.f17163v = false;
        this.f17164w = new c();
        this.f17153A = 0;
        this.f17156D = new View.OnLayoutChangeListener() { // from class: A4.a
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13) {
                CarouselLayoutManager.R1(CarouselLayoutManager.this, view, i6, i7, i8, i9, i10, i11, i12, i13);
            }
        };
        this.f17158F = -1;
        this.f17159G = 0;
        S2(dVar);
        T2(i5);
    }

    @SuppressLint({"UnknownNullness"})
    public CarouselLayoutManager(Context context, AttributeSet attributeSet, int i5, int i6) {
        this.f17163v = false;
        this.f17164w = new c();
        this.f17153A = 0;
        this.f17156D = new View.OnLayoutChangeListener() { // from class: A4.a
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i62, int i7, int i8, int i9, int i10, int i11, int i12, int i13) {
                CarouselLayoutManager.R1(CarouselLayoutManager.this, view, i62, i7, i8, i9, i10, i11, i12, i13);
            }
        };
        this.f17158F = -1;
        this.f17159G = 0;
        S2(new h());
        R2(context, attributeSet);
    }
}
