package androidx.transition;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Build;
import android.util.Property;
import android.view.View;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class A {

    /* renamed from: a, reason: collision with root package name */
    private static final D f8308a;

    /* renamed from: b, reason: collision with root package name */
    static final Property f8309b;

    /* renamed from: c, reason: collision with root package name */
    static final Property f8310c;

    class a extends Property {
        a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(View view) {
            return Float.valueOf(A.b(view));
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, Float f5) {
            A.e(view, f5.floatValue());
        }
    }

    class b extends Property {
        b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Rect get(View view) {
            return view.getClipBounds();
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, Rect rect) {
            view.setClipBounds(rect);
        }
    }

    static {
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 29) {
            f8308a = new M();
        } else if (i5 >= 23) {
            f8308a = new L();
        } else if (i5 >= 22) {
            f8308a = new J();
        } else {
            f8308a = new H();
        }
        f8309b = new a(Float.class, "translationAlpha");
        f8310c = new b(Rect.class, "clipBounds");
    }

    static void a(View view) {
        f8308a.a(view);
    }

    static float b(View view) {
        return f8308a.c(view);
    }

    static void c(View view) {
        f8308a.d(view);
    }

    static void d(View view, int i5, int i6, int i7, int i8) {
        f8308a.e(view, i5, i6, i7, i8);
    }

    static void e(View view, float f5) {
        f8308a.f(view, f5);
    }

    static void f(View view, int i5) {
        f8308a.g(view, i5);
    }

    static void g(View view, Matrix matrix) {
        f8308a.h(view, matrix);
    }

    static void h(View view, Matrix matrix) {
        f8308a.i(view, matrix);
    }
}
