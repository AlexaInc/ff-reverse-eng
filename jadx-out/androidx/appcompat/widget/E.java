package androidx.appcompat.widget;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class E {

    /* renamed from: a, reason: collision with root package name */
    private static final int[] f7782a = {android.R.attr.state_checked};

    /* renamed from: b, reason: collision with root package name */
    private static final int[] f7783b = new int[0];

    /* renamed from: c, reason: collision with root package name */
    public static final android.graphics.Rect f7784c = new android.graphics.Rect();

    static class a {

        /* renamed from: a, reason: collision with root package name */
        private static final boolean f7785a;

        /* renamed from: b, reason: collision with root package name */
        private static final java.lang.reflect.Method f7786b;

        /* renamed from: c, reason: collision with root package name */
        private static final java.lang.reflect.Field f7787c;

        /* renamed from: d, reason: collision with root package name */
        private static final java.lang.reflect.Field f7788d;

        /* renamed from: e, reason: collision with root package name */
        private static final java.lang.reflect.Field f7789e;

        /* renamed from: f, reason: collision with root package name */
        private static final java.lang.reflect.Field f7790f;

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
                androidx.appcompat.widget.E.a.f7786b = r4
                androidx.appcompat.widget.E.a.f7787c = r5
                androidx.appcompat.widget.E.a.f7788d = r6
                androidx.appcompat.widget.E.a.f7789e = r7
                androidx.appcompat.widget.E.a.f7790f = r3
                androidx.appcompat.widget.E.a.f7785a = r0
                goto L6f
            L63:
                androidx.appcompat.widget.E.a.f7786b = r1
                androidx.appcompat.widget.E.a.f7787c = r1
                androidx.appcompat.widget.E.a.f7788d = r1
                androidx.appcompat.widget.E.a.f7789e = r1
                androidx.appcompat.widget.E.a.f7790f = r1
                androidx.appcompat.widget.E.a.f7785a = r2
            L6f:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.E.a.<clinit>():void");
        }

        static android.graphics.Rect a(android.graphics.drawable.Drawable drawable) {
            if (android.os.Build.VERSION.SDK_INT < 29 && f7785a) {
                try {
                    java.lang.Object invoke = f7786b.invoke(drawable, null);
                    if (invoke != null) {
                        return new android.graphics.Rect(f7787c.getInt(invoke), f7788d.getInt(invoke), f7789e.getInt(invoke), f7790f.getInt(invoke));
                    }
                } catch (java.lang.IllegalAccessException | java.lang.reflect.InvocationTargetException unused) {
                }
            }
            return androidx.appcompat.widget.E.f7784c;
        }
    }

    static class b {
        static android.graphics.Insets a(android.graphics.drawable.Drawable drawable) {
            return drawable.getOpticalInsets();
        }
    }

    public static boolean a(android.graphics.drawable.Drawable drawable) {
        return true;
    }

    static void b(android.graphics.drawable.Drawable drawable) {
        java.lang.String name = drawable.getClass().getName();
        int i9 = android.os.Build.VERSION.SDK_INT;
        if (i9 == 21 && "android.graphics.drawable.VectorDrawable".equals(name)) {
            c(drawable);
        } else {
            if (i9 < 29 || i9 >= 31 || !"android.graphics.drawable.ColorStateListDrawable".equals(name)) {
                return;
            }
            c(drawable);
        }
    }

    private static void c(android.graphics.drawable.Drawable drawable) {
        int[] state = drawable.getState();
        if (state == null || state.length == 0) {
            drawable.setState(f7782a);
        } else {
            drawable.setState(f7783b);
        }
        drawable.setState(state);
    }

    public static android.graphics.Rect d(android.graphics.drawable.Drawable drawable) {
        int i9;
        int i10;
        int i11;
        int i12;
        if (android.os.Build.VERSION.SDK_INT < 29) {
            return androidx.appcompat.widget.E.a.a(N.a.q(drawable));
        }
        android.graphics.Insets a9 = androidx.appcompat.widget.E.b.a(drawable);
        i9 = a9.left;
        i10 = a9.top;
        i11 = a9.right;
        i12 = a9.bottom;
        return new android.graphics.Rect(i9, i10, i11, i12);
    }

    public static android.graphics.PorterDuff.Mode e(int i9, android.graphics.PorterDuff.Mode mode) {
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
}
