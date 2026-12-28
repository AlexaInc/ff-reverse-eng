package androidx.lifecycle;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: androidx.lifecycle.w, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0526w {

    /* renamed from: a, reason: collision with root package name */
    public static final C0526w f7363a = new C0526w();

    /* renamed from: b, reason: collision with root package name */
    private static final Map f7364b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    private static final Map f7365c = new HashMap();

    private C0526w() {
    }

    private final InterfaceC0512h a(Constructor constructor, Object obj) {
        try {
            Object newInstance = constructor.newInstance(obj);
            Intrinsics.checkNotNullExpressionValue(newInstance, "{\n            constructo…tance(`object`)\n        }");
            android.support.v4.media.session.b.a(newInstance);
            return null;
        } catch (IllegalAccessException e5) {
            throw new RuntimeException(e5);
        } catch (InstantiationException e6) {
            throw new RuntimeException(e6);
        } catch (InvocationTargetException e7) {
            throw new RuntimeException(e7);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Constructor b(Class cls) {
        try {
            Package r12 = cls.getPackage();
            String canonicalName = cls.getCanonicalName();
            String name = r12 != null ? r12.getName() : "";
            Intrinsics.checkNotNullExpressionValue(name, "fullPackage");
            if (name.length() != 0) {
                Intrinsics.checkNotNullExpressionValue(canonicalName, "name");
                canonicalName = canonicalName.substring(name.length() + 1);
                Intrinsics.checkNotNullExpressionValue(canonicalName, "this as java.lang.String).substring(startIndex)");
            }
            Intrinsics.checkNotNullExpressionValue(canonicalName, "if (fullPackage.isEmpty(…g(fullPackage.length + 1)");
            String c5 = c(canonicalName);
            if (name.length() != 0) {
                c5 = name + '.' + c5;
            }
            Class<?> cls2 = Class.forName(c5);
            Intrinsics.d(cls2, "null cannot be cast to non-null type java.lang.Class<out androidx.lifecycle.GeneratedAdapter>");
            Constructor declaredConstructor = cls2.getDeclaredConstructor(cls);
            if (!declaredConstructor.isAccessible()) {
                declaredConstructor.setAccessible(true);
            }
            return declaredConstructor;
        } catch (ClassNotFoundException unused) {
            return null;
        } catch (NoSuchMethodException e5) {
            throw new RuntimeException(e5);
        }
    }

    public static final String c(String str) {
        Intrinsics.checkNotNullParameter(str, "className");
        return StringsKt.F(str, ".", "_", false, 4, (Object) null) + "_LifecycleAdapter";
    }

    private final int d(Class cls) {
        Map map = f7364b;
        Integer num = (Integer) map.get(cls);
        if (num != null) {
            return num.intValue();
        }
        int g5 = g(cls);
        map.put(cls, Integer.valueOf(g5));
        return g5;
    }

    private final boolean e(Class cls) {
        return cls != null && InterfaceC0521q.class.isAssignableFrom(cls);
    }

    public static final InterfaceC0519o f(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "object");
        boolean z5 = obj instanceof InterfaceC0519o;
        boolean z6 = obj instanceof InterfaceC0509e;
        if (z5 && z6) {
            return new C0510f((InterfaceC0509e) obj, (InterfaceC0519o) obj);
        }
        if (z6) {
            return new C0510f((InterfaceC0509e) obj, null);
        }
        if (z5) {
            return (InterfaceC0519o) obj;
        }
        Class<?> cls = obj.getClass();
        C0526w c0526w = f7363a;
        if (c0526w.d(cls) != 2) {
            return new F(obj);
        }
        Object obj2 = f7365c.get(cls);
        Intrinsics.c(obj2);
        List list = (List) obj2;
        if (list.size() == 1) {
            c0526w.a((Constructor) list.get(0), obj);
            return new T(null);
        }
        int size = list.size();
        InterfaceC0512h[] interfaceC0512hArr = new InterfaceC0512h[size];
        for (int i5 = 0; i5 < size; i5++) {
            f7363a.a((Constructor) list.get(i5), obj);
            interfaceC0512hArr[i5] = null;
        }
        return new C0507c(interfaceC0512hArr);
    }

    private final int g(Class cls) {
        ArrayList arrayList;
        if (cls.getCanonicalName() == null) {
            return 1;
        }
        Constructor b5 = b(cls);
        if (b5 != null) {
            f7365c.put(cls, CollectionsKt.e(b5));
            return 2;
        }
        if (C0506b.f7320c.d(cls)) {
            return 1;
        }
        Class superclass = cls.getSuperclass();
        if (e(superclass)) {
            Intrinsics.checkNotNullExpressionValue(superclass, "superclass");
            if (d(superclass) == 1) {
                return 1;
            }
            Object obj = f7365c.get(superclass);
            Intrinsics.c(obj);
            arrayList = new ArrayList((Collection) obj);
        } else {
            arrayList = null;
        }
        Class<?>[] interfaces = cls.getInterfaces();
        Intrinsics.checkNotNullExpressionValue(interfaces, "klass.interfaces");
        for (Class<?> cls2 : interfaces) {
            if (e(cls2)) {
                Intrinsics.checkNotNullExpressionValue(cls2, "intrface");
                if (d(cls2) == 1) {
                    return 1;
                }
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                Object obj2 = f7365c.get(cls2);
                Intrinsics.c(obj2);
                arrayList.addAll((Collection) obj2);
            }
        }
        if (arrayList == null) {
            return 1;
        }
        f7365c.put(cls, arrayList);
        return 2;
    }
}
