package com.unity3d.player;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class ReflectionHelper {
    protected static boolean LOG = false;
    protected static final boolean LOGV = false;

    /* renamed from: a, reason: collision with root package name */
    private static final com.unity3d.player.n[] f22853a = new com.unity3d.player.n[4096];

    /* renamed from: b, reason: collision with root package name */
    private static long f22854b = 0;

    /* renamed from: c, reason: collision with root package name */
    private static long f22855c = 0;

    /* renamed from: d, reason: collision with root package name */
    private static boolean f22856d = false;

    protected static synchronized boolean beginProxyCall(long j9) {
        synchronized (com.unity3d.player.ReflectionHelper.class) {
            if (j9 != f22854b) {
                return false;
            }
            f22855c++;
            return true;
        }
    }

    protected static java.lang.Object createInvocationError(long j9, boolean z9) {
        return new com.unity3d.player.o(j9, z9);
    }

    protected static synchronized void endProxyCall() {
        synchronized (com.unity3d.player.ReflectionHelper.class) {
            long j9 = f22855c - 1;
            f22855c = j9;
            if (0 == j9 && f22856d) {
                com.unity3d.player.ReflectionHelper.class.notifyAll();
            }
        }
    }

    protected static synchronized void endUnityLaunch() {
        synchronized (com.unity3d.player.ReflectionHelper.class) {
            try {
                f22854b++;
                f22856d = true;
                while (f22855c > 0) {
                    com.unity3d.player.ReflectionHelper.class.wait();
                }
            } catch (java.lang.InterruptedException unused) {
                G6.w.a(6, "Interrupted while waiting for all proxies to exit.");
            }
            f22856d = false;
        }
    }

    protected static java.lang.reflect.Constructor getConstructorID(java.lang.Class cls, java.lang.String str) {
        java.lang.reflect.Constructor<?> constructor;
        com.unity3d.player.n nVar = new com.unity3d.player.n(cls, "", str);
        if (a(nVar)) {
            constructor = (java.lang.reflect.Constructor) nVar.f22960e;
        } else {
            java.lang.Class[] a9 = a(str);
            java.lang.reflect.Constructor<?>[] constructors = cls.getConstructors();
            int length = constructors.length;
            java.lang.reflect.Constructor<?> constructor2 = null;
            float f9 = 0.0f;
            int i9 = 0;
            while (true) {
                if (i9 >= length) {
                    break;
                }
                java.lang.reflect.Constructor<?> constructor3 = constructors[i9];
                float a10 = a(java.lang.Void.TYPE, constructor3.getParameterTypes(), a9);
                if (a10 > f9) {
                    if (a10 == 1.0f) {
                        constructor2 = constructor3;
                        break;
                    }
                    constructor2 = constructor3;
                    f9 = a10;
                }
                i9++;
            }
            synchronized (com.unity3d.player.ReflectionHelper.class) {
                nVar.f22960e = constructor2;
                f22853a[nVar.f22959d & 4095] = nVar;
            }
            constructor = constructor2;
        }
        if (constructor != null) {
            return constructor;
        }
        throw new java.lang.NoSuchMethodError("<init>" + str + " in class " + cls.getName());
    }

    protected static java.lang.reflect.Field getFieldID(java.lang.Class cls, java.lang.String str, java.lang.String str2, boolean z9) {
        java.lang.reflect.Field field;
        com.unity3d.player.n nVar = new com.unity3d.player.n(cls, str, str2);
        if (a(nVar)) {
            field = (java.lang.reflect.Field) nVar.f22960e;
        } else {
            java.lang.Class[] a9 = a(str2);
            float f9 = 0.0f;
            java.lang.reflect.Field field2 = null;
            while (cls != null) {
                java.lang.reflect.Field[] declaredFields = cls.getDeclaredFields();
                int length = declaredFields.length;
                int i9 = 0;
                while (true) {
                    if (i9 >= length) {
                        break;
                    }
                    java.lang.reflect.Field field3 = declaredFields[i9];
                    if (z9 == java.lang.reflect.Modifier.isStatic(field3.getModifiers()) && field3.getName().compareTo(str) == 0) {
                        float a10 = a(field3.getType(), null, a9);
                        if (a10 > f9) {
                            field2 = field3;
                            if (a10 == 1.0f) {
                                f9 = a10;
                                break;
                            }
                            f9 = a10;
                        } else {
                            continue;
                        }
                    }
                    i9++;
                }
                if (f9 == 1.0f || cls.isPrimitive() || cls.isInterface() || cls.equals(java.lang.Object.class) || cls.equals(java.lang.Void.TYPE)) {
                    break;
                }
                cls = cls.getSuperclass();
            }
            synchronized (com.unity3d.player.ReflectionHelper.class) {
                nVar.f22960e = field2;
                f22853a[nVar.f22959d & 4095] = nVar;
            }
            field = field2;
        }
        if (field != null) {
            return field;
        }
        throw new java.lang.NoSuchFieldError("no " + (z9 ? "static" : "non-static") + " field with name='" + str + "' signature='" + str2 + "' in class L" + cls.getName() + ";");
    }

    protected static java.lang.String getFieldSignature(java.lang.reflect.Field field) {
        java.lang.Class<?> type = field.getType();
        if (type.isPrimitive()) {
            java.lang.String name = type.getName();
            return "boolean".equals(name) ? "Z" : "byte".equals(name) ? "B" : "char".equals(name) ? "C" : "double".equals(name) ? "D" : "float".equals(name) ? "F" : "int".equals(name) ? "I" : "long".equals(name) ? "J" : "short".equals(name) ? "S" : name;
        }
        if (type.isArray()) {
            return type.getName().replace(io.jsonwebtoken.JwtParser.SEPARATOR_CHAR, '/');
        }
        return "L" + type.getName().replace(io.jsonwebtoken.JwtParser.SEPARATOR_CHAR, '/') + ";";
    }

    protected static java.lang.reflect.Method getMethodID(java.lang.Class cls, java.lang.String str, java.lang.String str2, boolean z9) {
        java.lang.reflect.Method method;
        com.unity3d.player.n nVar = new com.unity3d.player.n(cls, str, str2);
        if (a(nVar)) {
            method = (java.lang.reflect.Method) nVar.f22960e;
        } else {
            java.lang.Class[] a9 = a(str2);
            java.lang.reflect.Method method2 = null;
            float f9 = 0.0f;
            while (cls != null) {
                java.lang.reflect.Method[] declaredMethods = cls.getDeclaredMethods();
                int length = declaredMethods.length;
                int i9 = 0;
                while (true) {
                    if (i9 >= length) {
                        break;
                    }
                    java.lang.reflect.Method method3 = declaredMethods[i9];
                    if (z9 == java.lang.reflect.Modifier.isStatic(method3.getModifiers()) && method3.getName().compareTo(str) == 0) {
                        float a10 = a(method3.getReturnType(), method3.getParameterTypes(), a9);
                        if (a10 <= f9) {
                            continue;
                        } else {
                            if (a10 == 1.0f) {
                                method2 = method3;
                                f9 = a10;
                                break;
                            }
                            method2 = method3;
                            f9 = a10;
                        }
                    }
                    i9++;
                }
                if (f9 == 1.0f || cls.isPrimitive() || cls.isInterface() || cls.equals(java.lang.Object.class) || cls.equals(java.lang.Void.TYPE)) {
                    break;
                }
                cls = cls.getSuperclass();
            }
            synchronized (com.unity3d.player.ReflectionHelper.class) {
                nVar.f22960e = method2;
                f22853a[nVar.f22959d & 4095] = nVar;
            }
            method = method2;
        }
        if (method != null) {
            return method;
        }
        throw new java.lang.NoSuchMethodError("no " + (z9 ? "static" : "non-static") + " method with name='" + str + "' signature='" + str2 + "' in class L" + cls.getName() + ";");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeProxyFinalize(long j9);

    /* JADX INFO: Access modifiers changed from: private */
    public static native java.lang.Object nativeProxyInvoke(long j9, java.lang.String str, java.lang.Object[] objArr);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeProxyJNIFreeGCHandle(long j9);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeProxyLogJNIInvokeException(long j9);

    protected static java.lang.Object newProxyInstance(com.unity3d.player.UnityPlayer unityPlayer, long j9, java.lang.Class cls) {
        return newProxyInstance(unityPlayer, j9, new java.lang.Class[]{cls});
    }

    private static synchronized boolean a(com.unity3d.player.n nVar) {
        synchronized (com.unity3d.player.ReflectionHelper.class) {
            com.unity3d.player.n nVar2 = f22853a[nVar.f22959d & 4095];
            if (!nVar.equals(nVar2)) {
                return false;
            }
            nVar.f22960e = nVar2.f22960e;
            return true;
        }
    }

    protected static java.lang.Object newProxyInstance(com.unity3d.player.UnityPlayer unityPlayer, long j9, java.lang.Class[] clsArr) {
        return java.lang.reflect.Proxy.newProxyInstance(com.unity3d.player.ReflectionHelper.class.getClassLoader(), clsArr, new com.unity3d.player.m(j9, unityPlayer));
    }

    private static float a(java.lang.Class cls, java.lang.Class cls2) {
        if (cls.equals(cls2)) {
            return 1.0f;
        }
        if (cls.isPrimitive() || cls2.isPrimitive()) {
            return 0.0f;
        }
        try {
            if (cls.asSubclass(cls2) != null) {
                return 0.5f;
            }
        } catch (java.lang.ClassCastException unused) {
        }
        try {
            return cls2.asSubclass(cls) != null ? 0.1f : 0.0f;
        } catch (java.lang.ClassCastException unused2) {
            return 0.0f;
        }
    }

    private static float a(java.lang.Class cls, java.lang.Class[] clsArr, java.lang.Class[] clsArr2) {
        if (clsArr2.length == 0) {
            return 0.1f;
        }
        int i9 = 0;
        if ((clsArr == null ? 0 : clsArr.length) + 1 != clsArr2.length) {
            return 0.0f;
        }
        float f9 = 1.0f;
        if (clsArr != null) {
            int length = clsArr.length;
            int i10 = 0;
            float f10 = 1.0f;
            while (i9 < length) {
                f10 *= a(clsArr[i9], clsArr2[i10]);
                i9++;
                i10++;
            }
            f9 = f10;
        }
        return f9 * a(cls, clsArr2[clsArr2.length - 1]);
    }

    private static java.lang.Class[] a(java.lang.String str) {
        java.lang.Class a9;
        int i9 = 0;
        int[] iArr = {0};
        java.util.ArrayList arrayList = new java.util.ArrayList();
        while (iArr[0] < str.length() && (a9 = a(str, iArr)) != null) {
            arrayList.add(a9);
        }
        java.lang.Class[] clsArr = new java.lang.Class[arrayList.size()];
        int size = arrayList.size();
        int i10 = 0;
        while (i9 < size) {
            java.lang.Object obj = arrayList.get(i9);
            i9++;
            clsArr[i10] = (java.lang.Class) obj;
            i10++;
        }
        return clsArr;
    }

    private static java.lang.Class a(java.lang.String str, int[] iArr) {
        while (iArr[0] < str.length()) {
            int i9 = iArr[0];
            iArr[0] = i9 + 1;
            char charAt = str.charAt(i9);
            if (charAt != '(' && charAt != ')') {
                if (charAt == 'L') {
                    int indexOf = str.indexOf(59, iArr[0]);
                    if (indexOf == -1) {
                        return null;
                    }
                    java.lang.String substring = str.substring(iArr[0], indexOf);
                    iArr[0] = indexOf + 1;
                    try {
                        return java.lang.Class.forName(substring.replace('/', io.jsonwebtoken.JwtParser.SEPARATOR_CHAR));
                    } catch (java.lang.ClassNotFoundException unused) {
                        return null;
                    }
                }
                if (charAt == 'Z') {
                    return java.lang.Boolean.TYPE;
                }
                if (charAt == 'I') {
                    return java.lang.Integer.TYPE;
                }
                if (charAt == 'F') {
                    return java.lang.Float.TYPE;
                }
                if (charAt == 'V') {
                    return java.lang.Void.TYPE;
                }
                if (charAt == 'B') {
                    return java.lang.Byte.TYPE;
                }
                if (charAt == 'C') {
                    return java.lang.Character.TYPE;
                }
                if (charAt == 'S') {
                    return java.lang.Short.TYPE;
                }
                if (charAt == 'J') {
                    return java.lang.Long.TYPE;
                }
                if (charAt == 'D') {
                    return java.lang.Double.TYPE;
                }
                if (charAt == '[') {
                    return java.lang.reflect.Array.newInstance((java.lang.Class<?>) a(str, iArr), 0).getClass();
                }
                G6.w.a(5, "! parseType; " + charAt + " is not known!");
                return null;
            }
        }
        return null;
    }
}
