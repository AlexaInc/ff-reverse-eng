package androidx.fragment.app;

import androidx.fragment.app.Fragment;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class l {

    /* renamed from: a, reason: collision with root package name */
    private static final y.i f7188a = new y.i();

    static boolean b(ClassLoader classLoader, String str) {
        try {
            return Fragment.class.isAssignableFrom(c(classLoader, str));
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    private static Class c(ClassLoader classLoader, String str) {
        y.i iVar = f7188a;
        y.i iVar2 = (y.i) iVar.get(classLoader);
        if (iVar2 == null) {
            iVar2 = new y.i();
            iVar.put(classLoader, iVar2);
        }
        Class cls = (Class) iVar2.get(str);
        if (cls != null) {
            return cls;
        }
        Class<?> cls2 = Class.forName(str, false, classLoader);
        iVar2.put(str, cls2);
        return cls2;
    }

    public static Class d(ClassLoader classLoader, String str) {
        try {
            return c(classLoader, str);
        } catch (ClassCastException e5) {
            throw new Fragment.l("Unable to instantiate fragment " + str + ": make sure class is a valid subclass of Fragment", e5);
        } catch (ClassNotFoundException e6) {
            throw new Fragment.l("Unable to instantiate fragment " + str + ": make sure class name exists", e6);
        }
    }

    public abstract Fragment a(ClassLoader classLoader, String str);
}
