package M;

/* loaded from: /home/user/ff_apk/classes.dex */
class i extends M.n {

    /* renamed from: b, reason: collision with root package name */
    private static java.lang.Class f2329b;

    /* renamed from: c, reason: collision with root package name */
    private static java.lang.reflect.Constructor f2330c;

    /* renamed from: d, reason: collision with root package name */
    private static java.lang.reflect.Method f2331d;

    /* renamed from: e, reason: collision with root package name */
    private static java.lang.reflect.Method f2332e;

    /* renamed from: f, reason: collision with root package name */
    private static boolean f2333f;

    i() {
    }

    private static boolean i(java.lang.Object obj, java.lang.String str, int i9, boolean z9) {
        l();
        try {
            try {
                return ((java.lang.Boolean) f2331d.invoke(obj, str, java.lang.Integer.valueOf(i9), java.lang.Boolean.valueOf(z9))).booleanValue();
            } catch (java.lang.reflect.InvocationTargetException e9) {
                e = e9;
                throw new java.lang.RuntimeException(e);
            }
        } catch (java.lang.IllegalAccessException | java.lang.reflect.InvocationTargetException e10) {
            e = e10;
        }
    }

    private static android.graphics.Typeface j(java.lang.Object obj) {
        l();
        try {
            java.lang.Object newInstance = java.lang.reflect.Array.newInstance((java.lang.Class<?>) f2329b, 1);
            java.lang.reflect.Array.set(newInstance, 0, obj);
            try {
                return (android.graphics.Typeface) f2332e.invoke(null, newInstance);
            } catch (java.lang.reflect.InvocationTargetException e9) {
                e = e9;
                throw new java.lang.RuntimeException(e);
            }
        } catch (java.lang.IllegalAccessException | java.lang.reflect.InvocationTargetException e10) {
            e = e10;
        }
    }

    private java.io.File k(android.os.ParcelFileDescriptor parcelFileDescriptor) {
        try {
            java.lang.String readlink = android.system.Os.readlink("/proc/self/fd/" + parcelFileDescriptor.getFd());
            if (android.system.OsConstants.S_ISREG(android.system.Os.stat(readlink).st_mode)) {
                return new java.io.File(readlink);
            }
        } catch (android.system.ErrnoException unused) {
        }
        return null;
    }

    private static void l() {
        java.lang.reflect.Method method;
        java.lang.Class<?> cls;
        java.lang.reflect.Method method2;
        if (f2333f) {
            return;
        }
        f2333f = true;
        java.lang.reflect.Constructor<?> constructor = null;
        try {
            cls = java.lang.Class.forName("android.graphics.FontFamily");
            java.lang.reflect.Constructor<?> constructor2 = cls.getConstructor(null);
            method2 = cls.getMethod("addFontWeightStyle", java.lang.String.class, java.lang.Integer.TYPE, java.lang.Boolean.TYPE);
            method = android.graphics.Typeface.class.getMethod("createFromFamiliesWithDefault", java.lang.reflect.Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (java.lang.ClassNotFoundException | java.lang.NoSuchMethodException e9) {
            android.util.Log.e("TypefaceCompatApi21Impl", e9.getClass().getName(), e9);
            method = null;
            cls = null;
            method2 = null;
        }
        f2330c = constructor;
        f2329b = cls;
        f2331d = method2;
        f2332e = method;
    }

    private static java.lang.Object m() {
        l();
        try {
            return f2330c.newInstance(null);
        } catch (java.lang.IllegalAccessException | java.lang.InstantiationException | java.lang.reflect.InvocationTargetException e9) {
            throw new java.lang.RuntimeException(e9);
        }
    }

    @Override // M.n
    public android.graphics.Typeface a(android.content.Context context, L.e.c cVar, android.content.res.Resources resources, int i9) {
        java.lang.Object m9 = m();
        for (L.e.d dVar : cVar.a()) {
            java.io.File e9 = M.o.e(context);
            if (e9 == null) {
                return null;
            }
            try {
                if (!M.o.c(e9, resources, dVar.b())) {
                    return null;
                }
                if (!i(m9, e9.getPath(), dVar.e(), dVar.f())) {
                    return null;
                }
                e9.delete();
            } catch (java.lang.RuntimeException unused) {
                return null;
            } finally {
                e9.delete();
            }
        }
        return j(m9);
    }

    @Override // M.n
    public android.graphics.Typeface b(android.content.Context context, android.os.CancellationSignal cancellationSignal, S.l.b[] bVarArr, int i9) {
        java.io.FileInputStream fileInputStream;
        android.graphics.Typeface d9;
        if (bVarArr.length < 1) {
            return null;
        }
        S.l.b h9 = h(bVarArr, i9);
        try {
            android.os.ParcelFileDescriptor openFileDescriptor = context.getContentResolver().openFileDescriptor(h9.d(), "r", cancellationSignal);
            if (openFileDescriptor == null) {
                if (openFileDescriptor != null) {
                    openFileDescriptor.close();
                }
                return null;
            }
            try {
                java.io.File k9 = k(openFileDescriptor);
                try {
                    if (k9 != null && k9.canRead()) {
                        d9 = android.graphics.Typeface.createFromFile(k9);
                        openFileDescriptor.close();
                        return d9;
                    }
                    d9 = super.d(context, fileInputStream);
                    fileInputStream.close();
                    openFileDescriptor.close();
                    return d9;
                } finally {
                }
                fileInputStream = new java.io.FileInputStream(openFileDescriptor.getFileDescriptor());
            } finally {
            }
        } catch (java.io.IOException unused) {
            return null;
        }
    }
}
