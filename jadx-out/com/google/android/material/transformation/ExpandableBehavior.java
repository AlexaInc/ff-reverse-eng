package com.google.android.material.transformation;

@java.lang.Deprecated
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class ExpandableBehavior extends androidx.coordinatorlayout.widget.CoordinatorLayout.c {

    /* renamed from: a, reason: collision with root package name */
    private int f21205a;

    public ExpandableBehavior() {
        this.f21205a = 0;
    }

    protected F4.a E(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view) {
        java.util.List r9 = coordinatorLayout.r(view);
        int size = r9.size();
        for (int i9 = 0; i9 < size; i9++) {
            android.view.View view2 = (android.view.View) r9.get(i9);
            if (e(coordinatorLayout, view, view2)) {
                android.support.v4.media.session.b.a(view2);
                return null;
            }
        }
        return null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public abstract boolean e(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view, android.view.View view2);

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean h(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view, android.view.View view2) {
        android.support.v4.media.session.b.a(view2);
        throw null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean l(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view, int i9) {
        if (W.X.T(view)) {
            return false;
        }
        E(coordinatorLayout, view);
        return false;
    }

    public ExpandableBehavior(android.content.Context context, android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f21205a = 0;
    }
}
