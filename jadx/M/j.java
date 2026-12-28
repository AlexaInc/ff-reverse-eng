package M;

import L.e;
import S.l;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import android.util.Log;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class j extends n {

    /* renamed from: b, reason: collision with root package name */
    private static final Class f1286b;

    /* renamed from: c, reason: collision with root package name */
    private static final Constructor f1287c;

    /* renamed from: d, reason: collision with root package name */
    private static final Method f1288d;

    /* renamed from: e, reason: collision with root package name */
    private static final Method f1289e;

    static {
        Method method;
        Class<?> cls;
        Method method2;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            Class<?> cls2 = Integer.TYPE;
            method2 = cls.getMethod("addFontWeightStyle", ByteBuffer.class, cls2, List.class, cls2, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e5) {
            Log.e("TypefaceCompatApi24Impl", e5.getClass().getName(), e5);
            method = null;
            cls = null;
            method2 = null;
        }
        f1287c = constructor;
        f1286b = cls;
        f1288d = method2;
        f1289e = method;
    }

    j() {
    }

    private static boolean i(Object obj, ByteBuffer byteBuffer, int i5, int i6, boolean z5) {
        try {
            return ((Boolean) f1288d.invoke(obj, byteBuffer, Integer.valueOf(i5), null, Integer.valueOf(i6), Boolean.valueOf(z5))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    private static Typeface j(Object obj) {
        try {
            Object newInstance = Array.newInstance((Class<?>) f1286b, 1);
            Array.set(newInstance, 0, obj);
            return (Typeface) f1289e.invoke(null, newInstance);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public static boolean k() {
        Method method = f1288d;
        if (method == null) {
            Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
        }
        return method != null;
    }

    private static Object l() {
        try {
            return f1287c.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    @Override // M.n
    public Typeface a(Context context, e.c cVar, Resources resources, int i5) {
        Object l5 = l();
        if (l5 == null) {
            return null;
        }
        for (e.d dVar : cVar.a()) {
            ByteBuffer b5 = o.b(context, resources, dVar.b());
            if (b5 == null || !i(l5, b5, dVar.c(), dVar.e(), dVar.f())) {
                return null;
            }
        }
        return j(l5);
    }

    @Override // M.n
    public Typeface b(Context context, CancellationSignal cancellationSignal, l.b[] bVarArr, int i5) {
        Object l5 = l();
        if (l5 == null) {
            return null;
        }
        y.i iVar = new y.i();
        for (l.b bVar : bVarArr) {
            Uri d5 = bVar.d();
            ByteBuffer byteBuffer = (ByteBuffer) iVar.get(d5);
            if (byteBuffer == null) {
                byteBuffer = o.f(context, cancellationSignal, d5);
                iVar.put(d5, byteBuffer);
            }
            if (byteBuffer == null || !i(l5, byteBuffer, bVar.c(), bVar.e(), bVar.f())) {
                return null;
            }
        }
        Typeface j5 = j(l5);
        if (j5 == null) {
            return null;
        }
        return Typeface.create(j5, i5);
    }
}
