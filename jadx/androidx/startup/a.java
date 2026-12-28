package androidx.startup;

import J0.b;
import J0.c;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    private static volatile a f8303d;

    /* renamed from: e, reason: collision with root package name */
    private static final Object f8304e = new Object();

    /* renamed from: c, reason: collision with root package name */
    final Context f8307c;

    /* renamed from: b, reason: collision with root package name */
    final Set f8306b = new HashSet();

    /* renamed from: a, reason: collision with root package name */
    final Map f8305a = new HashMap();

    a(Context context) {
        this.f8307c = context.getApplicationContext();
    }

    private Object d(Class cls, Set set) {
        Object obj;
        if (K0.a.h()) {
            try {
                K0.a.c(cls.getSimpleName());
            } catch (Throwable th) {
                K0.a.f();
                throw th;
            }
        }
        if (set.contains(cls)) {
            throw new IllegalStateException(String.format("Cannot initialize %s. Cycle detected.", cls.getName()));
        }
        if (this.f8305a.containsKey(cls)) {
            obj = this.f8305a.get(cls);
        } else {
            set.add(cls);
            try {
                J0.a aVar = (J0.a) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> a5 = aVar.a();
                if (!a5.isEmpty()) {
                    for (Class cls2 : a5) {
                        if (!this.f8305a.containsKey(cls2)) {
                            d(cls2, set);
                        }
                    }
                }
                obj = aVar.b(this.f8307c);
                set.remove(cls);
                this.f8305a.put(cls, obj);
            } catch (Throwable th2) {
                throw new c(th2);
            }
        }
        K0.a.f();
        return obj;
    }

    public static a e(Context context) {
        if (f8303d == null) {
            synchronized (f8304e) {
                try {
                    if (f8303d == null) {
                        f8303d = new a(context);
                    }
                } finally {
                }
            }
        }
        return f8303d;
    }

    void a() {
        try {
            try {
                K0.a.c("Startup");
                b(this.f8307c.getPackageManager().getProviderInfo(new ComponentName(this.f8307c.getPackageName(), InitializationProvider.class.getName()), 128).metaData);
            } catch (PackageManager.NameNotFoundException e5) {
                throw new c(e5);
            }
        } finally {
            K0.a.f();
        }
    }

    void b(Bundle bundle) {
        String string = this.f8307c.getString(b.f1063a);
        if (bundle != null) {
            try {
                HashSet hashSet = new HashSet();
                for (String str : bundle.keySet()) {
                    if (string.equals(bundle.getString(str, null))) {
                        Class<?> cls = Class.forName(str);
                        if (J0.a.class.isAssignableFrom(cls)) {
                            this.f8306b.add(cls);
                        }
                    }
                }
                Iterator it = this.f8306b.iterator();
                while (it.hasNext()) {
                    d((Class) it.next(), hashSet);
                }
            } catch (ClassNotFoundException e5) {
                throw new c(e5);
            }
        }
    }

    Object c(Class cls) {
        Object obj;
        synchronized (f8304e) {
            try {
                obj = this.f8305a.get(cls);
                if (obj == null) {
                    obj = d(cls, new HashSet());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    public Object f(Class cls) {
        return c(cls);
    }

    public boolean g(Class cls) {
        return this.f8306b.contains(cls);
    }
}
