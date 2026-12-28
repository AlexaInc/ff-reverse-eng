package androidx.transition;

import R.d;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.transition.AbstractC0542k;
import java.util.ArrayList;
import java.util.List;

/* renamed from: androidx.transition.e, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class C0536e extends androidx.fragment.app.C {

    /* renamed from: androidx.transition.e$a */
    class a extends AbstractC0542k.e {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Rect f8377a;

        a(Rect rect) {
            this.f8377a = rect;
        }
    }

    /* renamed from: androidx.transition.e$b */
    class b implements AbstractC0542k.f {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f8379a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ ArrayList f8380b;

        b(View view, ArrayList arrayList) {
            this.f8379a = view;
            this.f8380b = arrayList;
        }

        @Override // androidx.transition.AbstractC0542k.f
        public void a(AbstractC0542k abstractC0542k) {
            abstractC0542k.b0(this);
            abstractC0542k.a(this);
        }

        @Override // androidx.transition.AbstractC0542k.f
        public void b(AbstractC0542k abstractC0542k) {
        }

        @Override // androidx.transition.AbstractC0542k.f
        public /* synthetic */ void c(AbstractC0542k abstractC0542k, boolean z5) {
            AbstractC0543l.a(this, abstractC0542k, z5);
        }

        @Override // androidx.transition.AbstractC0542k.f
        public void d(AbstractC0542k abstractC0542k) {
            abstractC0542k.b0(this);
            this.f8379a.setVisibility(8);
            int size = this.f8380b.size();
            for (int i5 = 0; i5 < size; i5++) {
                ((View) this.f8380b.get(i5)).setVisibility(0);
            }
        }

        @Override // androidx.transition.AbstractC0542k.f
        public void e(AbstractC0542k abstractC0542k) {
        }

        @Override // androidx.transition.AbstractC0542k.f
        public /* synthetic */ void f(AbstractC0542k abstractC0542k, boolean z5) {
            AbstractC0543l.b(this, abstractC0542k, z5);
        }

        @Override // androidx.transition.AbstractC0542k.f
        public void g(AbstractC0542k abstractC0542k) {
        }
    }

    /* renamed from: androidx.transition.e$c */
    class c extends s {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f8382a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ ArrayList f8383b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f8384c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ ArrayList f8385d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ Object f8386e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ ArrayList f8387f;

        c(Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2, Object obj3, ArrayList arrayList3) {
            this.f8382a = obj;
            this.f8383b = arrayList;
            this.f8384c = obj2;
            this.f8385d = arrayList2;
            this.f8386e = obj3;
            this.f8387f = arrayList3;
        }

        @Override // androidx.transition.s, androidx.transition.AbstractC0542k.f
        public void a(AbstractC0542k abstractC0542k) {
            Object obj = this.f8382a;
            if (obj != null) {
                C0536e.this.x(obj, this.f8383b, null);
            }
            Object obj2 = this.f8384c;
            if (obj2 != null) {
                C0536e.this.x(obj2, this.f8385d, null);
            }
            Object obj3 = this.f8386e;
            if (obj3 != null) {
                C0536e.this.x(obj3, this.f8387f, null);
            }
        }

        @Override // androidx.transition.AbstractC0542k.f
        public void d(AbstractC0542k abstractC0542k) {
            abstractC0542k.b0(this);
        }
    }

    /* renamed from: androidx.transition.e$d */
    class d implements AbstractC0542k.f {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Runnable f8389a;

        d(Runnable runnable) {
            this.f8389a = runnable;
        }

        @Override // androidx.transition.AbstractC0542k.f
        public void a(AbstractC0542k abstractC0542k) {
        }

        @Override // androidx.transition.AbstractC0542k.f
        public void b(AbstractC0542k abstractC0542k) {
        }

        @Override // androidx.transition.AbstractC0542k.f
        public /* synthetic */ void c(AbstractC0542k abstractC0542k, boolean z5) {
            AbstractC0543l.a(this, abstractC0542k, z5);
        }

        @Override // androidx.transition.AbstractC0542k.f
        public void d(AbstractC0542k abstractC0542k) {
            this.f8389a.run();
        }

        @Override // androidx.transition.AbstractC0542k.f
        public void e(AbstractC0542k abstractC0542k) {
        }

        @Override // androidx.transition.AbstractC0542k.f
        public /* synthetic */ void f(AbstractC0542k abstractC0542k, boolean z5) {
            AbstractC0543l.b(this, abstractC0542k, z5);
        }

        @Override // androidx.transition.AbstractC0542k.f
        public void g(AbstractC0542k abstractC0542k) {
        }
    }

    /* renamed from: androidx.transition.e$e, reason: collision with other inner class name */
    class C0130e extends AbstractC0542k.e {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Rect f8391a;

        C0130e(Rect rect) {
            this.f8391a = rect;
        }
    }

    public static /* synthetic */ void v(Runnable runnable, AbstractC0542k abstractC0542k, Runnable runnable2) {
        if (runnable != null) {
            runnable.run();
        } else {
            abstractC0542k.cancel();
            runnable2.run();
        }
    }

    private static boolean w(AbstractC0542k abstractC0542k) {
        return (androidx.fragment.app.C.i(abstractC0542k.J()) && androidx.fragment.app.C.i(abstractC0542k.K()) && androidx.fragment.app.C.i(abstractC0542k.L())) ? false : true;
    }

    @Override // androidx.fragment.app.C
    public void a(Object obj, View view) {
        if (obj != null) {
            ((AbstractC0542k) obj).b(view);
        }
    }

    @Override // androidx.fragment.app.C
    public void b(Object obj, ArrayList arrayList) {
        AbstractC0542k abstractC0542k = (AbstractC0542k) obj;
        if (abstractC0542k == null) {
            return;
        }
        int i5 = 0;
        if (abstractC0542k instanceof v) {
            v vVar = (v) abstractC0542k;
            int t02 = vVar.t0();
            while (i5 < t02) {
                b(vVar.s0(i5), arrayList);
                i5++;
            }
            return;
        }
        if (w(abstractC0542k) || !androidx.fragment.app.C.i(abstractC0542k.M())) {
            return;
        }
        int size = arrayList.size();
        while (i5 < size) {
            abstractC0542k.b((View) arrayList.get(i5));
            i5++;
        }
    }

    @Override // androidx.fragment.app.C
    public void c(ViewGroup viewGroup, Object obj) {
        t.a(viewGroup, (AbstractC0542k) obj);
    }

    @Override // androidx.fragment.app.C
    public boolean e(Object obj) {
        return obj instanceof AbstractC0542k;
    }

    @Override // androidx.fragment.app.C
    public Object f(Object obj) {
        if (obj != null) {
            return ((AbstractC0542k) obj).clone();
        }
        return null;
    }

    @Override // androidx.fragment.app.C
    public Object j(Object obj, Object obj2, Object obj3) {
        AbstractC0542k abstractC0542k = (AbstractC0542k) obj;
        AbstractC0542k abstractC0542k2 = (AbstractC0542k) obj2;
        AbstractC0542k abstractC0542k3 = (AbstractC0542k) obj3;
        if (abstractC0542k != null && abstractC0542k2 != null) {
            abstractC0542k = new v().q0(abstractC0542k).q0(abstractC0542k2).y0(1);
        } else if (abstractC0542k == null) {
            abstractC0542k = abstractC0542k2 != null ? abstractC0542k2 : null;
        }
        if (abstractC0542k3 == null) {
            return abstractC0542k;
        }
        v vVar = new v();
        if (abstractC0542k != null) {
            vVar.q0(abstractC0542k);
        }
        vVar.q0(abstractC0542k3);
        return vVar;
    }

    @Override // androidx.fragment.app.C
    public Object k(Object obj, Object obj2, Object obj3) {
        v vVar = new v();
        if (obj != null) {
            vVar.q0((AbstractC0542k) obj);
        }
        if (obj2 != null) {
            vVar.q0((AbstractC0542k) obj2);
        }
        if (obj3 != null) {
            vVar.q0((AbstractC0542k) obj3);
        }
        return vVar;
    }

    @Override // androidx.fragment.app.C
    public void m(Object obj, View view, ArrayList arrayList) {
        ((AbstractC0542k) obj).a(new b(view, arrayList));
    }

    @Override // androidx.fragment.app.C
    public void n(Object obj, Object obj2, ArrayList arrayList, Object obj3, ArrayList arrayList2, Object obj4, ArrayList arrayList3) {
        ((AbstractC0542k) obj).a(new c(obj2, arrayList, obj3, arrayList2, obj4, arrayList3));
    }

    @Override // androidx.fragment.app.C
    public void o(Object obj, Rect rect) {
        if (obj != null) {
            ((AbstractC0542k) obj).h0(new C0130e(rect));
        }
    }

    @Override // androidx.fragment.app.C
    public void p(Object obj, View view) {
        if (view != null) {
            Rect rect = new Rect();
            h(view, rect);
            ((AbstractC0542k) obj).h0(new a(rect));
        }
    }

    @Override // androidx.fragment.app.C
    public void q(Fragment fragment, Object obj, R.d dVar, Runnable runnable) {
        y(fragment, obj, dVar, null, runnable);
    }

    @Override // androidx.fragment.app.C
    public void s(Object obj, View view, ArrayList arrayList) {
        v vVar = (v) obj;
        List M5 = vVar.M();
        M5.clear();
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            androidx.fragment.app.C.d(M5, (View) arrayList.get(i5));
        }
        M5.add(view);
        arrayList.add(view);
        b(vVar, arrayList);
    }

    @Override // androidx.fragment.app.C
    public void t(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        v vVar = (v) obj;
        if (vVar != null) {
            vVar.M().clear();
            vVar.M().addAll(arrayList2);
            x(vVar, arrayList, arrayList2);
        }
    }

    @Override // androidx.fragment.app.C
    public Object u(Object obj) {
        if (obj == null) {
            return null;
        }
        v vVar = new v();
        vVar.q0((AbstractC0542k) obj);
        return vVar;
    }

    public void x(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        AbstractC0542k abstractC0542k = (AbstractC0542k) obj;
        int i5 = 0;
        if (abstractC0542k instanceof v) {
            v vVar = (v) abstractC0542k;
            int t02 = vVar.t0();
            while (i5 < t02) {
                x(vVar.s0(i5), arrayList, arrayList2);
                i5++;
            }
            return;
        }
        if (w(abstractC0542k)) {
            return;
        }
        List M5 = abstractC0542k.M();
        if (M5.size() == arrayList.size() && M5.containsAll(arrayList)) {
            int size = arrayList2 == null ? 0 : arrayList2.size();
            while (i5 < size) {
                abstractC0542k.b((View) arrayList2.get(i5));
                i5++;
            }
            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                abstractC0542k.c0((View) arrayList.get(size2));
            }
        }
    }

    public void y(Fragment fragment, Object obj, R.d dVar, final Runnable runnable, final Runnable runnable2) {
        final AbstractC0542k abstractC0542k = (AbstractC0542k) obj;
        dVar.b(new d.a() { // from class: androidx.transition.d
            @Override // R.d.a
            public final void a() {
                C0536e.v(runnable, abstractC0542k, runnable2);
            }
        });
        abstractC0542k.a(new d(runnable2));
    }
}
