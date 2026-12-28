package L;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class h {

    /* renamed from: a, reason: collision with root package name */
    private static final java.lang.ThreadLocal f2041a = new java.lang.ThreadLocal();

    /* renamed from: b, reason: collision with root package name */
    private static final java.util.WeakHashMap f2042b = new java.util.WeakHashMap(0);

    /* renamed from: c, reason: collision with root package name */
    private static final java.lang.Object f2043c = new java.lang.Object();

    static class a {
        static android.graphics.drawable.Drawable a(android.content.res.Resources resources, int i9, android.content.res.Resources.Theme theme) {
            return resources.getDrawable(i9, theme);
        }

        static android.graphics.drawable.Drawable b(android.content.res.Resources resources, int i9, int i10, android.content.res.Resources.Theme theme) {
            return resources.getDrawableForDensity(i9, i10, theme);
        }
    }

    static class b {
        static android.content.res.ColorStateList a(android.content.res.Resources resources, int i9, android.content.res.Resources.Theme theme) {
            return resources.getColorStateList(i9, theme);
        }
    }

    private static class c {

        /* renamed from: a, reason: collision with root package name */
        final android.content.res.ColorStateList f2044a;

        /* renamed from: b, reason: collision with root package name */
        final android.content.res.Configuration f2045b;

        /* renamed from: c, reason: collision with root package name */
        final int f2046c;

        c(android.content.res.ColorStateList colorStateList, android.content.res.Configuration configuration, android.content.res.Resources.Theme theme) {
            this.f2044a = colorStateList;
            this.f2045b = configuration;
            this.f2046c = theme == null ? 0 : theme.hashCode();
        }
    }

    private static final class d {

        /* renamed from: a, reason: collision with root package name */
        final android.content.res.Resources f2047a;

        /* renamed from: b, reason: collision with root package name */
        final android.content.res.Resources.Theme f2048b;

        d(android.content.res.Resources resources, android.content.res.Resources.Theme theme) {
            this.f2047a = resources;
            this.f2048b = theme;
        }

        public boolean equals(java.lang.Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && L.h.d.class == obj.getClass()) {
                L.h.d dVar = (L.h.d) obj;
                if (this.f2047a.equals(dVar.f2047a) && V.b.a(this.f2048b, dVar.f2048b)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return V.b.b(this.f2047a, this.f2048b);
        }
    }

    public static abstract class e {
        public static android.os.Handler e(android.os.Handler handler) {
            return handler == null ? new android.os.Handler(android.os.Looper.getMainLooper()) : handler;
        }

        public final void c(final int i9, android.os.Handler handler) {
            e(handler).post(new java.lang.Runnable() { // from class: L.j
                @Override // java.lang.Runnable
                public final void run() {
                    L.h.e.this.f(i9);
                }
            });
        }

        public final void d(final android.graphics.Typeface typeface, android.os.Handler handler) {
            e(handler).post(new java.lang.Runnable() { // from class: L.i
                @Override // java.lang.Runnable
                public final void run() {
                    L.h.e.this.g(typeface);
                }
            });
        }

        public abstract void f(int i9);

        public abstract void g(android.graphics.Typeface typeface);
    }

    public static final class f {

        static class a {

            /* renamed from: a, reason: collision with root package name */
            private static final java.lang.Object f2049a = new java.lang.Object();

            /* renamed from: b, reason: collision with root package name */
            private static java.lang.reflect.Method f2050b;

            /* renamed from: c, reason: collision with root package name */
            private static boolean f2051c;

            static void a(android.content.res.Resources.Theme theme) {
                synchronized (f2049a) {
                    if (!f2051c) {
                        try {
                            java.lang.reflect.Method declaredMethod = android.content.res.Resources.Theme.class.getDeclaredMethod("rebase", null);
                            f2050b = declaredMethod;
                            declaredMethod.setAccessible(true);
                        } catch (java.lang.NoSuchMethodException e9) {
                            android.util.Log.i("ResourcesCompat", "Failed to retrieve rebase() method", e9);
                        }
                        f2051c = true;
                    }
                    java.lang.reflect.Method method = f2050b;
                    if (method != null) {
                        try {
                            method.invoke(theme, null);
                        } catch (java.lang.IllegalAccessException | java.lang.reflect.InvocationTargetException e10) {
                            android.util.Log.i("ResourcesCompat", "Failed to invoke rebase() method via reflection", e10);
                            f2050b = null;
                        }
                    }
                }
            }
        }

        static class b {
            static void a(android.content.res.Resources.Theme theme) {
                theme.rebase();
            }
        }

        public static void a(android.content.res.Resources.Theme theme) {
            int i9 = android.os.Build.VERSION.SDK_INT;
            if (i9 >= 29) {
                L.h.f.b.a(theme);
            } else if (i9 >= 23) {
                L.h.f.a.a(theme);
            }
        }
    }

    private static void a(L.h.d dVar, int i9, android.content.res.ColorStateList colorStateList, android.content.res.Resources.Theme theme) {
        synchronized (f2043c) {
            try {
                java.util.WeakHashMap weakHashMap = f2042b;
                android.util.SparseArray sparseArray = (android.util.SparseArray) weakHashMap.get(dVar);
                if (sparseArray == null) {
                    sparseArray = new android.util.SparseArray();
                    weakHashMap.put(dVar, sparseArray);
                }
                sparseArray.append(i9, new L.h.c(colorStateList, dVar.f2047a.getConfiguration(), theme));
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x003c, code lost:
    
        if (r2.f2046c == r5.hashCode()) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static android.content.res.ColorStateList b(L.h.d r5, int r6) {
        /*
            java.lang.Object r0 = L.h.f2043c
            monitor-enter(r0)
            java.util.WeakHashMap r1 = L.h.f2042b     // Catch: java.lang.Throwable -> L32
            java.lang.Object r1 = r1.get(r5)     // Catch: java.lang.Throwable -> L32
            android.util.SparseArray r1 = (android.util.SparseArray) r1     // Catch: java.lang.Throwable -> L32
            if (r1 == 0) goto L45
            int r2 = r1.size()     // Catch: java.lang.Throwable -> L32
            if (r2 <= 0) goto L45
            java.lang.Object r2 = r1.get(r6)     // Catch: java.lang.Throwable -> L32
            L.h$c r2 = (L.h.c) r2     // Catch: java.lang.Throwable -> L32
            if (r2 == 0) goto L45
            android.content.res.Configuration r3 = r2.f2045b     // Catch: java.lang.Throwable -> L32
            android.content.res.Resources r4 = r5.f2047a     // Catch: java.lang.Throwable -> L32
            android.content.res.Configuration r4 = r4.getConfiguration()     // Catch: java.lang.Throwable -> L32
            boolean r3 = r3.equals(r4)     // Catch: java.lang.Throwable -> L32
            if (r3 == 0) goto L42
            android.content.res.Resources$Theme r5 = r5.f2048b     // Catch: java.lang.Throwable -> L32
            if (r5 != 0) goto L34
            int r3 = r2.f2046c     // Catch: java.lang.Throwable -> L32
            if (r3 == 0) goto L3e
            goto L34
        L32:
            r5 = move-exception
            goto L48
        L34:
            if (r5 == 0) goto L42
            int r3 = r2.f2046c     // Catch: java.lang.Throwable -> L32
            int r5 = r5.hashCode()     // Catch: java.lang.Throwable -> L32
            if (r3 != r5) goto L42
        L3e:
            android.content.res.ColorStateList r5 = r2.f2044a     // Catch: java.lang.Throwable -> L32
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L32
            return r5
        L42:
            r1.remove(r6)     // Catch: java.lang.Throwable -> L32
        L45:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L32
            r5 = 0
            return r5
        L48:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L32
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: L.h.b(L.h$d, int):android.content.res.ColorStateList");
    }

    public static android.graphics.Typeface c(android.content.Context context, int i9) {
        if (context.isRestricted()) {
            return null;
        }
        return m(context, i9, new android.util.TypedValue(), 0, null, null, false, true);
    }

    public static android.content.res.ColorStateList d(android.content.res.Resources resources, int i9, android.content.res.Resources.Theme theme) {
        L.h.d dVar = new L.h.d(resources, theme);
        android.content.res.ColorStateList b9 = b(dVar, i9);
        if (b9 != null) {
            return b9;
        }
        android.content.res.ColorStateList k9 = k(resources, i9, theme);
        if (k9 == null) {
            return android.os.Build.VERSION.SDK_INT >= 23 ? L.h.b.a(resources, i9, theme) : resources.getColorStateList(i9);
        }
        a(dVar, i9, k9, theme);
        return k9;
    }

    public static android.graphics.drawable.Drawable e(android.content.res.Resources resources, int i9, android.content.res.Resources.Theme theme) {
        return L.h.a.a(resources, i9, theme);
    }

    public static android.graphics.drawable.Drawable f(android.content.res.Resources resources, int i9, int i10, android.content.res.Resources.Theme theme) {
        return L.h.a.b(resources, i9, i10, theme);
    }

    public static android.graphics.Typeface g(android.content.Context context, int i9) {
        if (context.isRestricted()) {
            return null;
        }
        return m(context, i9, new android.util.TypedValue(), 0, null, null, false, false);
    }

    public static android.graphics.Typeface h(android.content.Context context, int i9, android.util.TypedValue typedValue, int i10, L.h.e eVar) {
        if (context.isRestricted()) {
            return null;
        }
        return m(context, i9, typedValue, i10, eVar, null, true, false);
    }

    public static void i(android.content.Context context, int i9, L.h.e eVar, android.os.Handler handler) {
        V.g.g(eVar);
        if (context.isRestricted()) {
            eVar.c(-4, handler);
        } else {
            m(context, i9, new android.util.TypedValue(), 0, eVar, handler, false, false);
        }
    }

    private static android.util.TypedValue j() {
        java.lang.ThreadLocal threadLocal = f2041a;
        android.util.TypedValue typedValue = (android.util.TypedValue) threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        android.util.TypedValue typedValue2 = new android.util.TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }

    private static android.content.res.ColorStateList k(android.content.res.Resources resources, int i9, android.content.res.Resources.Theme theme) {
        if (l(resources, i9)) {
            return null;
        }
        try {
            return L.c.a(resources, resources.getXml(i9), theme);
        } catch (java.lang.Exception e9) {
            android.util.Log.w("ResourcesCompat", "Failed to inflate ColorStateList, leaving it to the framework", e9);
            return null;
        }
    }

    private static boolean l(android.content.res.Resources resources, int i9) {
        android.util.TypedValue j9 = j();
        resources.getValue(i9, j9, true);
        int i10 = j9.type;
        return i10 >= 28 && i10 <= 31;
    }

    private static android.graphics.Typeface m(android.content.Context context, int i9, android.util.TypedValue typedValue, int i10, L.h.e eVar, android.os.Handler handler, boolean z9, boolean z10) {
        android.content.res.Resources resources = context.getResources();
        resources.getValue(i9, typedValue, true);
        android.graphics.Typeface n9 = n(context, resources, typedValue, i9, i10, eVar, handler, z9, z10);
        if (n9 != null || eVar != null || z10) {
            return n9;
        }
        throw new android.content.res.Resources.NotFoundException("Font resource ID #0x" + java.lang.Integer.toHexString(i9) + " could not be retrieved.");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static android.graphics.Typeface n(android.content.Context r13, android.content.res.Resources r14, android.util.TypedValue r15, int r16, int r17, L.h.e r18, android.os.Handler r19, boolean r20, boolean r21) {
        /*
            Method dump skipped, instructions count: 230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: L.h.n(android.content.Context, android.content.res.Resources, android.util.TypedValue, int, int, L.h$e, android.os.Handler, boolean, boolean):android.graphics.Typeface");
    }
}
