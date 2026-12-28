package L;

import L.h;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class h {

    /* renamed from: a, reason: collision with root package name */
    private static final ThreadLocal f1216a = new ThreadLocal();

    /* renamed from: b, reason: collision with root package name */
    private static final WeakHashMap f1217b = new WeakHashMap(0);

    /* renamed from: c, reason: collision with root package name */
    private static final Object f1218c = new Object();

    static class a {
        static Drawable a(Resources resources, int i5, Resources.Theme theme) {
            return resources.getDrawable(i5, theme);
        }

        static Drawable b(Resources resources, int i5, int i6, Resources.Theme theme) {
            return resources.getDrawableForDensity(i5, i6, theme);
        }
    }

    static class b {
        static ColorStateList a(Resources resources, int i5, Resources.Theme theme) {
            return resources.getColorStateList(i5, theme);
        }
    }

    private static class c {

        /* renamed from: a, reason: collision with root package name */
        final ColorStateList f1219a;

        /* renamed from: b, reason: collision with root package name */
        final Configuration f1220b;

        /* renamed from: c, reason: collision with root package name */
        final int f1221c;

        c(ColorStateList colorStateList, Configuration configuration, Resources.Theme theme) {
            this.f1219a = colorStateList;
            this.f1220b = configuration;
            this.f1221c = theme == null ? 0 : theme.hashCode();
        }
    }

    private static final class d {

        /* renamed from: a, reason: collision with root package name */
        final Resources f1222a;

        /* renamed from: b, reason: collision with root package name */
        final Resources.Theme f1223b;

        d(Resources resources, Resources.Theme theme) {
            this.f1222a = resources;
            this.f1223b = theme;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && d.class == obj.getClass()) {
                d dVar = (d) obj;
                if (this.f1222a.equals(dVar.f1222a) && V.b.a(this.f1223b, dVar.f1223b)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return V.b.b(this.f1222a, this.f1223b);
        }
    }

    public static abstract class e {
        public static Handler e(Handler handler) {
            return handler == null ? new Handler(Looper.getMainLooper()) : handler;
        }

        public final void c(final int i5, Handler handler) {
            e(handler).post(new Runnable() { // from class: L.j
                @Override // java.lang.Runnable
                public final void run() {
                    h.e.this.f(i5);
                }
            });
        }

        public final void d(final Typeface typeface, Handler handler) {
            e(handler).post(new Runnable() { // from class: L.i
                @Override // java.lang.Runnable
                public final void run() {
                    h.e.this.g(typeface);
                }
            });
        }

        public abstract void f(int i5);

        public abstract void g(Typeface typeface);
    }

    public static final class f {

        static class a {

            /* renamed from: a, reason: collision with root package name */
            private static final Object f1224a = new Object();

            /* renamed from: b, reason: collision with root package name */
            private static Method f1225b;

            /* renamed from: c, reason: collision with root package name */
            private static boolean f1226c;

            static void a(Resources.Theme theme) {
                synchronized (f1224a) {
                    if (!f1226c) {
                        try {
                            Method declaredMethod = Resources.Theme.class.getDeclaredMethod("rebase", null);
                            f1225b = declaredMethod;
                            declaredMethod.setAccessible(true);
                        } catch (NoSuchMethodException e5) {
                            Log.i("ResourcesCompat", "Failed to retrieve rebase() method", e5);
                        }
                        f1226c = true;
                    }
                    Method method = f1225b;
                    if (method != null) {
                        try {
                            method.invoke(theme, null);
                        } catch (IllegalAccessException | InvocationTargetException e6) {
                            Log.i("ResourcesCompat", "Failed to invoke rebase() method via reflection", e6);
                            f1225b = null;
                        }
                    }
                }
            }
        }

        static class b {
            static void a(Resources.Theme theme) {
                theme.rebase();
            }
        }

        public static void a(Resources.Theme theme) {
            int i5 = Build.VERSION.SDK_INT;
            if (i5 >= 29) {
                b.a(theme);
            } else if (i5 >= 23) {
                a.a(theme);
            }
        }
    }

    private static void a(d dVar, int i5, ColorStateList colorStateList, Resources.Theme theme) {
        synchronized (f1218c) {
            try {
                WeakHashMap weakHashMap = f1217b;
                SparseArray sparseArray = (SparseArray) weakHashMap.get(dVar);
                if (sparseArray == null) {
                    sparseArray = new SparseArray();
                    weakHashMap.put(dVar, sparseArray);
                }
                sparseArray.append(i5, new c(colorStateList, dVar.f1222a.getConfiguration(), theme));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x003c, code lost:
    
        if (r2.f1221c == r5.hashCode()) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static android.content.res.ColorStateList b(L.h.d r5, int r6) {
        /*
            java.lang.Object r0 = L.h.f1218c
            monitor-enter(r0)
            java.util.WeakHashMap r1 = L.h.f1217b     // Catch: java.lang.Throwable -> L32
            java.lang.Object r1 = r1.get(r5)     // Catch: java.lang.Throwable -> L32
            android.util.SparseArray r1 = (android.util.SparseArray) r1     // Catch: java.lang.Throwable -> L32
            if (r1 == 0) goto L45
            int r2 = r1.size()     // Catch: java.lang.Throwable -> L32
            if (r2 <= 0) goto L45
            java.lang.Object r2 = r1.get(r6)     // Catch: java.lang.Throwable -> L32
            L.h$c r2 = (L.h.c) r2     // Catch: java.lang.Throwable -> L32
            if (r2 == 0) goto L45
            android.content.res.Configuration r3 = r2.f1220b     // Catch: java.lang.Throwable -> L32
            android.content.res.Resources r4 = r5.f1222a     // Catch: java.lang.Throwable -> L32
            android.content.res.Configuration r4 = r4.getConfiguration()     // Catch: java.lang.Throwable -> L32
            boolean r3 = r3.equals(r4)     // Catch: java.lang.Throwable -> L32
            if (r3 == 0) goto L42
            android.content.res.Resources$Theme r5 = r5.f1223b     // Catch: java.lang.Throwable -> L32
            if (r5 != 0) goto L34
            int r3 = r2.f1221c     // Catch: java.lang.Throwable -> L32
            if (r3 == 0) goto L3e
            goto L34
        L32:
            r5 = move-exception
            goto L48
        L34:
            if (r5 == 0) goto L42
            int r3 = r2.f1221c     // Catch: java.lang.Throwable -> L32
            int r5 = r5.hashCode()     // Catch: java.lang.Throwable -> L32
            if (r3 != r5) goto L42
        L3e:
            android.content.res.ColorStateList r5 = r2.f1219a     // Catch: java.lang.Throwable -> L32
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

    public static Typeface c(Context context, int i5) {
        if (context.isRestricted()) {
            return null;
        }
        return m(context, i5, new TypedValue(), 0, null, null, false, true);
    }

    public static ColorStateList d(Resources resources, int i5, Resources.Theme theme) {
        d dVar = new d(resources, theme);
        ColorStateList b5 = b(dVar, i5);
        if (b5 != null) {
            return b5;
        }
        ColorStateList k5 = k(resources, i5, theme);
        if (k5 == null) {
            return Build.VERSION.SDK_INT >= 23 ? b.a(resources, i5, theme) : resources.getColorStateList(i5);
        }
        a(dVar, i5, k5, theme);
        return k5;
    }

    public static Drawable e(Resources resources, int i5, Resources.Theme theme) {
        return a.a(resources, i5, theme);
    }

    public static Drawable f(Resources resources, int i5, int i6, Resources.Theme theme) {
        return a.b(resources, i5, i6, theme);
    }

    public static Typeface g(Context context, int i5) {
        if (context.isRestricted()) {
            return null;
        }
        return m(context, i5, new TypedValue(), 0, null, null, false, false);
    }

    public static Typeface h(Context context, int i5, TypedValue typedValue, int i6, e eVar) {
        if (context.isRestricted()) {
            return null;
        }
        return m(context, i5, typedValue, i6, eVar, null, true, false);
    }

    public static void i(Context context, int i5, e eVar, Handler handler) {
        V.g.g(eVar);
        if (context.isRestricted()) {
            eVar.c(-4, handler);
        } else {
            m(context, i5, new TypedValue(), 0, eVar, handler, false, false);
        }
    }

    private static TypedValue j() {
        ThreadLocal threadLocal = f1216a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }

    private static ColorStateList k(Resources resources, int i5, Resources.Theme theme) {
        if (l(resources, i5)) {
            return null;
        }
        try {
            return L.c.a(resources, resources.getXml(i5), theme);
        } catch (Exception e5) {
            Log.w("ResourcesCompat", "Failed to inflate ColorStateList, leaving it to the framework", e5);
            return null;
        }
    }

    private static boolean l(Resources resources, int i5) {
        TypedValue j5 = j();
        resources.getValue(i5, j5, true);
        int i6 = j5.type;
        return i6 >= 28 && i6 <= 31;
    }

    private static Typeface m(Context context, int i5, TypedValue typedValue, int i6, e eVar, Handler handler, boolean z5, boolean z6) {
        Resources resources = context.getResources();
        resources.getValue(i5, typedValue, true);
        Typeface n5 = n(context, resources, typedValue, i5, i6, eVar, handler, z5, z6);
        if (n5 != null || eVar != null || z6) {
            return n5;
        }
        throw new Resources.NotFoundException("Font resource ID #0x" + Integer.toHexString(i5) + " could not be retrieved.");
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
