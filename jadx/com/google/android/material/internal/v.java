package com.google.android.material.internal;

import W.C0398x0;
import W.G;
import W.V0;
import W.X;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewParent;
import android.view.inputmethod.InputMethodManager;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class v {

    class a implements G {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f17679a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ d f17680b;

        a(c cVar, d dVar) {
            this.f17679a = cVar;
            this.f17680b = dVar;
        }

        @Override // W.G
        public C0398x0 a(View view, C0398x0 c0398x0) {
            return this.f17679a.a(view, c0398x0, new d(this.f17680b));
        }
    }

    class b implements View.OnAttachStateChangeListener {
        b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            view.removeOnAttachStateChangeListener(this);
            X.l0(view);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    public interface c {
        C0398x0 a(View view, C0398x0 c0398x0, d dVar);
    }

    public static void b(View view, c cVar) {
        X.B0(view, new a(cVar, new d(X.H(view), view.getPaddingTop(), X.G(view), view.getPaddingBottom())));
        j(view);
    }

    public static float c(Context context, int i5) {
        return TypedValue.applyDimension(1, i5, context.getResources().getDisplayMetrics());
    }

    public static Integer d(View view) {
        ColorStateList f5 = com.google.android.material.drawable.f.f(view.getBackground());
        if (f5 != null) {
            return Integer.valueOf(f5.getDefaultColor());
        }
        return null;
    }

    private static InputMethodManager e(View view) {
        return (InputMethodManager) androidx.core.content.b.k(view.getContext(), InputMethodManager.class);
    }

    public static float f(View view) {
        float f5 = 0.0f;
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            f5 += X.w((View) parent);
        }
        return f5;
    }

    public static void g(View view, boolean z5) {
        V0 L5;
        if (z5 && (L5 = X.L(view)) != null) {
            L5.a(C0398x0.o.a());
            return;
        }
        InputMethodManager e5 = e(view);
        if (e5 != null) {
            e5.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    public static boolean h(View view) {
        return X.C(view) == 1;
    }

    public static PorterDuff.Mode i(int i5, PorterDuff.Mode mode) {
        if (i5 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i5 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i5 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i5) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }

    public static void j(View view) {
        if (X.S(view)) {
            X.l0(view);
        } else {
            view.addOnAttachStateChangeListener(new b());
        }
    }

    public static void k(final View view, final boolean z5) {
        view.requestFocus();
        view.post(new Runnable() { // from class: com.google.android.material.internal.u
            @Override // java.lang.Runnable
            public final void run() {
                v.l(view, z5);
            }
        });
    }

    public static void l(View view, boolean z5) {
        V0 L5;
        if (!z5 || (L5 = X.L(view)) == null) {
            e(view).showSoftInput(view, 1);
        } else {
            L5.d(C0398x0.o.a());
        }
    }

    public static class d {

        /* renamed from: a, reason: collision with root package name */
        public int f17681a;

        /* renamed from: b, reason: collision with root package name */
        public int f17682b;

        /* renamed from: c, reason: collision with root package name */
        public int f17683c;

        /* renamed from: d, reason: collision with root package name */
        public int f17684d;

        public d(int i5, int i6, int i7, int i8) {
            this.f17681a = i5;
            this.f17682b = i6;
            this.f17683c = i7;
            this.f17684d = i8;
        }

        public d(d dVar) {
            this.f17681a = dVar.f17681a;
            this.f17682b = dVar.f17682b;
            this.f17683c = dVar.f17683c;
            this.f17684d = dVar.f17684d;
        }
    }
}
