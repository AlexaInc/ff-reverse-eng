package androidx.appcompat.widget;

import android.R;
import android.graphics.Insets;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class E {

    /* renamed from: a, reason: collision with root package name */
    private static final int[] f4839a = {R.attr.state_checked};

    /* renamed from: b, reason: collision with root package name */
    private static final int[] f4840b = new int[0];

    /* renamed from: c, reason: collision with root package name */
    public static final Rect f4841c = new Rect();

    static class a {

        /* renamed from: a, reason: collision with root package name */
        private static final boolean f4842a;

        /* renamed from: b, reason: collision with root package name */
        private static final Method f4843b;

        /* renamed from: c, reason: collision with root package name */
        private static final Field f4844c;

        /* renamed from: d, reason: collision with root package name */
        private static final Field f4845d;

        /* renamed from: e, reason: collision with root package name */
        private static final Field f4846e;

        /* renamed from: f, reason: collision with root package name */
        private static final Field f4847f;

        /* JADX WARN: Removed duplicated region for block: B:16:0x0056  */
        /* JADX WARN: Removed duplicated region for block: B:19:0x0063  */
        static {
            /*
                r0 = 1
                r1 = 0
                r2 = 0
                java.lang.String r3 = "android.graphics.Insets"
                java.lang.Class r3 = java.lang.Class.forName(r3)     // Catch: java.lang.NoSuchFieldException -> L46 java.lang.ClassNotFoundException -> L4a java.lang.NoSuchMethodException -> L4e
                java.lang.Class<android.graphics.drawable.Drawable> r4 = android.graphics.drawable.Drawable.class
                java.lang.String r5 = "getOpticalInsets"
                java.lang.reflect.Method r4 = r4.getMethod(r5, r1)     // Catch: java.lang.NoSuchFieldException -> L46 java.lang.ClassNotFoundException -> L4a java.lang.NoSuchMethodException -> L4e
                java.lang.String r5 = "left"
                java.lang.reflect.Field r5 = r3.getField(r5)     // Catch: java.lang.NoSuchFieldException -> L3a java.lang.ClassNotFoundException -> L3e java.lang.NoSuchMethodException -> L42
                java.lang.String r6 = "top"
                java.lang.reflect.Field r6 = r3.getField(r6)     // Catch: java.lang.NoSuchFieldException -> L30 java.lang.ClassNotFoundException -> L34 java.lang.NoSuchMethodException -> L37
                java.lang.String r7 = "right"
                java.lang.reflect.Field r7 = r3.getField(r7)     // Catch: java.lang.Throwable -> L2d
                java.lang.String r8 = "bottom"
                java.lang.reflect.Field r3 = r3.getField(r8)     // Catch: java.lang.Throwable -> L2b
                r8 = 1
                goto L54
            L2b:
                goto L52
            L2d:
                r7 = r1
                goto L52
            L30:
                r6 = r1
            L32:
                r7 = r6
                goto L52
            L34:
                r6 = r1
                goto L32
            L37:
                r6 = r1
                goto L32
            L3a:
                r5 = r1
            L3c:
                r6 = r5
                goto L32
            L3e:
                r5 = r1
            L40:
                r6 = r5
                goto L32
            L42:
                r5 = r1
            L44:
                r6 = r5
                goto L32
            L46:
                r4 = r1
                r5 = r4
                goto L3c
            L4a:
                r4 = r1
                r5 = r4
                goto L40
            L4e:
                r4 = r1
                r5 = r4
                goto L44
            L52:
                r3 = r1
                r8 = 0
            L54:
                if (r8 == 0) goto L63
                androidx.appcompat.widget.E.a.f4843b = r4
                androidx.appcompat.widget.E.a.f4844c = r5
                androidx.appcompat.widget.E.a.f4845d = r6
                androidx.appcompat.widget.E.a.f4846e = r7
                androidx.appcompat.widget.E.a.f4847f = r3
                androidx.appcompat.widget.E.a.f4842a = r0
                goto L6f
            L63:
                androidx.appcompat.widget.E.a.f4843b = r1
                androidx.appcompat.widget.E.a.f4844c = r1
                androidx.appcompat.widget.E.a.f4845d = r1
                androidx.appcompat.widget.E.a.f4846e = r1
                androidx.appcompat.widget.E.a.f4847f = r1
                androidx.appcompat.widget.E.a.f4842a = r2
            L6f:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.E.a.<clinit>():void");
        }

        static Rect a(Drawable drawable) {
            if (Build.VERSION.SDK_INT < 29 && f4842a) {
                try {
                    Object invoke = f4843b.invoke(drawable, null);
                    if (invoke != null) {
                        return new Rect(f4844c.getInt(invoke), f4845d.getInt(invoke), f4846e.getInt(invoke), f4847f.getInt(invoke));
                    }
                } catch (IllegalAccessException | InvocationTargetException unused) {
                }
            }
            return E.f4841c;
        }
    }

    static class b {
        static Insets a(Drawable drawable) {
            return drawable.getOpticalInsets();
        }
    }

    public static boolean a(Drawable drawable) {
        return true;
    }

    static void b(Drawable drawable) {
        String name = drawable.getClass().getName();
        int i5 = Build.VERSION.SDK_INT;
        if (i5 == 21 && "android.graphics.drawable.VectorDrawable".equals(name)) {
            c(drawable);
        } else {
            if (i5 < 29 || i5 >= 31 || !"android.graphics.drawable.ColorStateListDrawable".equals(name)) {
                return;
            }
            c(drawable);
        }
    }

    private static void c(Drawable drawable) {
        int[] state = drawable.getState();
        if (state == null || state.length == 0) {
            drawable.setState(f4839a);
        } else {
            drawable.setState(f4840b);
        }
        drawable.setState(state);
    }

    public static Rect d(Drawable drawable) {
        int i5;
        int i6;
        int i7;
        int i8;
        if (Build.VERSION.SDK_INT < 29) {
            return a.a(N.a.q(drawable));
        }
        Insets a5 = b.a(drawable);
        i5 = a5.left;
        i6 = a5.top;
        i7 = a5.right;
        i8 = a5.bottom;
        return new Rect(i5, i6, i7, i8);
    }

    public static PorterDuff.Mode e(int i5, PorterDuff.Mode mode) {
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
}
