package M;

import L.e;
import S.l;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class i extends n {

    /* renamed from: b, reason: collision with root package name */
    private static Class f1281b;

    /* renamed from: c, reason: collision with root package name */
    private static Constructor f1282c;

    /* renamed from: d, reason: collision with root package name */
    private static Method f1283d;

    /* renamed from: e, reason: collision with root package name */
    private static Method f1284e;

    /* renamed from: f, reason: collision with root package name */
    private static boolean f1285f;

    i() {
    }

    private static boolean i(Object obj, String str, int i5, boolean z5) {
        l();
        try {
            try {
                return ((Boolean) f1283d.invoke(obj, str, Integer.valueOf(i5), Boolean.valueOf(z5))).booleanValue();
            } catch (InvocationTargetException e5) {
                e = e5;
                throw new RuntimeException(e);
            }
        } catch (IllegalAccessException | InvocationTargetException e6) {
            e = e6;
        }
    }

    private static Typeface j(Object obj) {
        l();
        try {
            Object newInstance = Array.newInstance((Class<?>) f1281b, 1);
            Array.set(newInstance, 0, obj);
            try {
                return (Typeface) f1284e.invoke(null, newInstance);
            } catch (InvocationTargetException e5) {
                e = e5;
                throw new RuntimeException(e);
            }
        } catch (IllegalAccessException | InvocationTargetException e6) {
            e = e6;
        }
    }

    private File k(ParcelFileDescriptor parcelFileDescriptor) {
        try {
            String readlink = Os.readlink("/proc/self/fd/" + parcelFileDescriptor.getFd());
            if (OsConstants.S_ISREG(Os.stat(readlink).st_mode)) {
                return new File(readlink);
            }
        } catch (ErrnoException unused) {
        }
        return null;
    }

    private static void l() {
        Method method;
        Class<?> cls;
        Method method2;
        if (f1285f) {
            return;
        }
        f1285f = true;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            method2 = cls.getMethod("addFontWeightStyle", String.class, Integer.TYPE, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e5) {
            Log.e("TypefaceCompatApi21Impl", e5.getClass().getName(), e5);
            method = null;
            cls = null;
            method2 = null;
        }
        f1282c = constructor;
        f1281b = cls;
        f1283d = method2;
        f1284e = method;
    }

    private static Object m() {
        l();
        try {
            return f1282c.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e5) {
            throw new RuntimeException(e5);
        }
    }

    @Override // M.n
    public Typeface a(Context context, e.c cVar, Resources resources, int i5) {
        Object m5 = m();
        for (e.d dVar : cVar.a()) {
            File e5 = o.e(context);
            if (e5 == null) {
                return null;
            }
            try {
                if (!o.c(e5, resources, dVar.b())) {
                    return null;
                }
                if (!i(m5, e5.getPath(), dVar.e(), dVar.f())) {
                    return null;
                }
                e5.delete();
            } catch (RuntimeException unused) {
                return null;
            } finally {
                e5.delete();
            }
        }
        return j(m5);
    }

    @Override // M.n
    public Typeface b(Context context, CancellationSignal cancellationSignal, l.b[] bVarArr, int i5) {
        FileInputStream fileInputStream;
        Typeface d5;
        if (bVarArr.length < 1) {
            return null;
        }
        l.b h5 = h(bVarArr, i5);
        try {
            ParcelFileDescriptor openFileDescriptor = context.getContentResolver().openFileDescriptor(h5.d(), "r", cancellationSignal);
            if (openFileDescriptor == null) {
                if (openFileDescriptor != null) {
                    openFileDescriptor.close();
                }
                return null;
            }
            try {
                File k5 = k(openFileDescriptor);
                try {
                    if (k5 != null && k5.canRead()) {
                        d5 = Typeface.createFromFile(k5);
                        openFileDescriptor.close();
                        return d5;
                    }
                    d5 = super.d(context, fileInputStream);
                    fileInputStream.close();
                    openFileDescriptor.close();
                    return d5;
                } finally {
                }
                fileInputStream = new FileInputStream(openFileDescriptor.getFileDescriptor());
            } finally {
            }
        } catch (IOException unused) {
            return null;
        }
    }
}
