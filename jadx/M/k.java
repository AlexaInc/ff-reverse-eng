package M;

import L.e;
import S.l;
import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class k extends i {

    /* renamed from: g, reason: collision with root package name */
    protected final Class f1290g;

    /* renamed from: h, reason: collision with root package name */
    protected final Constructor f1291h;

    /* renamed from: i, reason: collision with root package name */
    protected final Method f1292i;

    /* renamed from: j, reason: collision with root package name */
    protected final Method f1293j;

    /* renamed from: k, reason: collision with root package name */
    protected final Method f1294k;

    /* renamed from: l, reason: collision with root package name */
    protected final Method f1295l;

    /* renamed from: m, reason: collision with root package name */
    protected final Method f1296m;

    public k() {
        Class cls;
        Constructor constructor;
        Method method;
        Method method2;
        Method method3;
        Method method4;
        Method method5;
        try {
            cls = w();
            constructor = x(cls);
            method = t(cls);
            method2 = u(cls);
            method3 = y(cls);
            method4 = s(cls);
            method5 = v(cls);
        } catch (ClassNotFoundException | NoSuchMethodException e5) {
            Log.e("TypefaceCompatApi26Impl", "Unable to collect necessary methods for class " + e5.getClass().getName(), e5);
            cls = null;
            constructor = null;
            method = null;
            method2 = null;
            method3 = null;
            method4 = null;
            method5 = null;
        }
        this.f1290g = cls;
        this.f1291h = constructor;
        this.f1292i = method;
        this.f1293j = method2;
        this.f1294k = method3;
        this.f1295l = method4;
        this.f1296m = method5;
    }

    private Object m() {
        try {
            return this.f1291h.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    private void n(Object obj) {
        try {
            this.f1295l.invoke(obj, null);
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }

    private boolean o(Context context, Object obj, String str, int i5, int i6, int i7, FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.f1292i.invoke(obj, context.getAssets(), str, 0, Boolean.FALSE, Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i7), fontVariationAxisArr)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    private boolean p(Object obj, ByteBuffer byteBuffer, int i5, int i6, int i7) {
        try {
            return ((Boolean) this.f1293j.invoke(obj, byteBuffer, Integer.valueOf(i5), null, Integer.valueOf(i6), Integer.valueOf(i7))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    private boolean q(Object obj) {
        try {
            return ((Boolean) this.f1294k.invoke(obj, null)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    private boolean r() {
        if (this.f1292i == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        return this.f1292i != null;
    }

    @Override // M.i, M.n
    public Typeface a(Context context, e.c cVar, Resources resources, int i5) {
        if (!r()) {
            return super.a(context, cVar, resources, i5);
        }
        Object m5 = m();
        if (m5 == null) {
            return null;
        }
        e.d[] a5 = cVar.a();
        int length = a5.length;
        int i6 = 0;
        while (i6 < length) {
            e.d dVar = a5[i6];
            String a6 = dVar.a();
            int c5 = dVar.c();
            int e5 = dVar.e();
            boolean f5 = dVar.f();
            Context context2 = context;
            if (!o(context2, m5, a6, c5, e5, f5 ? 1 : 0, FontVariationAxis.fromFontVariationSettings(dVar.d()))) {
                n(m5);
                return null;
            }
            i6++;
            context = context2;
        }
        if (q(m5)) {
            return j(m5);
        }
        return null;
    }

    @Override // M.i, M.n
    public Typeface b(Context context, CancellationSignal cancellationSignal, l.b[] bVarArr, int i5) {
        Typeface j5;
        Object obj;
        if (bVarArr.length < 1) {
            return null;
        }
        if (r()) {
            Map h5 = o.h(context, bVarArr, cancellationSignal);
            Object m5 = m();
            if (m5 == null) {
                return null;
            }
            int length = bVarArr.length;
            int i6 = 0;
            boolean z5 = false;
            while (i6 < length) {
                l.b bVar = bVarArr[i6];
                ByteBuffer byteBuffer = (ByteBuffer) h5.get(bVar.d());
                if (byteBuffer == null) {
                    obj = m5;
                } else {
                    boolean p5 = p(m5, byteBuffer, bVar.c(), bVar.e(), bVar.f() ? 1 : 0);
                    obj = m5;
                    if (!p5) {
                        n(obj);
                        return null;
                    }
                    z5 = true;
                }
                i6++;
                m5 = obj;
            }
            Object obj2 = m5;
            if (!z5) {
                n(obj2);
                return null;
            }
            if (q(obj2) && (j5 = j(obj2)) != null) {
                return Typeface.create(j5, i5);
            }
            return null;
        }
        l.b h6 = h(bVarArr, i5);
        try {
            ParcelFileDescriptor openFileDescriptor = context.getContentResolver().openFileDescriptor(h6.d(), "r", cancellationSignal);
            if (openFileDescriptor == null) {
                if (openFileDescriptor != null) {
                    openFileDescriptor.close();
                }
                return null;
            }
            try {
                Typeface build = new Typeface.Builder(openFileDescriptor.getFileDescriptor()).setWeight(h6.e()).setItalic(h6.f()).build();
                openFileDescriptor.close();
                return build;
            } finally {
            }
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // M.n
    public /* bridge */ /* synthetic */ Typeface c(Context context, CancellationSignal cancellationSignal, List list, int i5) {
        return super.c(context, cancellationSignal, list, i5);
    }

    @Override // M.n
    public Typeface e(Context context, Resources resources, int i5, String str, int i6) {
        if (!r()) {
            return super.e(context, resources, i5, str, i6);
        }
        Object m5 = m();
        if (m5 == null) {
            return null;
        }
        if (!o(context, m5, str, 0, -1, -1, null)) {
            n(m5);
            return null;
        }
        if (q(m5)) {
            return j(m5);
        }
        return null;
    }

    protected Typeface j(Object obj) {
        try {
            Object newInstance = Array.newInstance((Class<?>) this.f1290g, 1);
            Array.set(newInstance, 0, obj);
            return (Typeface) this.f1296m.invoke(null, newInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    protected Method s(Class cls) {
        return cls.getMethod("abortCreation", null);
    }

    protected Method t(Class cls) {
        Class<?> cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, cls2, Boolean.TYPE, cls2, cls2, cls2, FontVariationAxis[].class);
    }

    protected Method u(Class cls) {
        Class<?> cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromBuffer", ByteBuffer.class, cls2, FontVariationAxis[].class, cls2, cls2);
    }

    protected Method v(Class cls) {
        Class cls2 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", Array.newInstance((Class<?>) cls, 1).getClass(), cls2, cls2);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }

    protected Class w() {
        return Class.forName("android.graphics.FontFamily");
    }

    protected Constructor x(Class cls) {
        return cls.getConstructor(null);
    }

    protected Method y(Class cls) {
        return cls.getMethod("freeze", null);
    }
}
