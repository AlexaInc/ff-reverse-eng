package M;

/* loaded from: /home/user/ff_apk/classes.dex */
public class k extends M.i {

    /* renamed from: g, reason: collision with root package name */
    protected final java.lang.Class f2338g;

    /* renamed from: h, reason: collision with root package name */
    protected final java.lang.reflect.Constructor f2339h;

    /* renamed from: i, reason: collision with root package name */
    protected final java.lang.reflect.Method f2340i;

    /* renamed from: j, reason: collision with root package name */
    protected final java.lang.reflect.Method f2341j;

    /* renamed from: k, reason: collision with root package name */
    protected final java.lang.reflect.Method f2342k;

    /* renamed from: l, reason: collision with root package name */
    protected final java.lang.reflect.Method f2343l;

    /* renamed from: m, reason: collision with root package name */
    protected final java.lang.reflect.Method f2344m;

    public k() {
        java.lang.Class cls;
        java.lang.reflect.Constructor constructor;
        java.lang.reflect.Method method;
        java.lang.reflect.Method method2;
        java.lang.reflect.Method method3;
        java.lang.reflect.Method method4;
        java.lang.reflect.Method method5;
        try {
            cls = w();
            constructor = x(cls);
            method = t(cls);
            method2 = u(cls);
            method3 = y(cls);
            method4 = s(cls);
            method5 = v(cls);
        } catch (java.lang.ClassNotFoundException | java.lang.NoSuchMethodException e9) {
            android.util.Log.e("TypefaceCompatApi26Impl", "Unable to collect necessary methods for class " + e9.getClass().getName(), e9);
            cls = null;
            constructor = null;
            method = null;
            method2 = null;
            method3 = null;
            method4 = null;
            method5 = null;
        }
        this.f2338g = cls;
        this.f2339h = constructor;
        this.f2340i = method;
        this.f2341j = method2;
        this.f2342k = method3;
        this.f2343l = method4;
        this.f2344m = method5;
    }

    private java.lang.Object m() {
        try {
            return this.f2339h.newInstance(null);
        } catch (java.lang.IllegalAccessException | java.lang.InstantiationException | java.lang.reflect.InvocationTargetException unused) {
            return null;
        }
    }

    private void n(java.lang.Object obj) {
        try {
            this.f2343l.invoke(obj, null);
        } catch (java.lang.IllegalAccessException | java.lang.reflect.InvocationTargetException unused) {
        }
    }

