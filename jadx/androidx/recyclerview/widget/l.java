package androidx.recyclerview.widget;

import W.C0352a;
import W.X;
import X.I;
import X.J;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class l extends C0352a {

    /* renamed from: d, reason: collision with root package name */
    final RecyclerView f8162d;

    /* renamed from: e, reason: collision with root package name */
    private final a f8163e;

    public static class a extends C0352a {

        /* renamed from: d, reason: collision with root package name */
        final l f8164d;

        /* renamed from: e, reason: collision with root package name */
        private Map f8165e = new WeakHashMap();

        public a(l lVar) {
            this.f8164d = lVar;
        }

        @Override // W.C0352a
        public boolean a(View view, AccessibilityEvent accessibilityEvent) {
            C0352a c0352a = (C0352a) this.f8165e.get(view);
            return c0352a != null ? c0352a.a(view, accessibilityEvent) : super.a(view, accessibilityEvent);
        }

        @Override // W.C0352a
        public J b(View view) {
            C0352a c0352a = (C0352a) this.f8165e.get(view);
            return c0352a != null ? c0352a.b(view) : super.b(view);
        }

        @Override // W.C0352a
        public void f(View view, AccessibilityEvent accessibilityEvent) {
            C0352a c0352a = (C0352a) this.f8165e.get(view);
            if (c0352a != null) {
                c0352a.f(view, accessibilityEvent);
            } else {
                super.f(view, accessibilityEvent);
            }
        }

        @Override // W.C0352a
        public void g(View view, I i5) {
            if (this.f8164d.o() || this.f8164d.f8162d.getLayoutManager() == null) {
                super.g(view, i5);
                return;
            }
            this.f8164d.f8162d.getLayoutManager().S0(view, i5);
            C0352a c0352a = (C0352a) this.f8165e.get(view);
            if (c0352a != null) {
                c0352a.g(view, i5);
            } else {
                super.g(view, i5);
            }
        }

        @Override // W.C0352a
        public void h(View view, AccessibilityEvent accessibilityEvent) {
            C0352a c0352a = (C0352a) this.f8165e.get(view);
            if (c0352a != null) {
                c0352a.h(view, accessibilityEvent);
            } else {
                super.h(view, accessibilityEvent);
            }
        }

        @Override // W.C0352a
        public boolean i(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            C0352a c0352a = (C0352a) this.f8165e.get(viewGroup);
            return c0352a != null ? c0352a.i(viewGroup, view, accessibilityEvent) : super.i(viewGroup, view, accessibilityEvent);
        }

        @Override // W.C0352a
        public boolean j(View view, int i5, Bundle bundle) {
            if (this.f8164d.o() || this.f8164d.f8162d.getLayoutManager() == null) {
                return super.j(view, i5, bundle);
            }
            C0352a c0352a = (C0352a) this.f8165e.get(view);
            if (c0352a != null) {
                if (c0352a.j(view, i5, bundle)) {
                    return true;
                }
            } else if (super.j(view, i5, bundle)) {
                return true;
            }
            return this.f8164d.f8162d.getLayoutManager().m1(view, i5, bundle);
        }

        @Override // W.C0352a
        public void l(View view, int i5) {
            C0352a c0352a = (C0352a) this.f8165e.get(view);
            if (c0352a != null) {
                c0352a.l(view, i5);
            } else {
                super.l(view, i5);
            }
        }

        @Override // W.C0352a
        public void m(View view, AccessibilityEvent accessibilityEvent) {
            C0352a c0352a = (C0352a) this.f8165e.get(view);
            if (c0352a != null) {
                c0352a.m(view, accessibilityEvent);
            } else {
                super.m(view, accessibilityEvent);
            }
        }

        C0352a n(View view) {
            return (C0352a) this.f8165e.remove(view);
        }

        void o(View view) {
            C0352a n5 = X.n(view);
            if (n5 == null || n5 == this) {
                return;
            }
            this.f8165e.put(view, n5);
        }
    }

    public l(RecyclerView recyclerView) {
        this.f8162d = recyclerView;
        C0352a n5 = n();
        if (n5 == null || !(n5 instanceof a)) {
            this.f8163e = new a(this);
        } else {
            this.f8163e = (a) n5;
        }
    }

    @Override // W.C0352a
    public void f(View view, AccessibilityEvent accessibilityEvent) {
        super.f(view, accessibilityEvent);
        if (!(view instanceof RecyclerView) || o()) {
            return;
        }
        RecyclerView recyclerView = (RecyclerView) view;
        if (recyclerView.getLayoutManager() != null) {
            recyclerView.getLayoutManager().O0(accessibilityEvent);
        }
    }

    @Override // W.C0352a
    public void g(View view, I i5) {
        super.g(view, i5);
        if (o() || this.f8162d.getLayoutManager() == null) {
            return;
        }
        this.f8162d.getLayoutManager().Q0(i5);
    }

    @Override // W.C0352a
    public boolean j(View view, int i5, Bundle bundle) {
        if (super.j(view, i5, bundle)) {
            return true;
        }
        if (o() || this.f8162d.getLayoutManager() == null) {
            return false;
        }
        return this.f8162d.getLayoutManager().k1(i5, bundle);
    }

    public C0352a n() {
        return this.f8163e;
    }

    boolean o() {
        return this.f8162d.l0();
    }
}
