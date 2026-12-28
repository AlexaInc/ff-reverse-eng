package com.google.android.material.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class v {

    class a implements W.G {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.google.android.material.internal.v.c f20762a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.google.android.material.internal.v.d f20763b;

        a(com.google.android.material.internal.v.c cVar, com.google.android.material.internal.v.d dVar) {
            this.f20762a = cVar;
            this.f20763b = dVar;
        }

        @Override // W.G
        public W.C0706x0 a(android.view.View view, W.C0706x0 c0706x0) {
            return this.f20762a.a(view, c0706x0, new com.google.android.material.internal.v.d(this.f20763b));
        }
    }

    class b implements android.view.View.OnAttachStateChangeListener {
        b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(android.view.View view) {
            view.removeOnAttachStateChangeListener(this);
            W.X.l0(view);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(android.view.View view) {
        }
    }

    public interface c {
        W.C0706x0 a(android.view.View view, W.C0706x0 c0706x0, com.google.android.material.internal.v.d dVar);
    }

    public static void b(android.view.View view, com.google.android.material.internal.v.c cVar) {
        W.X.B0(view, new com.google.android.material.internal.v.a(cVar, new com.google.android.material.internal.v.d(W.X.H(view), view.getPaddingTop(), W.X.G(view), view.getPaddingBottom())));
        j(view);
    }

    public static float c(android.content.Context context, int i9) {
        return android.util.TypedValue.applyDimension(1, i9, context.getResources().getDisplayMetrics());
    }

    public static java.lang.Integer d(android.view.View view) {
        android.content.res.ColorStateList f9 = com.google.android.material.drawable.f.f(view.getBackground());
        if (f9 != null) {
            return java.lang.Integer.valueOf(f9.getDefaultColor());
        }
        return null;
    }

    private static android.view.inputmethod.InputMethodManager e(android.view.View view) {
        return (android.view.inputmethod.InputMethodManager) androidx.core.content.b.k(view.getContext(), android.view.inputmethod.InputMethodManager.class);
    }

    public static float f(android.view.View view) {
        float f9 = 0.0f;
        for (android.view.ViewParent parent = view.getParent(); parent instanceof android.view.View; parent = parent.getParent()) {
            f9 += W.X.w((android.view.View) parent);
        }
        return f9;
    }

    public static void g(android.view.View view, boolean z9) {
        W.V0 L9;
        if (z9 && (L9 = W.X.L(view)) != null) {
            L9.a(W.C0706x0.o.a());
            return;
        }
        android.view.inputmethod.InputMethodManager e9 = e(view);
        if (e9 != null) {
            e9.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    public static boolean h(android.view.View view) {
        return W.X.C(view) == 1;
    }

    public static android.graphics.PorterDuff.Mode i(int i9, android.graphics.PorterDuff.Mode mode) {
        if (i9 == 3) {
            return android.graphics.PorterDuff.Mode.SRC_OVER;
        }
        if (i9 == 5) {
            return android.graphics.PorterDuff.Mode.SRC_IN;
        }
        if (i9 == 9) {
            return android.graphics.PorterDuff.Mode.SRC_ATOP;
        }
        switch (i9) {
            case 14:
                return android.graphics.PorterDuff.Mode.MULTIPLY;
            case 15:
                return android.graphics.PorterDuff.Mode.SCREEN;
            case 16:
                return android.graphics.PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }

    public static void j(android.view.View view) {
        if (W.X.S(view)) {
            W.X.l0(view);
        } else {
            view.addOnAttachStateChangeListener(new com.google.android.material.internal.v.b());
        }
    }

    public static void k(final android.view.View view, final boolean z9) {
        view.requestFocus();
        view.post(new java.lang.Runnable() { // from class: com.google.android.material.internal.u
            @Override // java.lang.Runnable
            public final void run() {
                com.google.android.material.internal.v.l(view, z9);
            }
        });
    }

    public static void l(android.view.View view, boolean z9) {
        W.V0 L9;
        if (!z9 || (L9 = W.X.L(view)) == null) {
            e(view).showSoftInput(view, 1);
        } else {
            L9.d(W.C0706x0.o.a());
        }
    }

    public static class d {

        /* renamed from: a, reason: collision with root package name */
        public int f20764a;

        /* renamed from: b, reason: collision with root package name */
        public int f20765b;

        /* renamed from: c, reason: collision with root package name */
        public int f20766c;

        /* renamed from: d, reason: collision with root package name */
        public int f20767d;

        public d(int i9, int i10, int i11, int i12) {
            this.f20764a = i9;
            this.f20765b = i10;
            this.f20766c = i11;
            this.f20767d = i12;
        }

        public d(com.google.android.material.internal.v.d dVar) {
            this.f20764a = dVar.f20764a;
            this.f20765b = dVar.f20765b;
            this.f20766c = dVar.f20766c;
            this.f20767d = dVar.f20767d;
        }
    }
}