    private boolean o(android.content.Context context, java.lang.Object obj, java.lang.String str, int i9, int i10, int i11, android.graphics.fonts.FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((java.lang.Boolean) this.f2340i.invoke(obj, context.getAssets(), str, 0, java.lang.Boolean.FALSE, java.lang.Integer.valueOf(i9), java.lang.Integer.valueOf(i10), java.lang.Integer.valueOf(i11), fontVariationAxisArr)).booleanValue();
        } catch (java.lang.IllegalAccessException | java.lang.reflect.InvocationTargetException unused) {
            return false;
        }
    }

    private boolean p(java.lang.Object obj, java.nio.ByteBuffer byteBuffer, int i9, int i10, int i11) {
        try {
            return ((java.lang.Boolean) this.f2341j.invoke(obj, byteBuffer, java.lang.Integer.valueOf(i9), null, java.lang.Integer.valueOf(i10), java.lang.Integer.valueOf(i11))).booleanValue();
        } catch (java.lang.IllegalAccessException | java.lang.reflect.InvocationTargetException unused) {
            return false;
        }
    }

    private boolean q(java.lang.Object obj) {
        try {
            return ((java.lang.Boolean) this.f2342k.invoke(obj, null)).booleanValue();
        } catch (java.lang.IllegalAccessException | java.lang.reflect.InvocationTargetException unused) {
            return false;
        }
    }

    private boolean r() {
        if (this.f2340i == null) {
            android.util.Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        return this.f2340i != null;
    }

    @Override // M.i, M.n
    public android.graphics.Typeface a(android.content.Context context, L.e.c cVar, android.content.res.Resources resources, int i9) {
        if (!r()) {
            return super.a(context, cVar, resources, i9);
        }
        java.lang.Object m9 = m();
        if (m9 == null) {
            return null;
        }
        L.e.d[] a9 = cVar.a();
        int length = a9.length;
        int i10 = 0;
        while (i10 < length) {
            L.e.d dVar = a9[i10];
            java.lang.String a10 = dVar.a();
            int c9 = dVar.c();
            int e9 = dVar.e();
            boolean f9 = dVar.f();
            android.content.Context context2 = context;
            if (!o(context2, m9, a10, c9, e9, f9 ? 1 : 0, android.graphics.fonts.FontVariationAxis.fromFontVariationSettings(dVar.d()))) {
                n(m9);
                return null;
            }
            i10++;
            context = context2;
        }
        if (q(m9)) {
            return j(m9);
        }
        return null;
    }

    @Override // M.i, M.n
    public android.graphics.Typeface b(android.content.Context context, android.os.CancellationSignal cancellationSignal, S.l.b[] bVarArr, int i9) {
        android.graphics.Typeface j9;
        java.lang.Object obj;
        if (bVarArr.length < 1) {
            return null;
        }
        if (r()) {
            java.util.Map h9 = M.o.h(context, bVarArr, cancellationSignal);
            java.lang.Object m9 = m();
            if (m9 == null) {
                return null;
            }
            int length = bVarArr.length;
            int i10 = 0;
            boolean z9 = false;
            while (i10 < length) {
                S.l.b bVar = bVarArr[i10];
                java.nio.ByteBuffer byteBuffer = (java.nio.ByteBuffer) h9.get(bVar.d());
                if (byteBuffer == null) {
                    obj = m9;
                } else {
                    boolean p9 = p(m9, byteBuffer, bVar.c(), bVar.e(), bVar.f() ? 1 : 0);
                    obj = m9;
                    if (!p9) {
                        n(obj);
                        return null;
                    }
                    z9 = true;
                }
                i10++;
                m9 = obj;
            }
            java.lang.Object obj2 = m9;
            if (!z9) {
                n(obj2);
                return null;
            }
            if (q(obj2) && (j9 = j(obj2)) != null) {
                return android.graphics.Typeface.create(j9, i9);
            }
            return null;
        }
        S.l.b h10 = h(bVarArr, i9);
        try {
            android.os.ParcelFileDescriptor openFileDescriptor = context.getContentResolver().openFileDescriptor(h10.d(), "r", cancellationSignal);
            if (openFileDescriptor == null) {
                if (openFileDescriptor != null) {
                    openFileDescriptor.close();
                }
                return null;
            }
            try {
                android.graphics.Typeface build = new android.graphics.Typeface.Builder(openFileDescriptor.getFileDescriptor()).setWeight(h10.e()).setItalic(h10.f()).build();
                openFileDescriptor.close();
                return build;
            } finally {
            }
        } catch (java.io.IOException unused) {
            return null;
        }
    }

    @Override // M.n
    public /* bridge */ /* synthetic */ android.graphics.Typeface c(android.content.Context context, android.os.CancellationSignal cancellationSignal, java.util.List list, int i9) {
        return super.c(context, cancellationSignal, list, i9);
    }

    @Override // M.n
    public android.graphics.Typeface e(android.content.Context context, android.content.res.Resources resources, int i9, java.lang.String str, int i10) {
        if (!r()) {
            return super.e(context, resources, i9, str, i10);
        }
        java.lang.Object m9 = m();
        if (m9 == null) {
            return null;
        }
        if (!o(context, m9, str, 0, -1, -1, null)) {
            n(m9);
            return null;
        }
        if (q(m9)) {
            return j(m9);
        }
        return null;
    }

    protected android.graphics.Typeface j(java.lang.Object obj) {
        try {
            java.lang.Object newInstance = java.lang.reflect.Array.newInstance((java.lang.Class<?>) this.f2338g, 1);
            java.lang.reflect.Array.set(newInstance, 0, obj);
            return (android.graphics.Typeface) this.f2344m.invoke(null, newInstance, -1, -1);
        } catch (java.lang.IllegalAccessException | java.lang.reflect.InvocationTargetException unused) {
            return null;
        }
    }

    protected java.lang.reflect.Method s(java.lang.Class cls) {
        return cls.getMethod("abortCreation", null);
    }

    protected java.lang.reflect.Method t(java.lang.Class cls) {
        java.lang.Class<?> cls2 = java.lang.Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", android.content.res.AssetManager.class, java.lang.String.class, cls2, java.lang.Boolean.TYPE, cls2, cls2, cls2, android.graphics.fonts.FontVariationAxis[].class);
    }

    protected java.lang.reflect.Method u(java.lang.Class cls) {
        java.lang.Class<?> cls2 = java.lang.Integer.TYPE;
        return cls.getMethod("addFontFromBuffer", java.nio.ByteBuffer.class, cls2, android.graphics.fonts.FontVariationAxis[].class, cls2, cls2);
    }

    protected java.lang.reflect.Method v(java.lang.Class cls) {
        java.lang.Class cls2 = java.lang.Integer.TYPE;
        java.lang.reflect.Method declaredMethod = android.graphics.Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", java.lang.reflect.Array.newInstance((java.lang.Class<?>) cls, 1).getClass(), cls2, cls2);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }

    protected java.lang.Class w() {
        return java.lang.Class.forName("android.graphics.FontFamily");
    }

    protected java.lang.reflect.Constructor x(java.lang.Class cls) {
        return cls.getConstructor(null);
    }

    protected java.lang.reflect.Method y(java.lang.Class cls) {
        return cls.getMethod("freeze", null);
    }
}
