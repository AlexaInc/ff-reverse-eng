package androidx.fragment.app;

import R.d;
import W.AbstractC0357c0;
import W.J;
import W.X;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.fragment.app.F;
import androidx.fragment.app.i;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import y.C2504a;

/* renamed from: androidx.fragment.app.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class C0498b extends F {

    /* renamed from: androidx.fragment.app.b$a */
    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f7102a;

        static {
            int[] iArr = new int[F.e.c.values().length];
            f7102a = iArr;
            try {
                iArr[F.e.c.GONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7102a[F.e.c.INVISIBLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f7102a[F.e.c.REMOVED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f7102a[F.e.c.VISIBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: androidx.fragment.app.b$b, reason: collision with other inner class name */
    class RunnableC0104b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f7103a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ F.e f7104b;

        RunnableC0104b(List list, F.e eVar) {
            this.f7103a = list;
            this.f7104b = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f7103a.contains(this.f7104b)) {
                this.f7103a.remove(this.f7104b);
                C0498b.this.s(this.f7104b);
            }
        }
    }

    /* renamed from: androidx.fragment.app.b$c */
    class c extends AnimatorListenerAdapter {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ ViewGroup f7106a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f7107b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f7108c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ F.e f7109d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ k f7110e;

        c(ViewGroup viewGroup, View view, boolean z5, F.e eVar, k kVar) {
            this.f7106a = viewGroup;
            this.f7107b = view;
            this.f7108c = z5;
            this.f7109d = eVar;
            this.f7110e = kVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f7106a.endViewTransition(this.f7107b);
            if (this.f7108c) {
                this.f7109d.e().a(this.f7107b);
            }
            this.f7110e.a();
            if (FragmentManager.F0(2)) {
                Log.v("FragmentManager", "Animator from operation " + this.f7109d + " has ended.");
            }
        }
    }

    /* renamed from: androidx.fragment.app.b$d */
    class d implements d.a {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Animator f7112a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ F.e f7113b;

        d(Animator animator, F.e eVar) {
            this.f7112a = animator;
            this.f7113b = eVar;
        }

        @Override // R.d.a
        public void a() {
            this.f7112a.end();
            if (FragmentManager.F0(2)) {
                Log.v("FragmentManager", "Animator from operation " + this.f7113b + " has been canceled.");
            }
        }
    }

    /* renamed from: androidx.fragment.app.b$e */
    class e implements Animation.AnimationListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ F.e f7115a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ ViewGroup f7116b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f7117c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ k f7118d;

        /* renamed from: androidx.fragment.app.b$e$a */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                e eVar = e.this;
                eVar.f7116b.endViewTransition(eVar.f7117c);
                e.this.f7118d.a();
            }
        }

        e(F.e eVar, ViewGroup viewGroup, View view, k kVar) {
            this.f7115a = eVar;
            this.f7116b = viewGroup;
            this.f7117c = view;
            this.f7118d = kVar;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            this.f7116b.post(new a());
            if (FragmentManager.F0(2)) {
                Log.v("FragmentManager", "Animation from operation " + this.f7115a + " has ended.");
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            if (FragmentManager.F0(2)) {
                Log.v("FragmentManager", "Animation from operation " + this.f7115a + " has reached onAnimationStart.");
            }
        }
    }

    /* renamed from: androidx.fragment.app.b$f */
    class f implements d.a {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f7121a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ ViewGroup f7122b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ k f7123c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ F.e f7124d;

        f(View view, ViewGroup viewGroup, k kVar, F.e eVar) {
            this.f7121a = view;
            this.f7122b = viewGroup;
            this.f7123c = kVar;
            this.f7124d = eVar;
        }

        @Override // R.d.a
        public void a() {
            this.f7121a.clearAnimation();
            this.f7122b.endViewTransition(this.f7121a);
            this.f7123c.a();
            if (FragmentManager.F0(2)) {
                Log.v("FragmentManager", "Animation from operation " + this.f7124d + " has been cancelled.");
            }
        }
    }

    /* renamed from: androidx.fragment.app.b$g */
    class g implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ F.e f7126a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ F.e f7127b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f7128c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ C2504a f7129d;

        g(F.e eVar, F.e eVar2, boolean z5, C2504a c2504a) {
            this.f7126a = eVar;
            this.f7127b = eVar2;
            this.f7128c = z5;
            this.f7129d = c2504a;
        }

        @Override // java.lang.Runnable
        public void run() {
            A.a(this.f7126a.f(), this.f7127b.f(), this.f7128c, this.f7129d, false);
        }
    }

    /* renamed from: androidx.fragment.app.b$h */
    class h implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ C f7131a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f7132b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ Rect f7133c;

        h(C c5, View view, Rect rect) {
            this.f7131a = c5;
            this.f7132b = view;
            this.f7133c = rect;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f7131a.h(this.f7132b, this.f7133c);
        }
    }

    /* renamed from: androidx.fragment.app.b$i */
    class i implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ ArrayList f7135a;

        i(ArrayList arrayList) {
            this.f7135a = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            A.d(this.f7135a, 4);
        }
    }

    /* renamed from: androidx.fragment.app.b$j */
    class j implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ m f7137a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ F.e f7138b;

        j(m mVar, F.e eVar) {
            this.f7137a = mVar;
            this.f7138b = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f7137a.a();
            if (FragmentManager.F0(2)) {
                Log.v("FragmentManager", "Transition for operation " + this.f7138b + "has completed");
            }
        }
    }

    /* renamed from: androidx.fragment.app.b$k */
    private static class k extends l {

        /* renamed from: c, reason: collision with root package name */
        private boolean f7140c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f7141d;

        /* renamed from: e, reason: collision with root package name */
        private i.a f7142e;

        k(F.e eVar, R.d dVar, boolean z5) {
            super(eVar, dVar);
            this.f7141d = false;
            this.f7140c = z5;
        }

        i.a e(Context context) {
            if (this.f7141d) {
                return this.f7142e;
            }
            i.a b5 = androidx.fragment.app.i.b(context, b().f(), b().e() == F.e.c.VISIBLE, this.f7140c);
            this.f7142e = b5;
            this.f7141d = true;
            return b5;
        }
    }

    /* renamed from: androidx.fragment.app.b$l */
    private static class l {

        /* renamed from: a, reason: collision with root package name */
        private final F.e f7143a;

        /* renamed from: b, reason: collision with root package name */
        private final R.d f7144b;

        l(F.e eVar, R.d dVar) {
            this.f7143a = eVar;
            this.f7144b = dVar;
        }

        void a() {
            this.f7143a.d(this.f7144b);
        }

        F.e b() {
            return this.f7143a;
        }

        R.d c() {
            return this.f7144b;
        }

        boolean d() {
            F.e.c c5 = F.e.c.c(this.f7143a.f().f6954l1);
            F.e.c e5 = this.f7143a.e();
            if (c5 == e5) {
                return true;
            }
            F.e.c cVar = F.e.c.VISIBLE;
            return (c5 == cVar || e5 == cVar) ? false : true;
        }
    }

    /* renamed from: androidx.fragment.app.b$m */
    private static class m extends l {

        /* renamed from: c, reason: collision with root package name */
        private final Object f7145c;

        /* renamed from: d, reason: collision with root package name */
        private final boolean f7146d;

        /* renamed from: e, reason: collision with root package name */
        private final Object f7147e;

        m(F.e eVar, R.d dVar, boolean z5, boolean z6) {
            super(eVar, dVar);
            if (eVar.e() == F.e.c.VISIBLE) {
                this.f7145c = z5 ? eVar.f().M() : eVar.f().w();
                this.f7146d = z5 ? eVar.f().p() : eVar.f().o();
            } else {
                this.f7145c = z5 ? eVar.f().P() : eVar.f().z();
                this.f7146d = true;
            }
            if (!z6) {
                this.f7147e = null;
            } else if (z5) {
                this.f7147e = eVar.f().R();
            } else {
                this.f7147e = eVar.f().Q();
            }
        }

        private C f(Object obj) {
            if (obj == null) {
                return null;
            }
            C c5 = A.f6842a;
            if (c5 != null && c5.e(obj)) {
                return c5;
            }
            C c6 = A.f6843b;
            if (c6 != null && c6.e(obj)) {
                return c6;
            }
            throw new IllegalArgumentException("Transition " + obj + " for fragment " + b().f() + " is not a valid framework Transition or AndroidX Transition");
        }

        C e() {
            C f5 = f(this.f7145c);
            C f6 = f(this.f7147e);
            if (f5 == null || f6 == null || f5 == f6) {
                return f5 != null ? f5 : f6;
            }
            throw new IllegalArgumentException("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + b().f() + " returned Transition " + this.f7145c + " which uses a different Transition  type than its shared element transition " + this.f7147e);
        }

        public Object g() {
            return this.f7147e;
        }

        Object h() {
            return this.f7145c;
        }

        public boolean i() {
            return this.f7147e != null;
        }

        boolean j() {
            return this.f7146d;
        }
    }

    C0498b(ViewGroup viewGroup) {
        super(viewGroup);
    }

    private void w(List list, List list2, boolean z5, Map map) {
        F.e eVar;
        k kVar;
        View view;
        ViewGroup m5 = m();
        Context context = m5.getContext();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        int i5 = 0;
        boolean z6 = false;
        while (it.hasNext()) {
            k kVar2 = (k) it.next();
            if (kVar2.d()) {
                kVar2.a();
            } else {
                i.a e5 = kVar2.e(context);
                if (e5 == null) {
                    kVar2.a();
                } else {
                    Animator animator = e5.f7181b;
                    if (animator == null) {
                        arrayList.add(kVar2);
                    } else {
                        F.e b5 = kVar2.b();
                        Fragment f5 = b5.f();
                        if (Boolean.TRUE.equals(map.get(b5))) {
                            if (FragmentManager.F0(2)) {
                                Log.v("FragmentManager", "Ignoring Animator set on " + f5 + " as this Fragment was involved in a Transition.");
                            }
                            kVar2.a();
                        } else {
                            boolean z7 = b5.e() == F.e.c.GONE;
                            if (z7) {
                                list2.remove(b5);
                            }
                            View view2 = f5.f6954l1;
                            m5.startViewTransition(view2);
                            ViewGroup viewGroup = m5;
                            m5 = viewGroup;
                            animator.addListener(new c(viewGroup, view2, z7, b5, kVar2));
                            animator.setTarget(view2);
                            animator.start();
                            if (FragmentManager.F0(2)) {
                                Log.v("FragmentManager", "Animator from operation " + b5 + " has started.");
                            }
                            kVar2.c().b(new d(animator, b5));
                            z6 = true;
                        }
                    }
                }
            }
        }
        int size = arrayList.size();
        while (i5 < size) {
            Object obj = arrayList.get(i5);
            i5++;
            k kVar3 = (k) obj;
            F.e b6 = kVar3.b();
            Fragment f6 = b6.f();
            if (z5) {
                if (FragmentManager.F0(2)) {
                    Log.v("FragmentManager", "Ignoring Animation set on " + f6 + " as Animations cannot run alongside Transitions.");
                }
                kVar3.a();
            } else if (z6) {
                if (FragmentManager.F0(2)) {
                    Log.v("FragmentManager", "Ignoring Animation set on " + f6 + " as Animations cannot run alongside Animators.");
                }
                kVar3.a();
            } else {
                View view3 = f6.f6954l1;
                Animation animation = (Animation) V.g.g(((i.a) V.g.g(kVar3.e(context))).f7180a);
                if (b6.e() != F.e.c.REMOVED) {
                    view3.startAnimation(animation);
                    kVar3.a();
                    eVar = b6;
                    kVar = kVar3;
                    view = view3;
                } else {
                    m5.startViewTransition(view3);
                    i.b bVar = new i.b(animation, m5, view3);
                    eVar = b6;
                    kVar = kVar3;
                    view = view3;
                    bVar.setAnimationListener(new e(eVar, m5, view, kVar));
                    view.startAnimation(bVar);
                    if (FragmentManager.F0(2)) {
                        Log.v("FragmentManager", "Animation from operation " + eVar + " has started.");
                    }
                }
                kVar.c().b(new f(view, m5, kVar, eVar));
            }
        }
    }

    private Map x(List list, List list2, boolean z5, F.e eVar, F.e eVar2) {
        String str;
        ArrayList arrayList;
        String str2;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        Object obj;
        Rect rect;
        String str3;
        View view;
        View view2;
        Object obj2;
        Object obj3;
        F.e eVar3;
        View view3;
        Rect rect2;
        ArrayList arrayList5;
        C2504a c2504a;
        View view4;
        ArrayList arrayList6;
        int i5;
        View view5;
        boolean z6 = z5;
        HashMap hashMap = new HashMap();
        Iterator it = list.iterator();
        C c5 = null;
        while (it.hasNext()) {
            m mVar = (m) it.next();
            if (!mVar.d()) {
                C e5 = mVar.e();
                if (c5 == null) {
                    c5 = e5;
                } else if (e5 != null && c5 != e5) {
                    throw new IllegalArgumentException("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + mVar.b().f() + " returned Transition " + mVar.h() + " which uses a different Transition  type than other Fragments.");
                }
            }
        }
        if (c5 == null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                m mVar2 = (m) it2.next();
                hashMap.put(mVar2.b(), Boolean.FALSE);
                mVar2.a();
            }
        } else {
            View view6 = new View(m().getContext());
            Rect rect3 = new Rect();
            ArrayList arrayList7 = new ArrayList();
            ArrayList arrayList8 = new ArrayList();
            C2504a c2504a2 = new C2504a();
            Iterator it3 = list.iterator();
            Object obj4 = null;
            View view7 = null;
            boolean z7 = false;
            while (true) {
                str = "FragmentManager";
                if (!it3.hasNext()) {
                    break;
                }
                m mVar3 = (m) it3.next();
                if (!mVar3.i() || eVar == null || eVar2 == null) {
                    view3 = view6;
                    rect2 = rect3;
                    arrayList5 = arrayList7;
                    c2504a = c2504a2;
                    view4 = view7;
                    arrayList6 = arrayList8;
                } else {
                    Object u5 = c5.u(c5.f(mVar3.g()));
                    ArrayList S5 = eVar2.f().S();
                    ArrayList S6 = eVar.f().S();
                    ArrayList T5 = eVar.f().T();
                    int i6 = 0;
                    while (i6 < T5.size()) {
                        int indexOf = S5.indexOf(T5.get(i6));
                        ArrayList arrayList9 = T5;
                        if (indexOf != -1) {
                            S5.set(indexOf, (String) S6.get(i6));
                        }
                        i6++;
                        T5 = arrayList9;
                    }
                    ArrayList T6 = eVar2.f().T();
                    if (z6) {
                        eVar.f().x();
                        eVar2.f().A();
                    } else {
                        eVar.f().A();
                        eVar2.f().x();
                    }
                    int i7 = 0;
                    for (int size = S5.size(); i7 < size; size = size) {
                        c2504a2.put((String) S5.get(i7), (String) T6.get(i7));
                        i7++;
                    }
                    if (FragmentManager.F0(2)) {
                        Log.v("FragmentManager", ">>> entering view names <<<");
                        int i8 = 0;
                        for (int size2 = T6.size(); i8 < size2; size2 = size2) {
                            Object obj5 = T6.get(i8);
                            Log.v("FragmentManager", "Name: " + ((String) obj5));
                            i8++;
                        }
                        Log.v("FragmentManager", ">>> exiting view names <<<");
                        int i9 = 0;
                        for (int size3 = S5.size(); i9 < size3; size3 = size3) {
                            Object obj6 = S5.get(i9);
                            Log.v("FragmentManager", "Name: " + ((String) obj6));
                            i9++;
                        }
                    }
                    C2504a c2504a3 = new C2504a();
                    u(c2504a3, eVar.f().f6954l1);
                    c2504a3.p(S5);
                    c2504a2.p(c2504a3.keySet());
                    C2504a c2504a4 = new C2504a();
                    u(c2504a4, eVar2.f().f6954l1);
                    c2504a4.p(T6);
                    c2504a4.p(c2504a2.values());
                    A.c(c2504a2, c2504a4);
                    v(c2504a3, c2504a2.keySet());
                    v(c2504a4, c2504a2.values());
                    if (c2504a2.isEmpty()) {
                        arrayList7.clear();
                        arrayList8.clear();
                        view3 = view6;
                        rect2 = rect3;
                        arrayList5 = arrayList7;
                        c2504a = c2504a2;
                        arrayList6 = arrayList8;
                        obj4 = null;
                        z6 = z5;
                        arrayList7 = arrayList5;
                        arrayList8 = arrayList6;
                        c2504a2 = c2504a;
                        rect3 = rect2;
                        view6 = view3;
                    } else {
                        c2504a = c2504a2;
                        A.a(eVar2.f(), eVar.f(), z6, c2504a3, true);
                        view4 = view7;
                        J.a(m(), new g(eVar2, eVar, z6, c2504a4));
                        arrayList7.addAll(c2504a3.values());
                        if (S5.isEmpty()) {
                            i5 = 0;
                        } else {
                            i5 = 0;
                            View view8 = (View) c2504a3.get((String) S5.get(0));
                            c5.p(u5, view8);
                            view4 = view8;
                        }
                        arrayList8.addAll(c2504a4.values());
                        if (!T6.isEmpty() && (view5 = (View) c2504a4.get((String) T6.get(i5))) != null) {
                            J.a(m(), new h(c5, view5, rect3));
                            z7 = true;
                        }
                        c5.s(u5, view6, arrayList7);
                        rect2 = rect3;
                        ArrayList arrayList10 = arrayList7;
                        view3 = view6;
                        c5.n(u5, null, null, null, null, u5, arrayList8);
                        arrayList6 = arrayList8;
                        Boolean bool = Boolean.TRUE;
                        hashMap.put(eVar, bool);
                        hashMap.put(eVar2, bool);
                        arrayList5 = arrayList10;
                        obj4 = u5;
                    }
                }
                view7 = view4;
                z6 = z5;
                arrayList7 = arrayList5;
                arrayList8 = arrayList6;
                c2504a2 = c2504a;
                rect3 = rect2;
                view6 = view3;
            }
            F.e eVar4 = eVar;
            F.e eVar5 = eVar2;
            View view9 = view6;
            ArrayList arrayList11 = arrayList7;
            C2504a c2504a5 = c2504a2;
            View view10 = view7;
            Rect rect4 = rect3;
            ArrayList arrayList12 = arrayList8;
            ArrayList arrayList13 = new ArrayList();
            Iterator it4 = list.iterator();
            Object obj7 = null;
            Object obj8 = null;
            while (it4.hasNext()) {
                m mVar4 = (m) it4.next();
                if (mVar4.d()) {
                    hashMap.put(mVar4.b(), Boolean.FALSE);
                    mVar4.a();
                } else {
                    Object f5 = c5.f(mVar4.h());
                    F.e b5 = mVar4.b();
                    boolean z8 = obj4 != null && (b5 == eVar4 || b5 == eVar5);
                    if (f5 == null) {
                        if (!z8) {
                            hashMap.put(b5, Boolean.FALSE);
                            mVar4.a();
                        }
                        str3 = str;
                        view = view9;
                        arrayList4 = arrayList11;
                        arrayList2 = arrayList12;
                        rect = rect4;
                        arrayList3 = arrayList13;
                        view2 = view10;
                    } else {
                        Rect rect5 = rect4;
                        ArrayList arrayList14 = new ArrayList();
                        ArrayList arrayList15 = arrayList13;
                        t(arrayList14, b5.f().f6954l1);
                        if (z8) {
                            if (b5 == eVar4) {
                                arrayList14.removeAll(arrayList11);
                            } else {
                                arrayList14.removeAll(arrayList12);
                            }
                        }
                        if (arrayList14.isEmpty()) {
                            c5.a(f5, view9);
                            str3 = str;
                            view = view9;
                            arrayList2 = arrayList12;
                            obj3 = obj7;
                            obj2 = obj8;
                            eVar3 = b5;
                            view2 = view10;
                            arrayList3 = arrayList15;
                            arrayList4 = arrayList11;
                            obj = f5;
                            rect = rect5;
                        } else {
                            c5.b(f5, arrayList14);
                            arrayList2 = arrayList12;
                            String str4 = str;
                            arrayList3 = arrayList15;
                            arrayList4 = arrayList11;
                            obj = f5;
                            rect = rect5;
                            str3 = str4;
                            view = view9;
                            view2 = view10;
                            obj2 = obj8;
                            obj3 = obj7;
                            c5.n(obj, f5, arrayList14, null, null, null, null);
                            if (b5.e() == F.e.c.GONE) {
                                eVar3 = b5;
                                list2.remove(eVar3);
                                ArrayList arrayList16 = new ArrayList(arrayList14);
                                arrayList16.remove(eVar3.f().f6954l1);
                                c5.m(obj, eVar3.f().f6954l1, arrayList16);
                                J.a(m(), new i(arrayList14));
                            } else {
                                eVar3 = b5;
                            }
                        }
                        if (eVar3.e() == F.e.c.VISIBLE) {
                            arrayList3.addAll(arrayList14);
                            if (z7) {
                                c5.o(obj, rect);
                            }
                        } else {
                            c5.p(obj, view2);
                        }
                        hashMap.put(eVar3, Boolean.TRUE);
                        if (mVar4.j()) {
                            obj3 = c5.k(obj3, obj, null);
                        } else {
                            obj2 = c5.k(obj2, obj, null);
                        }
                        obj7 = obj3;
                        obj8 = obj2;
                    }
                    arrayList11 = arrayList4;
                    eVar4 = eVar;
                    eVar5 = eVar2;
                    rect4 = rect;
                    arrayList13 = arrayList3;
                    view10 = view2;
                    view9 = view;
                    str = str3;
                    arrayList12 = arrayList2;
                }
            }
            String str5 = str;
            ArrayList arrayList17 = arrayList11;
            ArrayList arrayList18 = arrayList12;
            ArrayList arrayList19 = arrayList13;
            Object j5 = c5.j(obj7, obj8, obj4);
            if (j5 != null) {
                Iterator it5 = list.iterator();
                while (it5.hasNext()) {
                    m mVar5 = (m) it5.next();
                    if (!mVar5.d()) {
                        Object h5 = mVar5.h();
                        F.e b6 = mVar5.b();
                        boolean z9 = obj4 != null && (b6 == eVar || b6 == eVar2);
                        if (h5 == null && !z9) {
                            str2 = str5;
                        } else if (X.T(m())) {
                            str2 = str5;
                            c5.q(mVar5.b().f(), j5, mVar5.c(), new j(mVar5, b6));
                        } else {
                            if (FragmentManager.F0(2)) {
                                str2 = str5;
                                Log.v(str2, "SpecialEffectsController: Container " + m() + " has not been laid out. Completing operation " + b6);
                            } else {
                                str2 = str5;
                            }
                            mVar5.a();
                        }
                        str5 = str2;
                    }
                }
                String str6 = str5;
                if (X.T(m())) {
                    A.d(arrayList19, 4);
                    ArrayList l5 = c5.l(arrayList18);
                    if (FragmentManager.F0(2)) {
                        Log.v(str6, ">>>>> Beginning transition <<<<<");
                        Log.v(str6, ">>>>> SharedElementFirstOutViews <<<<<");
                        int size4 = arrayList17.size();
                        int i10 = 0;
                        while (i10 < size4) {
                            Object obj9 = arrayList17.get(i10);
                            i10++;
                            View view11 = (View) obj9;
                            Log.v(str6, "View: " + view11 + " Name: " + X.K(view11));
                        }
                        arrayList = arrayList17;
                        Log.v(str6, ">>>>> SharedElementLastInViews <<<<<");
                        int size5 = arrayList18.size();
                        int i11 = 0;
                        while (i11 < size5) {
                            Object obj10 = arrayList18.get(i11);
                            i11++;
                            View view12 = (View) obj10;
                            Log.v(str6, "View: " + view12 + " Name: " + X.K(view12));
                        }
                    } else {
                        arrayList = arrayList17;
                    }
                    c5.c(m(), j5);
                    ArrayList arrayList20 = arrayList;
                    c5.r(m(), arrayList20, arrayList18, l5, c2504a5);
                    A.d(arrayList19, 0);
                    c5.t(obj4, arrayList20, arrayList18);
                    return hashMap;
                }
            }
        }
        return hashMap;
    }

    private void y(List list) {
        Fragment f5 = ((F.e) list.get(list.size() - 1)).f();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            F.e eVar = (F.e) it.next();
            eVar.f().f6957o1.f6992c = f5.f6957o1.f6992c;
            eVar.f().f6957o1.f6993d = f5.f6957o1.f6993d;
            eVar.f().f6957o1.f6994e = f5.f6957o1.f6994e;
            eVar.f().f6957o1.f6995f = f5.f6957o1.f6995f;
        }
    }

    @Override // androidx.fragment.app.F
    void f(List list, boolean z5) {
        int i5;
        Iterator it = list.iterator();
        F.e eVar = null;
        F.e eVar2 = null;
        while (it.hasNext()) {
            F.e eVar3 = (F.e) it.next();
            F.e.c c5 = F.e.c.c(eVar3.f().f6954l1);
            int i6 = a.f7102a[eVar3.e().ordinal()];
            if (i6 == 1 || i6 == 2 || i6 == 3) {
                if (c5 == F.e.c.VISIBLE && eVar == null) {
                    eVar = eVar3;
                }
            } else if (i6 == 4 && c5 != F.e.c.VISIBLE) {
                eVar2 = eVar3;
            }
        }
        if (FragmentManager.F0(2)) {
            Log.v("FragmentManager", "Executing operations from " + eVar + " to " + eVar2);
        }
        List arrayList = new ArrayList();
        List arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList(list);
        y(list);
        Iterator it2 = list.iterator();
        while (true) {
            i5 = 0;
            r11 = false;
            boolean z6 = false;
            if (!it2.hasNext()) {
                break;
            }
            F.e eVar4 = (F.e) it2.next();
            R.d dVar = new R.d();
            eVar4.j(dVar);
            arrayList.add(new k(eVar4, dVar, z5));
            R.d dVar2 = new R.d();
            eVar4.j(dVar2);
            if (z5) {
                if (eVar4 != eVar) {
                    arrayList2.add(new m(eVar4, dVar2, z5, z6));
                    eVar4.a(new RunnableC0104b(arrayList3, eVar4));
                }
                z6 = true;
                arrayList2.add(new m(eVar4, dVar2, z5, z6));
                eVar4.a(new RunnableC0104b(arrayList3, eVar4));
            } else {
                if (eVar4 != eVar2) {
                    arrayList2.add(new m(eVar4, dVar2, z5, z6));
                    eVar4.a(new RunnableC0104b(arrayList3, eVar4));
                }
                z6 = true;
                arrayList2.add(new m(eVar4, dVar2, z5, z6));
                eVar4.a(new RunnableC0104b(arrayList3, eVar4));
            }
        }
        Map x5 = x(arrayList2, arrayList3, z5, eVar, eVar2);
        w(arrayList, arrayList3, x5.containsValue(Boolean.TRUE), x5);
        int size = arrayList3.size();
        while (i5 < size) {
            Object obj = arrayList3.get(i5);
            i5++;
            s((F.e) obj);
        }
        arrayList3.clear();
        if (FragmentManager.F0(2)) {
            Log.v("FragmentManager", "Completed executing operations from " + eVar + " to " + eVar2);
        }
    }

    void s(F.e eVar) {
        eVar.e().a(eVar.f().f6954l1);
    }

    void t(ArrayList arrayList, View view) {
        if (!(view instanceof ViewGroup)) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(view);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (AbstractC0357c0.c(viewGroup)) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(viewGroup);
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = viewGroup.getChildAt(i5);
            if (childAt.getVisibility() == 0) {
                t(arrayList, childAt);
            }
        }
    }

    void u(Map map, View view) {
        String K5 = X.K(view);
        if (K5 != null) {
            map.put(K5, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = viewGroup.getChildAt(i5);
                if (childAt.getVisibility() == 0) {
                    u(map, childAt);
                }
            }
        }
    }

    void v(C2504a c2504a, Collection collection) {
        Iterator it = c2504a.entrySet().iterator();
        while (it.hasNext()) {
            if (!collection.contains(X.K((View) ((Map.Entry) it.next()).getValue()))) {
                it.remove();
            }
        }
    }
}
