package androidx.appcompat.app;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class B {

    /* renamed from: a, reason: collision with root package name */
    private static java.lang.reflect.Field f7218a;

    /* renamed from: b, reason: collision with root package name */
    private static boolean f7219b;

    /* renamed from: c, reason: collision with root package name */
    private static java.lang.Class f7220c;

    /* renamed from: d, reason: collision with root package name */
    private static boolean f7221d;

    /* renamed from: e, reason: collision with root package name */
    private static java.lang.reflect.Field f7222e;

    /* renamed from: f, reason: collision with root package name */
    private static boolean f7223f;

    /* renamed from: g, reason: collision with root package name */
    private static java.lang.reflect.Field f7224g;

    /* renamed from: h, reason: collision with root package name */
    private static boolean f7225h;

    static void a(android.content.res.Resources resources) {
        int i9 = android.os.Build.VERSION.SDK_INT;
        if (i9 >= 28) {
            return;
        }
        if (i9 >= 24) {
            d(resources);
        } else if (i9 >= 23) {
            c(resources);
        } else {
            b(resources);
        }
    }

    private static void b(android.content.res.Resources resources) {
        java.util.Map map;
        if (!f7219b) {
            try {
                java.lang.reflect.Field declaredField = android.content.res.Resources.class.getDeclaredField("mDrawableCache");
                f7218a = declaredField;
                declaredField.setAccessible(true);
            } catch (java.lang.NoSuchFieldException e9) {
                android.util.Log.e("ResourcesFlusher", "Could not retrieve Resources#mDrawableCache field", e9);
            }
            f7219b = true;
        }
        java.lang.reflect.Field field = f7218a;
        if (field != null) {
            try {
                map = (java.util.Map) field.get(resources);
            } catch (java.lang.IllegalAccessException e10) {
                android.util.Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mDrawableCache", e10);
                map = null;
            }
            if (map != null) {
                map.clear();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void c(android.content.res.Resources r4) {
        /*
            boolean r0 = androidx.appcompat.app.B.f7219b
            java.lang.String r1 = "ResourcesFlusher"
            if (r0 != 0) goto L1d
            r0 = 1
            java.lang.Class<android.content.res.Resources> r2 = android.content.res.Resources.class
            java.lang.String r3 = "mDrawableCache"
            java.lang.reflect.Field r2 = r2.getDeclaredField(r3)     // Catch: java.lang.NoSuchFieldException -> L15
            androidx.appcompat.app.B.f7218a = r2     // Catch: java.lang.NoSuchFieldException -> L15
            r2.setAccessible(r0)     // Catch: java.lang.NoSuchFieldException -> L15
            goto L1b
        L15:
            r2 = move-exception
            java.lang.String r3 = "Could not retrieve Resources#mDrawableCache field"
            android.util.Log.e(r1, r3, r2)
        L1b:
            androidx.appcompat.app.B.f7219b = r0
        L1d:
            java.lang.reflect.Field r0 = androidx.appcompat.app.B.f7218a
            if (r0 == 0) goto L2c
            java.lang.Object r4 = r0.get(r4)     // Catch: java.lang.IllegalAccessException -> L26
            goto L2d
        L26:
            r4 = move-exception
            java.lang.String r0 = "Could not retrieve value from Resources#mDrawableCache"
            android.util.Log.e(r1, r0, r4)
        L2c:
            r4 = 0
        L2d:
            if (r4 != 0) goto L30
            return
        L30:
            e(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.B.c(android.content.res.Resources):void");
    }

    private static void d(android.content.res.Resources resources) {
        java.lang.Object obj;
        if (!f7225h) {
            try {
                java.lang.reflect.Field declaredField = android.content.res.Resources.class.getDeclaredField("mResourcesImpl");
                f7224g = declaredField;
                declaredField.setAccessible(true);
            } catch (java.lang.NoSuchFieldException e9) {
                android.util.Log.e("ResourcesFlusher", "Could not retrieve Resources#mResourcesImpl field", e9);
            }
            f7225h = true;
        }
        java.lang.reflect.Field field = f7224g;
        if (field == null) {
            return;
        }
        java.lang.Object obj2 = null;
        try {
            obj = field.get(resources);
        } catch (java.lang.IllegalAccessException e10) {
            android.util.Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mResourcesImpl", e10);
            obj = null;
        }
        if (obj == null) {
            return;
        }
        if (!f7219b) {
            try {
                java.lang.reflect.Field declaredField2 = obj.getClass().getDeclaredField("mDrawableCache");
                f7218a = declaredField2;
                declaredField2.setAccessible(true);
            } catch (java.lang.NoSuchFieldException e11) {
                android.util.Log.e("ResourcesFlusher", "Could not retrieve ResourcesImpl#mDrawableCache field", e11);
            }
            f7219b = true;
        }
        java.lang.reflect.Field field2 = f7218a;
        if (field2 != null) {
            try {
                obj2 = field2.get(obj);
            } catch (java.lang.IllegalAccessException e12) {
                android.util.Log.e("ResourcesFlusher", "Could not retrieve value from ResourcesImpl#mDrawableCache", e12);
            }
        }
        if (obj2 != null) {
            e(obj2);
        }
    }

    private static void e(java.lang.Object obj) {
        android.util.LongSparseArray longSparseArray;
        if (!f7221d) {
            try {
                f7220c = java.lang.Class.forName("android.content.res.ThemedResourceCache");
            } catch (java.lang.ClassNotFoundException e9) {
                android.util.Log.e("ResourcesFlusher", "Could not find ThemedResourceCache class", e9);
            }
            f7221d = true;
        }
        java.lang.Class cls = f7220c;
        if (cls == null) {
            return;
        }
        if (!f7223f) {
            try {
                java.lang.reflect.Field declaredField = cls.getDeclaredField("mUnthemedEntries");
                f7222e = declaredField;
                declaredField.setAccessible(true);
            } catch (java.lang.NoSuchFieldException e10) {
                android.util.Log.e("ResourcesFlusher", "Could not retrieve ThemedResourceCache#mUnthemedEntries field", e10);
            }
            f7223f = true;
        }
        java.lang.reflect.Field field = f7222e;
        if (field == null) {
            return;
        }
        try {
            longSparseArray = (android.util.LongSparseArray) field.get(obj);
        } catch (java.lang.IllegalAccessException e11) {
            android.util.Log.e("ResourcesFlusher", "Could not retrieve value from ThemedResourceCache#mUnthemedEntries", e11);
            longSparseArray = null;
        }
        if (longSparseArray != null) {
            longSparseArray.clear();
        }
    }
}
