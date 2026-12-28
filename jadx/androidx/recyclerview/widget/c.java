package androidx.recyclerview.widget;

import W.X;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class c extends n {

    /* renamed from: s, reason: collision with root package name */
    private static TimeInterpolator f8036s;

    /* renamed from: h, reason: collision with root package name */
    private ArrayList f8037h = new ArrayList();

    /* renamed from: i, reason: collision with root package name */
    private ArrayList f8038i = new ArrayList();

    /* renamed from: j, reason: collision with root package name */
    private ArrayList f8039j = new ArrayList();

    /* renamed from: k, reason: collision with root package name */
    private ArrayList f8040k = new ArrayList();

    /* renamed from: l, reason: collision with root package name */
    ArrayList f8041l = new ArrayList();

    /* renamed from: m, reason: collision with root package name */
    ArrayList f8042m = new ArrayList();

    /* renamed from: n, reason: collision with root package name */
    ArrayList f8043n = new ArrayList();

    /* renamed from: o, reason: collision with root package name */
    ArrayList f8044o = new ArrayList();

    /* renamed from: p, reason: collision with root package name */
    ArrayList f8045p = new ArrayList();

    /* renamed from: q, reason: collision with root package name */
    ArrayList f8046q = new ArrayList();

    /* renamed from: r, reason: collision with root package name */
    ArrayList f8047r = new ArrayList();

    class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ ArrayList f8048a;

        a(ArrayList arrayList) {
            this.f8048a = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            ArrayList arrayList = this.f8048a;
            int size = arrayList.size();
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayList.get(i5);
                i5++;
                j jVar = (j) obj;
                c.this.S(jVar.f8082a, jVar.f8083b, jVar.f8084c, jVar.f8085d, jVar.f8086e);
            }
            this.f8048a.clear();
            c.this.f8042m.remove(this.f8048a);
        }
    }

    class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ ArrayList f8050a;

        b(ArrayList arrayList) {
            this.f8050a = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            ArrayList arrayList = this.f8050a;
            int size = arrayList.size();
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayList.get(i5);
                i5++;
                c.this.R((i) obj);
            }
            this.f8050a.clear();
            c.this.f8043n.remove(this.f8050a);
        }
    }

    /* renamed from: androidx.recyclerview.widget.c$c, reason: collision with other inner class name */
    class RunnableC0116c implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ ArrayList f8052a;

        RunnableC0116c(ArrayList arrayList) {
            this.f8052a = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            ArrayList arrayList = this.f8052a;
            int size = arrayList.size();
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayList.get(i5);
                i5++;
                c.this.Q((RecyclerView.B) obj);
            }
            this.f8052a.clear();
            c.this.f8041l.remove(this.f8052a);
        }
    }

    class d extends AnimatorListenerAdapter {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ RecyclerView.B f8054a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimator f8055b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f8056c;

        d(RecyclerView.B b5, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f8054a = b5;
            this.f8055b = viewPropertyAnimator;
            this.f8056c = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f8055b.setListener(null);
            this.f8056c.setAlpha(1.0f);
            c.this.G(this.f8054a);
            c.this.f8046q.remove(this.f8054a);
            c.this.V();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            c.this.H(this.f8054a);
        }
    }

    class e extends AnimatorListenerAdapter {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ RecyclerView.B f8058a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f8059b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimator f8060c;

        e(RecyclerView.B b5, View view, ViewPropertyAnimator viewPropertyAnimator) {
            this.f8058a = b5;
            this.f8059b = view;
            this.f8060c = viewPropertyAnimator;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f8059b.setAlpha(1.0f);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f8060c.setListener(null);
            c.this.A(this.f8058a);
            c.this.f8044o.remove(this.f8058a);
            c.this.V();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            c.this.B(this.f8058a);
        }
    }

    class f extends AnimatorListenerAdapter {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ RecyclerView.B f8062a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f8063b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f8064c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f8065d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimator f8066e;

        f(RecyclerView.B b5, int i5, View view, int i6, ViewPropertyAnimator viewPropertyAnimator) {
            this.f8062a = b5;
            this.f8063b = i5;
            this.f8064c = view;
            this.f8065d = i6;
            this.f8066e = viewPropertyAnimator;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            if (this.f8063b != 0) {
                this.f8064c.setTranslationX(0.0f);
            }
            if (this.f8065d != 0) {
                this.f8064c.setTranslationY(0.0f);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f8066e.setListener(null);
            c.this.E(this.f8062a);
            c.this.f8045p.remove(this.f8062a);
            c.this.V();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            c.this.F(this.f8062a);
        }
    }

    class g extends AnimatorListenerAdapter {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ i f8068a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimator f8069b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f8070c;

        g(i iVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f8068a = iVar;
            this.f8069b = viewPropertyAnimator;
            this.f8070c = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f8069b.setListener(null);
            this.f8070c.setAlpha(1.0f);
            this.f8070c.setTranslationX(0.0f);
            this.f8070c.setTranslationY(0.0f);
            c.this.C(this.f8068a.f8076a, true);
            c.this.f8047r.remove(this.f8068a.f8076a);
            c.this.V();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            c.this.D(this.f8068a.f8076a, true);
        }
    }

    class h extends AnimatorListenerAdapter {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ i f8072a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimator f8073b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f8074c;

        h(i iVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f8072a = iVar;
            this.f8073b = viewPropertyAnimator;
            this.f8074c = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f8073b.setListener(null);
            this.f8074c.setAlpha(1.0f);
            this.f8074c.setTranslationX(0.0f);
            this.f8074c.setTranslationY(0.0f);
            c.this.C(this.f8072a.f8077b, false);
            c.this.f8047r.remove(this.f8072a.f8077b);
            c.this.V();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            c.this.D(this.f8072a.f8077b, false);
        }
    }

    private static class j {

        /* renamed from: a, reason: collision with root package name */
        public RecyclerView.B f8082a;

        /* renamed from: b, reason: collision with root package name */
        public int f8083b;

        /* renamed from: c, reason: collision with root package name */
        public int f8084c;

        /* renamed from: d, reason: collision with root package name */
        public int f8085d;

        /* renamed from: e, reason: collision with root package name */
        public int f8086e;

        j(RecyclerView.B b5, int i5, int i6, int i7, int i8) {
            this.f8082a = b5;
            this.f8083b = i5;
            this.f8084c = i6;
            this.f8085d = i7;
            this.f8086e = i8;
        }
    }

    private void T(RecyclerView.B b5) {
        View view = b5.f7851a;
        ViewPropertyAnimator animate = view.animate();
        this.f8046q.add(b5);
        animate.setDuration(o()).alpha(0.0f).setListener(new d(b5, animate, view)).start();
    }

    private void W(List list, RecyclerView.B b5) {
        for (int size = list.size() - 1; size >= 0; size--) {
            i iVar = (i) list.get(size);
            if (Y(iVar, b5) && iVar.f8076a == null && iVar.f8077b == null) {
                list.remove(iVar);
            }
        }
    }

    private void X(i iVar) {
        RecyclerView.B b5 = iVar.f8076a;
        if (b5 != null) {
            Y(iVar, b5);
        }
        RecyclerView.B b6 = iVar.f8077b;
        if (b6 != null) {
            Y(iVar, b6);
        }
    }

    private boolean Y(i iVar, RecyclerView.B b5) {
        boolean z5 = false;
        if (iVar.f8077b == b5) {
            iVar.f8077b = null;
        } else {
            if (iVar.f8076a != b5) {
                return false;
            }
            iVar.f8076a = null;
            z5 = true;
        }
        b5.f7851a.setAlpha(1.0f);
        b5.f7851a.setTranslationX(0.0f);
        b5.f7851a.setTranslationY(0.0f);
        C(b5, z5);
        return true;
    }

    private void Z(RecyclerView.B b5) {
        if (f8036s == null) {
            f8036s = new ValueAnimator().getInterpolator();
        }
        b5.f7851a.animate().setInterpolator(f8036s);
        j(b5);
    }

    void Q(RecyclerView.B b5) {
        View view = b5.f7851a;
        ViewPropertyAnimator animate = view.animate();
        this.f8044o.add(b5);
        animate.alpha(1.0f).setDuration(l()).setListener(new e(b5, view, animate)).start();
    }

    void R(i iVar) {
        RecyclerView.B b5 = iVar.f8076a;
        View view = b5 == null ? null : b5.f7851a;
        RecyclerView.B b6 = iVar.f8077b;
        View view2 = b6 != null ? b6.f7851a : null;
        if (view != null) {
            ViewPropertyAnimator duration = view.animate().setDuration(m());
            this.f8047r.add(iVar.f8076a);
            duration.translationX(iVar.f8080e - iVar.f8078c);
            duration.translationY(iVar.f8081f - iVar.f8079d);
            duration.alpha(0.0f).setListener(new g(iVar, duration, view)).start();
        }
        if (view2 != null) {
            ViewPropertyAnimator animate = view2.animate();
            this.f8047r.add(iVar.f8077b);
            animate.translationX(0.0f).translationY(0.0f).setDuration(m()).alpha(1.0f).setListener(new h(iVar, animate, view2)).start();
        }
    }

    void S(RecyclerView.B b5, int i5, int i6, int i7, int i8) {
        View view = b5.f7851a;
        int i9 = i7 - i5;
        int i10 = i8 - i6;
        if (i9 != 0) {
            view.animate().translationX(0.0f);
        }
        if (i10 != 0) {
            view.animate().translationY(0.0f);
        }
        ViewPropertyAnimator animate = view.animate();
        this.f8045p.add(b5);
        animate.setDuration(n()).setListener(new f(b5, i9, view, i10, animate)).start();
    }

    void U(List list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            ((RecyclerView.B) list.get(size)).f7851a.animate().cancel();
        }
    }

    void V() {
        if (p()) {
            return;
        }
        i();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public boolean g(RecyclerView.B b5, List list) {
        return !list.isEmpty() || super.g(b5, list);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void j(RecyclerView.B b5) {
        View view = b5.f7851a;
        view.animate().cancel();
        int size = this.f8039j.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (((j) this.f8039j.get(size)).f8082a == b5) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                E(b5);
                this.f8039j.remove(size);
            }
        }
        W(this.f8040k, b5);
        if (this.f8037h.remove(b5)) {
            view.setAlpha(1.0f);
            G(b5);
        }
        if (this.f8038i.remove(b5)) {
            view.setAlpha(1.0f);
            A(b5);
        }
        for (int size2 = this.f8043n.size() - 1; size2 >= 0; size2--) {
            ArrayList arrayList = (ArrayList) this.f8043n.get(size2);
            W(arrayList, b5);
            if (arrayList.isEmpty()) {
                this.f8043n.remove(size2);
            }
        }
        for (int size3 = this.f8042m.size() - 1; size3 >= 0; size3--) {
            ArrayList arrayList2 = (ArrayList) this.f8042m.get(size3);
            int size4 = arrayList2.size() - 1;
            while (true) {
                if (size4 < 0) {
                    break;
                }
                if (((j) arrayList2.get(size4)).f8082a == b5) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    E(b5);
                    arrayList2.remove(size4);
                    if (arrayList2.isEmpty()) {
                        this.f8042m.remove(size3);
                    }
                } else {
                    size4--;
                }
            }
        }
        for (int size5 = this.f8041l.size() - 1; size5 >= 0; size5--) {
            ArrayList arrayList3 = (ArrayList) this.f8041l.get(size5);
            if (arrayList3.remove(b5)) {
                view.setAlpha(1.0f);
                A(b5);
                if (arrayList3.isEmpty()) {
                    this.f8041l.remove(size5);
                }
            }
        }
        this.f8046q.remove(b5);
        this.f8044o.remove(b5);
        this.f8047r.remove(b5);
        this.f8045p.remove(b5);
        V();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void k() {
        int size = this.f8039j.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            j jVar = (j) this.f8039j.get(size);
            View view = jVar.f8082a.f7851a;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            E(jVar.f8082a);
            this.f8039j.remove(size);
        }
        for (int size2 = this.f8037h.size() - 1; size2 >= 0; size2--) {
            G((RecyclerView.B) this.f8037h.get(size2));
            this.f8037h.remove(size2);
        }
        int size3 = this.f8038i.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            RecyclerView.B b5 = (RecyclerView.B) this.f8038i.get(size3);
            b5.f7851a.setAlpha(1.0f);
            A(b5);
            this.f8038i.remove(size3);
        }
        for (int size4 = this.f8040k.size() - 1; size4 >= 0; size4--) {
            X((i) this.f8040k.get(size4));
        }
        this.f8040k.clear();
        if (p()) {
            for (int size5 = this.f8042m.size() - 1; size5 >= 0; size5--) {
                ArrayList arrayList = (ArrayList) this.f8042m.get(size5);
                for (int size6 = arrayList.size() - 1; size6 >= 0; size6--) {
                    j jVar2 = (j) arrayList.get(size6);
                    View view2 = jVar2.f8082a.f7851a;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    E(jVar2.f8082a);
                    arrayList.remove(size6);
                    if (arrayList.isEmpty()) {
                        this.f8042m.remove(arrayList);
                    }
                }
            }
            for (int size7 = this.f8041l.size() - 1; size7 >= 0; size7--) {
                ArrayList arrayList2 = (ArrayList) this.f8041l.get(size7);
                for (int size8 = arrayList2.size() - 1; size8 >= 0; size8--) {
                    RecyclerView.B b6 = (RecyclerView.B) arrayList2.get(size8);
                    b6.f7851a.setAlpha(1.0f);
                    A(b6);
                    arrayList2.remove(size8);
                    if (arrayList2.isEmpty()) {
                        this.f8041l.remove(arrayList2);
                    }
                }
            }
            for (int size9 = this.f8043n.size() - 1; size9 >= 0; size9--) {
                ArrayList arrayList3 = (ArrayList) this.f8043n.get(size9);
                for (int size10 = arrayList3.size() - 1; size10 >= 0; size10--) {
                    X((i) arrayList3.get(size10));
                    if (arrayList3.isEmpty()) {
                        this.f8043n.remove(arrayList3);
                    }
                }
            }
            U(this.f8046q);
            U(this.f8045p);
            U(this.f8044o);
            U(this.f8047r);
            i();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public boolean p() {
        return (this.f8038i.isEmpty() && this.f8040k.isEmpty() && this.f8039j.isEmpty() && this.f8037h.isEmpty() && this.f8045p.isEmpty() && this.f8046q.isEmpty() && this.f8044o.isEmpty() && this.f8047r.isEmpty() && this.f8042m.isEmpty() && this.f8041l.isEmpty() && this.f8043n.isEmpty()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void u() {
        boolean isEmpty = this.f8037h.isEmpty();
        boolean isEmpty2 = this.f8039j.isEmpty();
        boolean isEmpty3 = this.f8040k.isEmpty();
        boolean isEmpty4 = this.f8038i.isEmpty();
        if (isEmpty && isEmpty2 && isEmpty4 && isEmpty3) {
            return;
        }
        ArrayList arrayList = this.f8037h;
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList.get(i5);
            i5++;
            T((RecyclerView.B) obj);
        }
        this.f8037h.clear();
        if (!isEmpty2) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(this.f8039j);
            this.f8042m.add(arrayList2);
            this.f8039j.clear();
            a aVar = new a(arrayList2);
            if (isEmpty) {
                aVar.run();
            } else {
                X.h0(((j) arrayList2.get(0)).f8082a.f7851a, aVar, o());
            }
        }
        if (!isEmpty3) {
            ArrayList arrayList3 = new ArrayList();
            arrayList3.addAll(this.f8040k);
            this.f8043n.add(arrayList3);
            this.f8040k.clear();
            b bVar = new b(arrayList3);
            if (isEmpty) {
                bVar.run();
            } else {
                X.h0(((i) arrayList3.get(0)).f8076a.f7851a, bVar, o());
            }
        }
        if (isEmpty4) {
            return;
        }
        ArrayList arrayList4 = new ArrayList();
        arrayList4.addAll(this.f8038i);
        this.f8041l.add(arrayList4);
        this.f8038i.clear();
        RunnableC0116c runnableC0116c = new RunnableC0116c(arrayList4);
        if (isEmpty && isEmpty2 && isEmpty3) {
            runnableC0116c.run();
        } else {
            X.h0(((RecyclerView.B) arrayList4.get(0)).f7851a, runnableC0116c, (!isEmpty ? o() : 0L) + Math.max(!isEmpty2 ? n() : 0L, isEmpty3 ? 0L : m()));
        }
    }

    @Override // androidx.recyclerview.widget.n
    public boolean w(RecyclerView.B b5) {
        Z(b5);
        b5.f7851a.setAlpha(0.0f);
        this.f8038i.add(b5);
        return true;
    }

    @Override // androidx.recyclerview.widget.n
    public boolean x(RecyclerView.B b5, RecyclerView.B b6, int i5, int i6, int i7, int i8) {
        if (b5 == b6) {
            return y(b5, i5, i6, i7, i8);
        }
        float translationX = b5.f7851a.getTranslationX();
        float translationY = b5.f7851a.getTranslationY();
        float alpha = b5.f7851a.getAlpha();
        Z(b5);
        int i9 = (int) ((i7 - i5) - translationX);
        int i10 = (int) ((i8 - i6) - translationY);
        b5.f7851a.setTranslationX(translationX);
        b5.f7851a.setTranslationY(translationY);
        b5.f7851a.setAlpha(alpha);
        if (b6 != null) {
            Z(b6);
            b6.f7851a.setTranslationX(-i9);
            b6.f7851a.setTranslationY(-i10);
            b6.f7851a.setAlpha(0.0f);
        }
        this.f8040k.add(new i(b5, b6, i5, i6, i7, i8));
        return true;
    }

    @Override // androidx.recyclerview.widget.n
    public boolean y(RecyclerView.B b5, int i5, int i6, int i7, int i8) {
        View view = b5.f7851a;
        int translationX = i5 + ((int) view.getTranslationX());
        int translationY = i6 + ((int) b5.f7851a.getTranslationY());
        Z(b5);
        int i9 = i7 - translationX;
        int i10 = i8 - translationY;
        if (i9 == 0 && i10 == 0) {
            E(b5);
            return false;
        }
        if (i9 != 0) {
            view.setTranslationX(-i9);
        }
        if (i10 != 0) {
            view.setTranslationY(-i10);
        }
        this.f8039j.add(new j(b5, translationX, translationY, i7, i8));
        return true;
    }

    @Override // androidx.recyclerview.widget.n
    public boolean z(RecyclerView.B b5) {
        Z(b5);
        this.f8037h.add(b5);
        return true;
    }

    private static class i {

        /* renamed from: a, reason: collision with root package name */
        public RecyclerView.B f8076a;

        /* renamed from: b, reason: collision with root package name */
        public RecyclerView.B f8077b;

        /* renamed from: c, reason: collision with root package name */
        public int f8078c;

        /* renamed from: d, reason: collision with root package name */
        public int f8079d;

        /* renamed from: e, reason: collision with root package name */
        public int f8080e;

        /* renamed from: f, reason: collision with root package name */
        public int f8081f;

        private i(RecyclerView.B b5, RecyclerView.B b6) {
            this.f8076a = b5;
            this.f8077b = b6;
        }

        public String toString() {
            return "ChangeInfo{oldHolder=" + this.f8076a + ", newHolder=" + this.f8077b + ", fromX=" + this.f8078c + ", fromY=" + this.f8079d + ", toX=" + this.f8080e + ", toY=" + this.f8081f + '}';
        }

        i(RecyclerView.B b5, RecyclerView.B b6, int i5, int i6, int i7, int i8) {
            this(b5, b6);
            this.f8078c = i5;
            this.f8079d = i6;
            this.f8080e = i7;
            this.f8081f = i8;
        }
    }
}
