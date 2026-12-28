package com.google.android.material.datepicker;

import W.C0352a;
import W.X;
import X.I;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import java.util.Calendar;
import java.util.Iterator;
import w4.AbstractC2445c;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class l<S> extends s {

    /* renamed from: U1, reason: collision with root package name */
    static final Object f17426U1 = "MONTHS_VIEW_GROUP_TAG";

    /* renamed from: V1, reason: collision with root package name */
    static final Object f17427V1 = "NAVIGATION_PREV_TAG";

    /* renamed from: W1, reason: collision with root package name */
    static final Object f17428W1 = "NAVIGATION_NEXT_TAG";

    /* renamed from: X1, reason: collision with root package name */
    static final Object f17429X1 = "SELECTOR_TOGGLE_TAG";

    /* renamed from: H1, reason: collision with root package name */
    private int f17430H1;

    /* renamed from: I1, reason: collision with root package name */
    private DateSelector f17431I1;

    /* renamed from: J1, reason: collision with root package name */
    private CalendarConstraints f17432J1;

    /* renamed from: K1, reason: collision with root package name */
    private DayViewDecorator f17433K1;

    /* renamed from: L1, reason: collision with root package name */
    private Month f17434L1;

    /* renamed from: M1, reason: collision with root package name */
    private EnumC0189l f17435M1;

    /* renamed from: N1, reason: collision with root package name */
    private C1432b f17436N1;

    /* renamed from: O1, reason: collision with root package name */
    private RecyclerView f17437O1;

    /* renamed from: P1, reason: collision with root package name */
    private RecyclerView f17438P1;

    /* renamed from: Q1, reason: collision with root package name */
    private View f17439Q1;

    /* renamed from: R1, reason: collision with root package name */
    private View f17440R1;

    /* renamed from: S1, reason: collision with root package name */
    private View f17441S1;

    /* renamed from: T1, reason: collision with root package name */
    private View f17442T1;

    class a implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ q f17443a;

        a(q qVar) {
            this.f17443a = qVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int g22 = l.this.a2().g2() - 1;
            if (g22 >= 0) {
                l.this.d2(this.f17443a.v(g22));
            }
        }
    }

    class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f17445a;

        b(int i5) {
            this.f17445a = i5;
        }

        @Override // java.lang.Runnable
        public void run() {
            l.this.f17438P1.o1(this.f17445a);
        }
    }

    class c extends C0352a {
        c() {
        }

        @Override // W.C0352a
        public void g(View view, I i5) {
            super.g(view, i5);
            i5.m0(null);
        }
    }

    class d extends t {

        /* renamed from: I, reason: collision with root package name */
        final /* synthetic */ int f17448I;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Context context, int i5, boolean z5, int i6) {
            super(context, i5, z5);
            this.f17448I = i6;
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        protected void Q1(RecyclerView.y yVar, int[] iArr) {
            if (this.f17448I == 0) {
                iArr[0] = l.this.f17438P1.getWidth();
                iArr[1] = l.this.f17438P1.getWidth();
            } else {
                iArr[0] = l.this.f17438P1.getHeight();
                iArr[1] = l.this.f17438P1.getHeight();
            }
        }
    }

    class e implements m {
        e() {
        }

        @Override // com.google.android.material.datepicker.l.m
        public void a(long j5) {
            if (l.this.f17432J1.q().v1(j5)) {
                l.this.f17431I1.p2(j5);
                Iterator it = l.this.f17527G1.iterator();
                while (it.hasNext()) {
                    ((r) it.next()).b(l.this.f17431I1.W1());
                }
                l.this.f17438P1.getAdapter().h();
                if (l.this.f17437O1 != null) {
                    l.this.f17437O1.getAdapter().h();
                }
            }
        }
    }

    class f extends C0352a {
        f() {
        }

        @Override // W.C0352a
        public void g(View view, I i5) {
            super.g(view, i5);
            i5.C0(false);
        }
    }

    class g extends RecyclerView.n {

        /* renamed from: a, reason: collision with root package name */
        private final Calendar f17452a = A.r();

        /* renamed from: b, reason: collision with root package name */
        private final Calendar f17453b = A.r();

        g() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.n
        public void g(Canvas canvas, RecyclerView recyclerView, RecyclerView.y yVar) {
            if ((recyclerView.getAdapter() instanceof B) && (recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
                B b5 = (B) recyclerView.getAdapter();
                GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView.getLayoutManager();
                for (V.c cVar : l.this.f17431I1.Q()) {
                    Object obj = cVar.f2903a;
                    if (obj != null && cVar.f2904b != null) {
                        this.f17452a.setTimeInMillis(((Long) obj).longValue());
                        this.f17453b.setTimeInMillis(((Long) cVar.f2904b).longValue());
                        int w5 = b5.w(this.f17452a.get(1));
                        int w6 = b5.w(this.f17453b.get(1));
                        View H5 = gridLayoutManager.H(w5);
                        View H6 = gridLayoutManager.H(w6);
                        int b32 = w5 / gridLayoutManager.b3();
                        int b33 = w6 / gridLayoutManager.b3();
                        int i5 = b32;
                        while (i5 <= b33) {
                            if (gridLayoutManager.H(gridLayoutManager.b3() * i5) != null) {
                                canvas.drawRect((i5 != b32 || H5 == null) ? 0 : H5.getLeft() + (H5.getWidth() / 2), r9.getTop() + l.this.f17436N1.f17403d.c(), (i5 != b33 || H6 == null) ? recyclerView.getWidth() : H6.getLeft() + (H6.getWidth() / 2), r9.getBottom() - l.this.f17436N1.f17403d.b(), l.this.f17436N1.f17407h);
                            }
                            i5++;
                        }
                    }
                }
            }
        }
    }

    class h extends C0352a {
        h() {
        }

        @Override // W.C0352a
        public void g(View view, I i5) {
            super.g(view, i5);
            i5.u0(l.this.f17442T1.getVisibility() == 0 ? l.this.U(w4.h.f23479L) : l.this.U(w4.h.f23477J));
        }
    }

    class i extends RecyclerView.s {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ q f17456a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ MaterialButton f17457b;

        i(q qVar, MaterialButton materialButton) {
            this.f17456a = qVar;
            this.f17457b = materialButton;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.s
        public void a(RecyclerView recyclerView, int i5) {
            if (i5 == 0) {
                recyclerView.announceForAccessibility(this.f17457b.getText());
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.s
        public void b(RecyclerView recyclerView, int i5, int i6) {
            int d22 = i5 < 0 ? l.this.a2().d2() : l.this.a2().g2();
            l.this.f17434L1 = this.f17456a.v(d22);
            this.f17457b.setText(this.f17456a.w(d22));
        }
    }

    class j implements View.OnClickListener {
        j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            l.this.g2();
        }
    }

    class k implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ q f17460a;

        k(q qVar) {
            this.f17460a = qVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int d22 = l.this.a2().d2() + 1;
            if (d22 < l.this.f17438P1.getAdapter().c()) {
                l.this.d2(this.f17460a.v(d22));
            }
        }
    }

    /* renamed from: com.google.android.material.datepicker.l$l, reason: collision with other inner class name */
    enum EnumC0189l {
        DAY,
        YEAR
    }

    interface m {
        void a(long j5);
    }

    private void S1(View view, q qVar) {
        MaterialButton materialButton = (MaterialButton) view.findViewById(w4.e.f23437r);
        materialButton.setTag(f17429X1);
        X.o0(materialButton, new h());
        View findViewById = view.findViewById(w4.e.f23439t);
        this.f17439Q1 = findViewById;
        findViewById.setTag(f17427V1);
        View findViewById2 = view.findViewById(w4.e.f23438s);
        this.f17440R1 = findViewById2;
        findViewById2.setTag(f17428W1);
        this.f17441S1 = view.findViewById(w4.e.f23401A);
        this.f17442T1 = view.findViewById(w4.e.f23441v);
        e2(EnumC0189l.DAY);
        materialButton.setText(this.f17434L1.z());
        this.f17438P1.k(new i(qVar, materialButton));
        materialButton.setOnClickListener(new j());
        this.f17440R1.setOnClickListener(new k(qVar));
        this.f17439Q1.setOnClickListener(new a(qVar));
    }

    private RecyclerView.n T1() {
        return new g();
    }

    static int Y1(Context context) {
        return context.getResources().getDimensionPixelSize(AbstractC2445c.f23346K);
    }

    private static int Z1(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(AbstractC2445c.f23354S) + resources.getDimensionPixelOffset(AbstractC2445c.f23355T) + resources.getDimensionPixelOffset(AbstractC2445c.f23353R);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(AbstractC2445c.f23348M);
        int i5 = p.f17510g;
        return dimensionPixelSize + dimensionPixelSize2 + (resources.getDimensionPixelSize(AbstractC2445c.f23346K) * i5) + ((i5 - 1) * resources.getDimensionPixelOffset(AbstractC2445c.f23352Q)) + resources.getDimensionPixelOffset(AbstractC2445c.f23344I);
    }

    public static l b2(DateSelector dateSelector, int i5, CalendarConstraints calendarConstraints, DayViewDecorator dayViewDecorator) {
        l lVar = new l();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i5);
        bundle.putParcelable("GRID_SELECTOR_KEY", dateSelector);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", calendarConstraints);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", dayViewDecorator);
        bundle.putParcelable("CURRENT_MONTH_KEY", calendarConstraints.y());
        lVar.z1(bundle);
        return lVar;
    }

    private void c2(int i5) {
        this.f17438P1.post(new b(i5));
    }

    private void f2() {
        X.o0(this.f17438P1, new f());
    }

    @Override // com.google.android.material.datepicker.s
    public boolean J1(r rVar) {
        return super.J1(rVar);
    }

    @Override // androidx.fragment.app.Fragment
    public void M0(Bundle bundle) {
        super.M0(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.f17430H1);
        bundle.putParcelable("GRID_SELECTOR_KEY", this.f17431I1);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f17432J1);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", this.f17433K1);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.f17434L1);
    }

    CalendarConstraints U1() {
        return this.f17432J1;
    }

    C1432b V1() {
        return this.f17436N1;
    }

    Month W1() {
        return this.f17434L1;
    }

    public DateSelector X1() {
        return this.f17431I1;
    }

    LinearLayoutManager a2() {
        return (LinearLayoutManager) this.f17438P1.getLayoutManager();
    }

    void d2(Month month) {
        q qVar = (q) this.f17438P1.getAdapter();
        int x5 = qVar.x(month);
        int x6 = x5 - qVar.x(this.f17434L1);
        boolean z5 = Math.abs(x6) > 3;
        boolean z6 = x6 > 0;
        this.f17434L1 = month;
        if (z5 && z6) {
            this.f17438P1.g1(x5 - 3);
            c2(x5);
        } else if (!z5) {
            c2(x5);
        } else {
            this.f17438P1.g1(x5 + 3);
            c2(x5);
        }
    }

    void e2(EnumC0189l enumC0189l) {
        this.f17435M1 = enumC0189l;
        if (enumC0189l == EnumC0189l.YEAR) {
            this.f17437O1.getLayoutManager().B1(((B) this.f17437O1.getAdapter()).w(this.f17434L1.f17367c));
            this.f17441S1.setVisibility(0);
            this.f17442T1.setVisibility(8);
            this.f17439Q1.setVisibility(8);
            this.f17440R1.setVisibility(8);
            return;
        }
        if (enumC0189l == EnumC0189l.DAY) {
            this.f17441S1.setVisibility(8);
            this.f17442T1.setVisibility(0);
            this.f17439Q1.setVisibility(0);
            this.f17440R1.setVisibility(0);
            d2(this.f17434L1);
        }
    }

    void g2() {
        EnumC0189l enumC0189l = this.f17435M1;
        EnumC0189l enumC0189l2 = EnumC0189l.YEAR;
        if (enumC0189l == enumC0189l2) {
            e2(EnumC0189l.DAY);
        } else if (enumC0189l == EnumC0189l.DAY) {
            e2(enumC0189l2);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void q0(Bundle bundle) {
        super.q0(bundle);
        if (bundle == null) {
            bundle = s();
        }
        this.f17430H1 = bundle.getInt("THEME_RES_ID_KEY");
        this.f17431I1 = (DateSelector) bundle.getParcelable("GRID_SELECTOR_KEY");
        this.f17432J1 = (CalendarConstraints) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.f17433K1 = (DayViewDecorator) bundle.getParcelable("DAY_VIEW_DECORATOR_KEY");
        this.f17434L1 = (Month) bundle.getParcelable("CURRENT_MONTH_KEY");
    }

    @Override // androidx.fragment.app.Fragment
    public View u0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i5;
        int i6;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(u(), this.f17430H1);
        this.f17436N1 = new C1432b(contextThemeWrapper);
        LayoutInflater cloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        Month z5 = this.f17432J1.z();
        if (n.n2(contextThemeWrapper)) {
            i5 = w4.g.f23462o;
            i6 = 1;
        } else {
            i5 = w4.g.f23460m;
            i6 = 0;
        }
        View inflate = cloneInContext.inflate(i5, viewGroup, false);
        inflate.setMinimumHeight(Z1(t1()));
        GridView gridView = (GridView) inflate.findViewById(w4.e.f23442w);
        X.o0(gridView, new c());
        int v5 = this.f17432J1.v();
        gridView.setAdapter((ListAdapter) (v5 > 0 ? new com.google.android.material.datepicker.k(v5) : new com.google.android.material.datepicker.k()));
        gridView.setNumColumns(z5.f17368d);
        gridView.setEnabled(false);
        this.f17438P1 = (RecyclerView) inflate.findViewById(w4.e.f23445z);
        this.f17438P1.setLayoutManager(new d(u(), i6, false, i6));
        this.f17438P1.setTag(f17426U1);
        q qVar = new q(contextThemeWrapper, this.f17431I1, this.f17432J1, this.f17433K1, new e());
        this.f17438P1.setAdapter(qVar);
        int integer = contextThemeWrapper.getResources().getInteger(w4.f.f23447b);
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(w4.e.f23401A);
        this.f17437O1 = recyclerView;
        if (recyclerView != null) {
            recyclerView.setHasFixedSize(true);
            this.f17437O1.setLayoutManager(new GridLayoutManager((Context) contextThemeWrapper, integer, 1, false));
            this.f17437O1.setAdapter(new B(this));
            this.f17437O1.h(T1());
        }
        if (inflate.findViewById(w4.e.f23437r) != null) {
            S1(inflate, qVar);
        }
        if (!n.n2(contextThemeWrapper)) {
            new androidx.recyclerview.widget.j().b(this.f17438P1);
        }
        this.f17438P1.g1(qVar.x(this.f17434L1));
        f2();
        return inflate;
    }
}
