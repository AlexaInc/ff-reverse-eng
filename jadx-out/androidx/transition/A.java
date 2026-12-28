package androidx.transition;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class A {

    /* renamed from: a, reason: collision with root package name */
    private static final androidx.transition.D f11274a;

    /* renamed from: b, reason: collision with root package name */
    static final android.util.Property f11275b;

    /* renamed from: c, reason: collision with root package name */
    static final android.util.Property f11276c;

    class a extends android.util.Property {
        a(java.lang.Class cls, java.lang.String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public java.lang.Float get(android.view.View view) {
            return java.lang.Float.valueOf(androidx.transition.A.b(view));
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(android.view.View view, java.lang.Float f9) {
            androidx.transition.A.e(view, f9.floatValue());
        }
    }

    class b extends android.util.Property {
        b(java.lang.Class cls, java.lang.String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public android.graphics.Rect get(android.view.View view) {
            return view.getClipBounds();
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(android.view.View view, android.graphics.Rect rect) {
            view.setClipBounds(rect);
        }
    }

    static {
        int i9 = android.os.Build.VERSION.SDK_INT;
        if (i9 >= 29) {
            f11274a = new androidx.transition.M();
        } else if (i9 >= 23) {
            f11274a = new androidx.transition.L();
        } else if (i9 >= 22) {
            f11274a = new androidx.transition.J();
        } else {
            f11274a = new androidx.transition.H();
        }
        f11275b = new androidx.transition.A.a(java.lang.Float.class, "translationAlpha");
        f11276c = new androidx.transition.A.b(android.graphics.Rect.class, "clipBounds");
    }

    static void a(android.view.View view) {
        f11274a.a(view);
    }

    static float b(android.view.View view) {
        return f11274a.c(view);
    }

    static void c(android.view.View view) {
        f11274a.d(view);
    }

    static void d(android.view.View view, int i9, int i10, int i11, int i12) {
        f11274a.e(view, i9, i10, i11, i12);
    }

    static void e(android.view.View view, float f9) {
        f11274a.f(view, f9);
    }

    static void f(android.view.View view, int i9) {
        f11274a.g(view, i9);
    }

    static void g(android.view.View view, android.graphics.Matrix matrix) {
        f11274a.h(view, matrix);
    }

    static void h(android.view.View view, android.graphics.Matrix matrix) {
        f11274a.i(view, matrix);
    }
}
