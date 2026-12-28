package androidx.transition;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import y.C2504a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class t {

    /* renamed from: a, reason: collision with root package name */
    private static AbstractC0542k f8450a = new C0532a();

    /* renamed from: b, reason: collision with root package name */
    private static ThreadLocal f8451b = new ThreadLocal();

    /* renamed from: c, reason: collision with root package name */
    static ArrayList f8452c = new ArrayList();

    private static class a implements View.OnAttachStateChangeListener, ViewTreeObserver.OnPreDrawListener {

        /* renamed from: a, reason: collision with root package name */
        AbstractC0542k f8453a;

        /* renamed from: b, reason: collision with root package name */
        ViewGroup f8454b;

        /* renamed from: androidx.transition.t$a$a, reason: collision with other inner class name */
        class C0131a extends s {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ C2504a f8455a;

            C0131a(C2504a c2504a) {
                this.f8455a = c2504a;
            }

            @Override // androidx.transition.AbstractC0542k.f
            public void d(AbstractC0542k abstractC0542k) {
                ((ArrayList) this.f8455a.get(a.this.f8454b)).remove(abstractC0542k);
                abstractC0542k.b0(this);
            }
        }

        a(AbstractC0542k abstractC0542k, ViewGroup viewGroup) {
            this.f8453a = abstractC0542k;
            this.f8454b = viewGroup;
        }

        private void a() {
            this.f8454b.getViewTreeObserver().removeOnPreDrawListener(this);
            this.f8454b.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            a();
            if (!t.f8452c.remove(this.f8454b)) {
                return true;
            }
            C2504a b5 = t.b();
            ArrayList arrayList = (ArrayList) b5.get(this.f8454b);
            ArrayList arrayList2 = null;
            if (arrayList == null) {
                arrayList = new ArrayList();
                b5.put(this.f8454b, arrayList);
            } else if (arrayList.size() > 0) {
                arrayList2 = new ArrayList(arrayList);
            }
            arrayList.add(this.f8453a);
            this.f8453a.a(new C0131a(b5));
            int i5 = 0;
            this.f8453a.p(this.f8454b, false);
            if (arrayList2 != null) {
                int size = arrayList2.size();
                while (i5 < size) {
                    Object obj = arrayList2.get(i5);
                    i5++;
                    ((AbstractC0542k) obj).d0(this.f8454b);
                }
            }
            this.f8453a.a0(this.f8454b);
            return true;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            a();
            t.f8452c.remove(this.f8454b);
            ArrayList arrayList = (ArrayList) t.b().get(this.f8454b);
            if (arrayList != null && arrayList.size() > 0) {
                int size = arrayList.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj = arrayList.get(i5);
                    i5++;
                    ((AbstractC0542k) obj).d0(this.f8454b);
                }
            }
            this.f8453a.q(true);
        }
    }

    public static void a(ViewGroup viewGroup, AbstractC0542k abstractC0542k) {
        if (f8452c.contains(viewGroup) || !viewGroup.isLaidOut()) {
            return;
        }
        f8452c.add(viewGroup);
        if (abstractC0542k == null) {
            abstractC0542k = f8450a;
        }
        AbstractC0542k clone = abstractC0542k.clone();
        d(viewGroup, clone);
        AbstractC0541j.b(viewGroup, null);
        c(viewGroup, clone);
    }

    static C2504a b() {
        C2504a c2504a;
        WeakReference weakReference = (WeakReference) f8451b.get();
        if (weakReference != null && (c2504a = (C2504a) weakReference.get()) != null) {
            return c2504a;
        }
        C2504a c2504a2 = new C2504a();
        f8451b.set(new WeakReference(c2504a2));
        return c2504a2;
    }

    private static void c(ViewGroup viewGroup, AbstractC0542k abstractC0542k) {
        if (abstractC0542k == null || viewGroup == null) {
            return;
        }
        a aVar = new a(abstractC0542k, viewGroup);
        viewGroup.addOnAttachStateChangeListener(aVar);
        viewGroup.getViewTreeObserver().addOnPreDrawListener(aVar);
    }

    private static void d(ViewGroup viewGroup, AbstractC0542k abstractC0542k) {
        ArrayList arrayList = (ArrayList) b().get(viewGroup);
        if (arrayList != null && arrayList.size() > 0) {
            int size = arrayList.size();
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayList.get(i5);
                i5++;
                ((AbstractC0542k) obj).Z(viewGroup);
            }
        }
        if (abstractC0542k != null) {
            abstractC0542k.p(viewGroup, true);
        }
        AbstractC0541j.a(viewGroup);
    }
}
