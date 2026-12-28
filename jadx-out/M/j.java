package M;

/* loaded from: /home/user/ff_apk/classes.dex */
class j extends M.n {

    /* renamed from: b, reason: collision with root package name */
    private static final java.lang.Class f2334b;

    /* renamed from: c, reason: collision with root package name */
    private static final java.lang.reflect.Constructor f2335c;

    /* renamed from: d, reason: collision with root package name */
    private static final java.lang.reflect.Method f2336d;

    /* renamed from: e, reason: collision with root package name */
    private static final java.lang.reflect.Method f2337e;

    static {
        java.lang.reflect.Method method;
        java.lang.Class<?> cls;
        java.lang.reflect.Method method2;
        java.lang.reflect.Constructor<?> constructor = null;
        try {
            cls = java.lang.Class.forName("android.graphics.FontFamily");
            java.lang.reflect.Constructor<?> constructor2 = cls.getConstructor(null);
            java.lang.Class<?> cls2 = java.lang.Integer.TYPE;
            method2 = cls.getMethod("addFontWeightStyle", java.nio.ByteBuffer.class, cls2, java.util.List.class, cls2, java.lang.Boolean.TYPE);
            method = android.graphics.Typeface.class.getMethod("createFromFamiliesWithDefault", java.lang.reflect.Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (java.lang.ClassNotFoundException | java.lang.NoSuchMethodException e9) {
            android.util.Log.e("TypefaceCompatApi24Impl", e9.getClass().getName(), e9);
            method = null;
            cls = null;
            method2 = null;
        }
        f2335c = constructor;
        f2334b = cls;
        f2336d = method2;
        f2337e = method;
    }

    j() {
    }

    private static boolean i(java.lang.Object obj, java.nio.ByteBuffer byteBuffer, int i9, int i10, boolean z9) {
        try {
            return ((java.lang.Boolean) f2336d.invoke(obj, byteBuffer, java.lang.Integer.valueOf(i9), null, java.lang.Integer.valueOf(i10), java.lang.Boolean.valueOf(z9))).booleanValue();
        } catch (java.lang.IllegalAccessException | java.lang.reflect.InvocationTargetException unused) {
            return false;
        }
    }

    private static android.graphics.Typeface j(java.lang.Object obj) {
        try {
            java.lang.Object newInstance = java.lang.reflect.Array.newInstance((java.lang.Class<?>) f2334b, 1);
            java.lang.reflect.Array.set(newInstance, 0, obj);
            return (android.graphics.Typeface) f2337e.invoke(null, newInstance);
        } catch (java.lang.IllegalAccessException | java.lang.reflect.InvocationTargetException unused) {
            return null;
        }
    }

    public static boolean k() {
        java.lang.reflect.Method method = f2336d;
        if (method == null) {
            android.util.Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
        }
        return method != null;
    }

    private static java.lang.Object l() {
        try {
            return f2335c.newInstance(null);
        } catch (java.lang.IllegalAccessException | java.lang.InstantiationException | java.lang.reflect.InvocationTargetException unused) {
            return null;
        }
    }

    @Override // M.n
    public android.graphics.Typeface a(android.content.Context context, L.e.c cVar, android.content.res.Resources resources, int i9) {
        java.lang.Object l9 = l();
        if (l9 == null) {
            return null;
        }
        for (L.e.d dVar : cVar.a()) {
            java.nio.ByteBuffer b9 = M.o.b(context, resources, dVar.b());
            if (b9 == null || !i(l9, b9, dVar.c(), dVar.e(), dVar.f())) {
                return null;
            }
        }
        return j(l9);
    }

    @Override // M.n
    public android.graphics.Typeface b(android.content.Context context, android.os.CancellationSignal cancellationSignal, S.l.b[] bVarArr, int i9) {
        java.lang.Object l9 = l();
        if (l9 == null) {
            return null;
        }
        y.i iVar = new y.i();
        for (S.l.b bVar : bVarArr) {
            android.net.Uri d9 = bVar.d();
            java.nio.ByteBuffer byteBuffer = (java.nio.ByteBuffer) iVar.get(d9);
            if (byteBuffer == null) {
                byteBuffer = M.o.f(context, cancellationSignal, d9);
                iVar.put(d9, byteBuffer);
            }
            if (byteBuffer == null || !i(l9, byteBuffer, bVar.c(), bVar.e(), bVar.f())) {
                return null;
            }
        }
        android.graphics.Typeface j9 = j(l9);
        if (j9 == null) {
            return null;
        }
        return android.graphics.Typeface.create(j9, i9);
    }
}
