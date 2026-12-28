package androidx.transition;

import W.X;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.graphics.Path;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowId;
import android.widget.ListView;
import androidx.transition.AbstractC0542k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import y.C2504a;

/* renamed from: androidx.transition.k, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC0542k implements Cloneable {

    /* renamed from: l1, reason: collision with root package name */
    private static final Animator[] f8398l1 = new Animator[0];

    /* renamed from: m1, reason: collision with root package name */
    private static final int[] f8399m1 = {2, 1, 3, 4};

    /* renamed from: n1, reason: collision with root package name */
    private static final AbstractC0538g f8400n1 = new a();

    /* renamed from: o1, reason: collision with root package name */
    private static ThreadLocal f8401o1 = new ThreadLocal();

    /* renamed from: W0, reason: collision with root package name */
    private ArrayList f8402W0;

    /* renamed from: X0, reason: collision with root package name */
    private ArrayList f8404X0;

    /* renamed from: Y0, reason: collision with root package name */
    private f[] f8406Y0;

    /* renamed from: i1, reason: collision with root package name */
    private e f8426i1;

    /* renamed from: j1, reason: collision with root package name */
    private C2504a f8428j1;

    /* renamed from: a, reason: collision with root package name */
    private String f8409a = getClass().getName();

    /* renamed from: b, reason: collision with root package name */
    private long f8411b = -1;

    /* renamed from: c, reason: collision with root package name */
    long f8413c = -1;

    /* renamed from: d, reason: collision with root package name */
    private TimeInterpolator f8415d = null;

    /* renamed from: e, reason: collision with root package name */
    ArrayList f8417e = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    ArrayList f8419f = new ArrayList();

    /* renamed from: g, reason: collision with root package name */
    private ArrayList f8421g = null;

    /* renamed from: h, reason: collision with root package name */
    private ArrayList f8423h = null;

    /* renamed from: i, reason: collision with root package name */
    private ArrayList f8425i = null;

    /* renamed from: j, reason: collision with root package name */
    private ArrayList f8427j = null;

    /* renamed from: k, reason: collision with root package name */
    private ArrayList f8429k = null;

    /* renamed from: l, reason: collision with root package name */
    private ArrayList f8431l = null;

    /* renamed from: v, reason: collision with root package name */
    private ArrayList f8432v = null;

    /* renamed from: w, reason: collision with root package name */
    private ArrayList f8433w = null;

    /* renamed from: x, reason: collision with root package name */
    private ArrayList f8434x = null;

    /* renamed from: y, reason: collision with root package name */
    private y f8435y = new y();

    /* renamed from: X, reason: collision with root package name */
    private y f8403X = new y();

    /* renamed from: Y, reason: collision with root package name */
    v f8405Y = null;

    /* renamed from: Z, reason: collision with root package name */
    private int[] f8407Z = f8399m1;

    /* renamed from: Z0, reason: collision with root package name */
    boolean f8408Z0 = false;

    /* renamed from: a1, reason: collision with root package name */
    ArrayList f8410a1 = new ArrayList();

    /* renamed from: b1, reason: collision with root package name */
    private Animator[] f8412b1 = f8398l1;

    /* renamed from: c1, reason: collision with root package name */
    int f8414c1 = 0;

    /* renamed from: d1, reason: collision with root package name */
    private boolean f8416d1 = false;

    /* renamed from: e1, reason: collision with root package name */
    boolean f8418e1 = false;

    /* renamed from: f1, reason: collision with root package name */
    private AbstractC0542k f8420f1 = null;

    /* renamed from: g1, reason: collision with root package name */
    private ArrayList f8422g1 = null;

    /* renamed from: h1, reason: collision with root package name */
    ArrayList f8424h1 = new ArrayList();

    /* renamed from: k1, reason: collision with root package name */
    private AbstractC0538g f8430k1 = f8400n1;

    /* renamed from: androidx.transition.k$a */
    class a extends AbstractC0538g {
        a() {
        }

        @Override // androidx.transition.AbstractC0538g
        public Path a(float f5, float f6, float f7, float f8) {
            Path path = new Path();
            path.moveTo(f5, f6);
            path.lineTo(f7, f8);
            return path;
        }
    }

    /* renamed from: androidx.transition.k$b */
    class b extends AnimatorListenerAdapter {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ C2504a f8436a;

        b(C2504a c2504a) {
            this.f8436a = c2504a;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f8436a.remove(animator);
            AbstractC0542k.this.f8410a1.remove(animator);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            AbstractC0542k.this.f8410a1.add(animator);
        }
    }

    /* renamed from: androidx.transition.k$c */
    class c extends AnimatorListenerAdapter {
        c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            AbstractC0542k.this.v();
            animator.removeListener(this);
        }
    }

    /* renamed from: androidx.transition.k$d */
    private static class d {

        /* renamed from: a, reason: collision with root package name */
        View f8439a;

        /* renamed from: b, reason: collision with root package name */
        String f8440b;

        /* renamed from: c, reason: collision with root package name */
        x f8441c;

        /* renamed from: d, reason: collision with root package name */
        WindowId f8442d;

        /* renamed from: e, reason: collision with root package name */
        AbstractC0542k f8443e;

        /* renamed from: f, reason: collision with root package name */
        Animator f8444f;

        d(View view, String str, AbstractC0542k abstractC0542k, WindowId windowId, x xVar, Animator animator) {
            this.f8439a = view;
            this.f8440b = str;
            this.f8441c = xVar;
            this.f8442d = windowId;
            this.f8443e = abstractC0542k;
            this.f8444f = animator;
        }
    }

    /* renamed from: androidx.transition.k$e */
    public static abstract class e {
    }

    /* renamed from: androidx.transition.k$f */
    public interface f {
        void a(AbstractC0542k abstractC0542k);

        void b(AbstractC0542k abstractC0542k);

        void c(AbstractC0542k abstractC0542k, boolean z5);

        void d(AbstractC0542k abstractC0542k);

        void e(AbstractC0542k abstractC0542k);

        void f(AbstractC0542k abstractC0542k, boolean z5);

        void g(AbstractC0542k abstractC0542k);
    }

    /* renamed from: androidx.transition.k$g */
    interface g {

        /* renamed from: a, reason: collision with root package name */
        public static final g f8445a = new g() { // from class: androidx.transition.m
            @Override // androidx.transition.AbstractC0542k.g
            public final void a(AbstractC0542k.f fVar, AbstractC0542k abstractC0542k, boolean z5) {
                fVar.f(abstractC0542k, z5);
            }
        };

        /* renamed from: b, reason: collision with root package name */
        public static final g f8446b = new g() { // from class: androidx.transition.n
            @Override // androidx.transition.AbstractC0542k.g
            public final void a(AbstractC0542k.f fVar, AbstractC0542k abstractC0542k, boolean z5) {
                fVar.c(abstractC0542k, z5);
            }
        };

        /* renamed from: c, reason: collision with root package name */
        public static final g f8447c = new g() { // from class: androidx.transition.o
            @Override // androidx.transition.AbstractC0542k.g
            public final void a(AbstractC0542k.f fVar, AbstractC0542k abstractC0542k, boolean z5) {
                fVar.e(abstractC0542k);
            }
        };

        /* renamed from: d, reason: collision with root package name */
        public static final g f8448d = new g() { // from class: androidx.transition.p
            @Override // androidx.transition.AbstractC0542k.g
            public final void a(AbstractC0542k.f fVar, AbstractC0542k abstractC0542k, boolean z5) {
                fVar.b(abstractC0542k);
            }
        };

        /* renamed from: e, reason: collision with root package name */
        public static final g f8449e = new g() { // from class: androidx.transition.q
            @Override // androidx.transition.AbstractC0542k.g
            public final void a(AbstractC0542k.f fVar, AbstractC0542k abstractC0542k, boolean z5) {
                fVar.g(abstractC0542k);
            }
        };

        void a(f fVar, AbstractC0542k abstractC0542k, boolean z5);
    }

    private static C2504a H() {
        C2504a c2504a = (C2504a) f8401o1.get();
        if (c2504a != null) {
            return c2504a;
        }
        C2504a c2504a2 = new C2504a();
        f8401o1.set(c2504a2);
        return c2504a2;
    }

    private static boolean R(x xVar, x xVar2, String str) {
        Object obj = xVar.f8466a.get(str);
        Object obj2 = xVar2.f8466a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    private void S(C2504a c2504a, C2504a c2504a2, SparseArray sparseArray, SparseArray sparseArray2) {
        View view;
        int size = sparseArray.size();
        for (int i5 = 0; i5 < size; i5++) {
            View view2 = (View) sparseArray.valueAt(i5);
            if (view2 != null && Q(view2) && (view = (View) sparseArray2.get(sparseArray.keyAt(i5))) != null && Q(view)) {
                x xVar = (x) c2504a.get(view2);
                x xVar2 = (x) c2504a2.get(view);
                if (xVar != null && xVar2 != null) {
                    this.f8402W0.add(xVar);
                    this.f8404X0.add(xVar2);
                    c2504a.remove(view2);
                    c2504a2.remove(view);
                }
            }
        }
    }

    private void T(C2504a c2504a, C2504a c2504a2) {
        x xVar;
        for (int size = c2504a.size() - 1; size >= 0; size--) {
            View view = (View) c2504a.h(size);
            if (view != null && Q(view) && (xVar = (x) c2504a2.remove(view)) != null && Q(xVar.f8467b)) {
                this.f8402W0.add((x) c2504a.j(size));
                this.f8404X0.add(xVar);
            }
        }
    }

    private void U(C2504a c2504a, C2504a c2504a2, y.f fVar, y.f fVar2) {
        View view;
        int q5 = fVar.q();
        for (int i5 = 0; i5 < q5; i5++) {
            View view2 = (View) fVar.s(i5);
            if (view2 != null && Q(view2) && (view = (View) fVar2.d(fVar.h(i5))) != null && Q(view)) {
                x xVar = (x) c2504a.get(view2);
                x xVar2 = (x) c2504a2.get(view);
                if (xVar != null && xVar2 != null) {
                    this.f8402W0.add(xVar);
                    this.f8404X0.add(xVar2);
                    c2504a.remove(view2);
                    c2504a2.remove(view);
                }
            }
        }
    }

    private void V(C2504a c2504a, C2504a c2504a2, C2504a c2504a3, C2504a c2504a4) {
        View view;
        int size = c2504a3.size();
        for (int i5 = 0; i5 < size; i5++) {
            View view2 = (View) c2504a3.l(i5);
            if (view2 != null && Q(view2) && (view = (View) c2504a4.get(c2504a3.h(i5))) != null && Q(view)) {
                x xVar = (x) c2504a.get(view2);
                x xVar2 = (x) c2504a2.get(view);
                if (xVar != null && xVar2 != null) {
                    this.f8402W0.add(xVar);
                    this.f8404X0.add(xVar2);
                    c2504a.remove(view2);
                    c2504a2.remove(view);
                }
            }
        }
    }

    private void W(y yVar, y yVar2) {
        C2504a c2504a = new C2504a(yVar.f8469a);
        C2504a c2504a2 = new C2504a(yVar2.f8469a);
        int i5 = 0;
        while (true) {
            int[] iArr = this.f8407Z;
            if (i5 >= iArr.length) {
                c(c2504a, c2504a2);
                return;
            }
            int i6 = iArr[i5];
            if (i6 == 1) {
                T(c2504a, c2504a2);
            } else if (i6 == 2) {
                V(c2504a, c2504a2, yVar.f8472d, yVar2.f8472d);
            } else if (i6 == 3) {
                S(c2504a, c2504a2, yVar.f8470b, yVar2.f8470b);
            } else if (i6 == 4) {
                U(c2504a, c2504a2, yVar.f8471c, yVar2.f8471c);
            }
            i5++;
        }
    }

    private void X(AbstractC0542k abstractC0542k, g gVar, boolean z5) {
        AbstractC0542k abstractC0542k2 = this.f8420f1;
        if (abstractC0542k2 != null) {
            abstractC0542k2.X(abstractC0542k, gVar, z5);
        }
        ArrayList arrayList = this.f8422g1;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int size = this.f8422g1.size();
        f[] fVarArr = this.f8406Y0;
        if (fVarArr == null) {
            fVarArr = new f[size];
        }
        this.f8406Y0 = null;
        f[] fVarArr2 = (f[]) this.f8422g1.toArray(fVarArr);
        for (int i5 = 0; i5 < size; i5++) {
            gVar.a(fVarArr2[i5], abstractC0542k, z5);
            fVarArr2[i5] = null;
        }
        this.f8406Y0 = fVarArr2;
    }

    private void c(C2504a c2504a, C2504a c2504a2) {
        for (int i5 = 0; i5 < c2504a.size(); i5++) {
            x xVar = (x) c2504a.l(i5);
            if (Q(xVar.f8467b)) {
                this.f8402W0.add(xVar);
                this.f8404X0.add(null);
            }
        }
        for (int i6 = 0; i6 < c2504a2.size(); i6++) {
            x xVar2 = (x) c2504a2.l(i6);
            if (Q(xVar2.f8467b)) {
                this.f8404X0.add(xVar2);
                this.f8402W0.add(null);
            }
        }
    }

    private static void d(y yVar, View view, x xVar) {
        yVar.f8469a.put(view, xVar);
        int id = view.getId();
        if (id >= 0) {
            if (yVar.f8470b.indexOfKey(id) >= 0) {
                yVar.f8470b.put(id, null);
            } else {
                yVar.f8470b.put(id, view);
            }
        }
        String K5 = X.K(view);
        if (K5 != null) {
            if (yVar.f8472d.containsKey(K5)) {
                yVar.f8472d.put(K5, null);
            } else {
                yVar.f8472d.put(K5, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                if (yVar.f8471c.g(itemIdAtPosition) < 0) {
                    view.setHasTransientState(true);
                    yVar.f8471c.j(itemIdAtPosition, view);
                    return;
                }
                View view2 = (View) yVar.f8471c.d(itemIdAtPosition);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                    yVar.f8471c.j(itemIdAtPosition, null);
                }
            }
        }
    }

    private void e0(Animator animator, C2504a c2504a) {
        if (animator != null) {
            animator.addListener(new b(c2504a));
            f(animator);
        }
    }

    private void h(View view, boolean z5) {
        if (view == null) {
            return;
        }
        int id = view.getId();
        ArrayList arrayList = this.f8425i;
        if (arrayList == null || !arrayList.contains(Integer.valueOf(id))) {
            ArrayList arrayList2 = this.f8427j;
            if (arrayList2 == null || !arrayList2.contains(view)) {
                ArrayList arrayList3 = this.f8429k;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    for (int i5 = 0; i5 < size; i5++) {
                        if (((Class) this.f8429k.get(i5)).isInstance(view)) {
                            return;
                        }
                    }
                }
                if (view.getParent() instanceof ViewGroup) {
                    x xVar = new x(view);
                    if (z5) {
                        k(xVar);
                    } else {
                        g(xVar);
                    }
                    xVar.f8468c.add(this);
                    j(xVar);
                    if (z5) {
                        d(this.f8435y, view, xVar);
                    } else {
                        d(this.f8403X, view, xVar);
                    }
                }
                if (view instanceof ViewGroup) {
                    ArrayList arrayList4 = this.f8432v;
                    if (arrayList4 == null || !arrayList4.contains(Integer.valueOf(id))) {
                        ArrayList arrayList5 = this.f8433w;
                        if (arrayList5 == null || !arrayList5.contains(view)) {
                            ArrayList arrayList6 = this.f8434x;
                            if (arrayList6 != null) {
                                int size2 = arrayList6.size();
                                for (int i6 = 0; i6 < size2; i6++) {
                                    if (((Class) this.f8434x.get(i6)).isInstance(view)) {
                                        return;
                                    }
                                }
                            }
                            ViewGroup viewGroup = (ViewGroup) view;
                            for (int i7 = 0; i7 < viewGroup.getChildCount(); i7++) {
                                h(viewGroup.getChildAt(i7), z5);
                            }
                        }
                    }
                }
            }
        }
    }

    x A(View view, boolean z5) {
        v vVar = this.f8405Y;
        if (vVar != null) {
            return vVar.A(view, z5);
        }
        ArrayList arrayList = z5 ? this.f8402W0 : this.f8404X0;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size) {
                i5 = -1;
                break;
            }
            x xVar = (x) arrayList.get(i5);
            if (xVar == null) {
                return null;
            }
            if (xVar.f8467b == view) {
                break;
            }
            i5++;
        }
        if (i5 >= 0) {
            return (x) (z5 ? this.f8404X0 : this.f8402W0).get(i5);
        }
        return null;
    }

    public String B() {
        return this.f8409a;
    }

    public AbstractC0538g D() {
        return this.f8430k1;
    }

    public u F() {
        return null;
    }

    public final AbstractC0542k G() {
        v vVar = this.f8405Y;
        return vVar != null ? vVar.G() : this;
    }

    public long I() {
        return this.f8411b;
    }

    public List J() {
        return this.f8417e;
    }

    public List K() {
        return this.f8421g;
    }

    public List L() {
        return this.f8423h;
    }

    public List M() {
        return this.f8419f;
    }

    public String[] N() {
        return null;
    }

    public x O(View view, boolean z5) {
        v vVar = this.f8405Y;
        if (vVar != null) {
            return vVar.O(view, z5);
        }
        return (x) (z5 ? this.f8435y : this.f8403X).f8469a.get(view);
    }

    public boolean P(x xVar, x xVar2) {
        if (xVar != null && xVar2 != null) {
            String[] N5 = N();
            if (N5 != null) {
                for (String str : N5) {
                    if (R(xVar, xVar2, str)) {
                        return true;
                    }
                }
            } else {
                Iterator it = xVar.f8466a.keySet().iterator();
                while (it.hasNext()) {
                    if (R(xVar, xVar2, (String) it.next())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    boolean Q(View view) {
        ArrayList arrayList;
        ArrayList arrayList2;
        int id = view.getId();
        ArrayList arrayList3 = this.f8425i;
        if (arrayList3 != null && arrayList3.contains(Integer.valueOf(id))) {
            return false;
        }
        ArrayList arrayList4 = this.f8427j;
        if (arrayList4 != null && arrayList4.contains(view)) {
            return false;
        }
        ArrayList arrayList5 = this.f8429k;
        if (arrayList5 != null) {
            int size = arrayList5.size();
            for (int i5 = 0; i5 < size; i5++) {
                if (((Class) this.f8429k.get(i5)).isInstance(view)) {
                    return false;
                }
            }
        }
        if (this.f8431l != null && X.K(view) != null && this.f8431l.contains(X.K(view))) {
            return false;
        }
        if ((this.f8417e.size() == 0 && this.f8419f.size() == 0 && (((arrayList = this.f8423h) == null || arrayList.isEmpty()) && ((arrayList2 = this.f8421g) == null || arrayList2.isEmpty()))) || this.f8417e.contains(Integer.valueOf(id)) || this.f8419f.contains(view)) {
            return true;
        }
        ArrayList arrayList6 = this.f8421g;
        if (arrayList6 != null && arrayList6.contains(X.K(view))) {
            return true;
        }
        if (this.f8423h != null) {
            for (int i6 = 0; i6 < this.f8423h.size(); i6++) {
                if (((Class) this.f8423h.get(i6)).isInstance(view)) {
                    return true;
                }
            }
        }
        return false;
    }

    void Y(g gVar, boolean z5) {
        X(this, gVar, z5);
    }

    public void Z(View view) {
        if (this.f8418e1) {
            return;
        }
        int size = this.f8410a1.size();
        Animator[] animatorArr = (Animator[]) this.f8410a1.toArray(this.f8412b1);
        this.f8412b1 = f8398l1;
        for (int i5 = size - 1; i5 >= 0; i5--) {
            Animator animator = animatorArr[i5];
            animatorArr[i5] = null;
            animator.pause();
        }
        this.f8412b1 = animatorArr;
        Y(g.f8448d, false);
        this.f8416d1 = true;
    }

    public AbstractC0542k a(f fVar) {
        if (this.f8422g1 == null) {
            this.f8422g1 = new ArrayList();
        }
        this.f8422g1.add(fVar);
        return this;
    }

    void a0(ViewGroup viewGroup) {
        d dVar;
        this.f8402W0 = new ArrayList();
        this.f8404X0 = new ArrayList();
        W(this.f8435y, this.f8403X);
        C2504a H5 = H();
        int size = H5.size();
        WindowId windowId = viewGroup.getWindowId();
        for (int i5 = size - 1; i5 >= 0; i5--) {
            Animator animator = (Animator) H5.h(i5);
            if (animator != null && (dVar = (d) H5.get(animator)) != null && dVar.f8439a != null && windowId.equals(dVar.f8442d)) {
                x xVar = dVar.f8441c;
                View view = dVar.f8439a;
                x O5 = O(view, true);
                x A5 = A(view, true);
                if (O5 == null && A5 == null) {
                    A5 = (x) this.f8403X.f8469a.get(view);
                }
                if ((O5 != null || A5 != null) && dVar.f8443e.P(xVar, A5)) {
                    dVar.f8443e.G().getClass();
                    if (animator.isRunning() || animator.isStarted()) {
                        animator.cancel();
                    } else {
                        H5.remove(animator);
                    }
                }
            }
        }
        u(viewGroup, this.f8435y, this.f8403X, this.f8402W0, this.f8404X0);
        f0();
    }

    public AbstractC0542k b(View view) {
        this.f8419f.add(view);
        return this;
    }

    public AbstractC0542k b0(f fVar) {
        AbstractC0542k abstractC0542k;
        ArrayList arrayList = this.f8422g1;
        if (arrayList != null) {
            if (!arrayList.remove(fVar) && (abstractC0542k = this.f8420f1) != null) {
                abstractC0542k.b0(fVar);
            }
            if (this.f8422g1.size() == 0) {
                this.f8422g1 = null;
            }
        }
        return this;
    }

    public AbstractC0542k c0(View view) {
        this.f8419f.remove(view);
        return this;
    }

    protected void cancel() {
        int size = this.f8410a1.size();
        Animator[] animatorArr = (Animator[]) this.f8410a1.toArray(this.f8412b1);
        this.f8412b1 = f8398l1;
        for (int i5 = size - 1; i5 >= 0; i5--) {
            Animator animator = animatorArr[i5];
            animatorArr[i5] = null;
            animator.cancel();
        }
        this.f8412b1 = animatorArr;
        Y(g.f8447c, false);
    }

    public void d0(View view) {
        if (this.f8416d1) {
            if (!this.f8418e1) {
                int size = this.f8410a1.size();
                Animator[] animatorArr = (Animator[]) this.f8410a1.toArray(this.f8412b1);
                this.f8412b1 = f8398l1;
                for (int i5 = size - 1; i5 >= 0; i5--) {
                    Animator animator = animatorArr[i5];
                    animatorArr[i5] = null;
                    animator.resume();
                }
                this.f8412b1 = animatorArr;
                Y(g.f8449e, false);
            }
            this.f8416d1 = false;
        }
    }

    protected void f(Animator animator) {
        if (animator == null) {
            v();
            return;
        }
        if (w() >= 0) {
            animator.setDuration(w());
        }
        if (I() >= 0) {
            animator.setStartDelay(I() + animator.getStartDelay());
        }
        if (y() != null) {
            animator.setInterpolator(y());
        }
        animator.addListener(new c());
        animator.start();
    }

    protected void f0() {
        m0();
        C2504a H5 = H();
        ArrayList arrayList = this.f8424h1;
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList.get(i5);
            i5++;
            Animator animator = (Animator) obj;
            if (H5.containsKey(animator)) {
                m0();
                e0(animator, H5);
            }
        }
        this.f8424h1.clear();
        v();
    }

    public abstract void g(x xVar);

    public AbstractC0542k g0(long j5) {
        this.f8413c = j5;
        return this;
    }

    public void h0(e eVar) {
        this.f8426i1 = eVar;
    }

    public AbstractC0542k i0(TimeInterpolator timeInterpolator) {
        this.f8415d = timeInterpolator;
        return this;
    }

    void j(x xVar) {
    }

    public void j0(AbstractC0538g abstractC0538g) {
        if (abstractC0538g == null) {
            this.f8430k1 = f8400n1;
        } else {
            this.f8430k1 = abstractC0538g;
        }
    }

    public abstract void k(x xVar);

    public void k0(u uVar) {
    }

    public AbstractC0542k l0(long j5) {
        this.f8411b = j5;
        return this;
    }

    protected void m0() {
        if (this.f8414c1 == 0) {
            Y(g.f8445a, false);
            this.f8418e1 = false;
        }
        this.f8414c1++;
    }

    String n0(String str) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(getClass().getSimpleName());
        sb.append("@");
        sb.append(Integer.toHexString(hashCode()));
        sb.append(": ");
        if (this.f8413c != -1) {
            sb.append("dur(");
            sb.append(this.f8413c);
            sb.append(") ");
        }
        if (this.f8411b != -1) {
            sb.append("dly(");
            sb.append(this.f8411b);
            sb.append(") ");
        }
        if (this.f8415d != null) {
            sb.append("interp(");
            sb.append(this.f8415d);
            sb.append(") ");
        }
        if (this.f8417e.size() > 0 || this.f8419f.size() > 0) {
            sb.append("tgts(");
            if (this.f8417e.size() > 0) {
                for (int i5 = 0; i5 < this.f8417e.size(); i5++) {
                    if (i5 > 0) {
                        sb.append(", ");
                    }
                    sb.append(this.f8417e.get(i5));
                }
            }
            if (this.f8419f.size() > 0) {
                for (int i6 = 0; i6 < this.f8419f.size(); i6++) {
                    if (i6 > 0) {
                        sb.append(", ");
                    }
                    sb.append(this.f8419f.get(i6));
                }
            }
            sb.append(")");
        }
        return sb.toString();
    }

    void p(ViewGroup viewGroup, boolean z5) {
        ArrayList arrayList;
        ArrayList arrayList2;
        C2504a c2504a;
        q(z5);
        if ((this.f8417e.size() > 0 || this.f8419f.size() > 0) && (((arrayList = this.f8421g) == null || arrayList.isEmpty()) && ((arrayList2 = this.f8423h) == null || arrayList2.isEmpty()))) {
            for (int i5 = 0; i5 < this.f8417e.size(); i5++) {
                View findViewById = viewGroup.findViewById(((Integer) this.f8417e.get(i5)).intValue());
                if (findViewById != null) {
                    x xVar = new x(findViewById);
                    if (z5) {
                        k(xVar);
                    } else {
                        g(xVar);
                    }
                    xVar.f8468c.add(this);
                    j(xVar);
                    if (z5) {
                        d(this.f8435y, findViewById, xVar);
                    } else {
                        d(this.f8403X, findViewById, xVar);
                    }
                }
            }
            for (int i6 = 0; i6 < this.f8419f.size(); i6++) {
                View view = (View) this.f8419f.get(i6);
                x xVar2 = new x(view);
                if (z5) {
                    k(xVar2);
                } else {
                    g(xVar2);
                }
                xVar2.f8468c.add(this);
                j(xVar2);
                if (z5) {
                    d(this.f8435y, view, xVar2);
                } else {
                    d(this.f8403X, view, xVar2);
                }
            }
        } else {
            h(viewGroup, z5);
        }
        if (z5 || (c2504a = this.f8428j1) == null) {
            return;
        }
        int size = c2504a.size();
        ArrayList arrayList3 = new ArrayList(size);
        for (int i7 = 0; i7 < size; i7++) {
            arrayList3.add((View) this.f8435y.f8472d.remove((String) this.f8428j1.h(i7)));
        }
        for (int i8 = 0; i8 < size; i8++) {
            View view2 = (View) arrayList3.get(i8);
            if (view2 != null) {
                this.f8435y.f8472d.put((String) this.f8428j1.l(i8), view2);
            }
        }
    }

    void q(boolean z5) {
        if (z5) {
            this.f8435y.f8469a.clear();
            this.f8435y.f8470b.clear();
            this.f8435y.f8471c.b();
        } else {
            this.f8403X.f8469a.clear();
            this.f8403X.f8470b.clear();
            this.f8403X.f8471c.b();
        }
    }

    @Override // 
    /* renamed from: s */
    public AbstractC0542k clone() {
        try {
            AbstractC0542k abstractC0542k = (AbstractC0542k) super.clone();
            abstractC0542k.f8424h1 = new ArrayList();
            abstractC0542k.f8435y = new y();
            abstractC0542k.f8403X = new y();
            abstractC0542k.f8402W0 = null;
            abstractC0542k.f8404X0 = null;
            abstractC0542k.f8420f1 = this;
            abstractC0542k.f8422g1 = null;
            return abstractC0542k;
        } catch (CloneNotSupportedException e5) {
            throw new RuntimeException(e5);
        }
    }

    public Animator t(ViewGroup viewGroup, x xVar, x xVar2) {
        return null;
    }

    public String toString() {
        return n0("");
    }

    void u(ViewGroup viewGroup, y yVar, y yVar2, ArrayList arrayList, ArrayList arrayList2) {
        View view;
        Animator animator;
        x xVar;
        View view2;
        Animator animator2;
        C2504a H5 = H();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        G().getClass();
        for (int i5 = 0; i5 < size; i5++) {
            x xVar2 = (x) arrayList.get(i5);
            x xVar3 = (x) arrayList2.get(i5);
            if (xVar2 != null && !xVar2.f8468c.contains(this)) {
                xVar2 = null;
            }
            if (xVar3 != null && !xVar3.f8468c.contains(this)) {
                xVar3 = null;
            }
            if ((xVar2 != null || xVar3 != null) && (xVar2 == null || xVar3 == null || P(xVar2, xVar3))) {
                Animator t5 = t(viewGroup, xVar2, xVar3);
                if (t5 != null) {
                    if (xVar3 != null) {
                        View view3 = xVar3.f8467b;
                        String[] N5 = N();
                        if (N5 != null && N5.length > 0) {
                            xVar = new x(view3);
                            x xVar4 = (x) yVar2.f8469a.get(view3);
                            if (xVar4 != null) {
                                int i6 = 0;
                                while (i6 < N5.length) {
                                    Map map = xVar.f8466a;
                                    String[] strArr = N5;
                                    String str = strArr[i6];
                                    map.put(str, xVar4.f8466a.get(str));
                                    i6++;
                                    N5 = strArr;
                                }
                            }
                            int size2 = H5.size();
                            int i7 = 0;
                            while (true) {
                                if (i7 >= size2) {
                                    view2 = view3;
                                    animator2 = t5;
                                    break;
                                }
                                d dVar = (d) H5.get((Animator) H5.h(i7));
                                if (dVar.f8441c != null && dVar.f8439a == view3) {
                                    view2 = view3;
                                    if (dVar.f8440b.equals(B()) && dVar.f8441c.equals(xVar)) {
                                        animator2 = null;
                                        break;
                                    }
                                } else {
                                    view2 = view3;
                                }
                                i7++;
                                view3 = view2;
                            }
                        } else {
                            view2 = view3;
                            animator2 = t5;
                            xVar = null;
                        }
                        animator = animator2;
                        view = view2;
                    } else {
                        view = xVar2.f8467b;
                        animator = t5;
                        xVar = null;
                    }
                    if (animator != null) {
                        H5.put(animator, new d(view, B(), this, viewGroup.getWindowId(), xVar, animator));
                        this.f8424h1.add(animator);
                    }
                }
            }
        }
        if (sparseIntArray.size() != 0) {
            for (int i8 = 0; i8 < sparseIntArray.size(); i8++) {
                d dVar2 = (d) H5.get((Animator) this.f8424h1.get(sparseIntArray.keyAt(i8)));
                dVar2.f8444f.setStartDelay((sparseIntArray.valueAt(i8) - Long.MAX_VALUE) + dVar2.f8444f.getStartDelay());
            }
        }
    }

    protected void v() {
        int i5 = this.f8414c1 - 1;
        this.f8414c1 = i5;
        if (i5 == 0) {
            Y(g.f8446b, false);
            for (int i6 = 0; i6 < this.f8435y.f8471c.q(); i6++) {
                View view = (View) this.f8435y.f8471c.s(i6);
                if (view != null) {
                    view.setHasTransientState(false);
                }
            }
            for (int i7 = 0; i7 < this.f8403X.f8471c.q(); i7++) {
                View view2 = (View) this.f8403X.f8471c.s(i7);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                }
            }
            this.f8418e1 = true;
        }
    }

    public long w() {
        return this.f8413c;
    }

    public e x() {
        return this.f8426i1;
    }

    public TimeInterpolator y() {
        return this.f8415d;
    }
}
