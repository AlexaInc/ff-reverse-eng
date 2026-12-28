package io.jsonwebtoken.lang;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class Classes {
    private static final io.jsonwebtoken.lang.Classes.ClassLoaderAccessor THREAD_CL_ACCESSOR = new io.jsonwebtoken.lang.Classes.ExceptionIgnoringAccessor() { // from class: io.jsonwebtoken.lang.Classes.1
        @Override // io.jsonwebtoken.lang.Classes.ExceptionIgnoringAccessor
        protected java.lang.ClassLoader doGetClassLoader() throws java.lang.Throwable {
            return java.lang.Thread.currentThread().getContextClassLoader();
        }
    };
    private static final io.jsonwebtoken.lang.Classes.ClassLoaderAccessor CLASS_CL_ACCESSOR = new io.jsonwebtoken.lang.Classes.ExceptionIgnoringAccessor() { // from class: io.jsonwebtoken.lang.Classes.2
        @Override // io.jsonwebtoken.lang.Classes.ExceptionIgnoringAccessor
        protected java.lang.ClassLoader doGetClassLoader() throws java.lang.Throwable {
            return io.jsonwebtoken.lang.Classes.class.getClassLoader();
        }
    };
    private static final io.jsonwebtoken.lang.Classes.ClassLoaderAccessor SYSTEM_CL_ACCESSOR = new io.jsonwebtoken.lang.Classes.ExceptionIgnoringAccessor() { // from class: io.jsonwebtoken.lang.Classes.3
        @Override // io.jsonwebtoken.lang.Classes.ExceptionIgnoringAccessor
        protected java.lang.ClassLoader doGetClassLoader() throws java.lang.Throwable {
            return java.lang.ClassLoader.getSystemClassLoader();
        }
    };

    private interface ClassLoaderAccessor {
        java.io.InputStream getResourceStream(java.lang.String str);

        java.lang.Class loadClass(java.lang.String str);
    }

    private static abstract class ExceptionIgnoringAccessor implements io.jsonwebtoken.lang.Classes.ClassLoaderAccessor {
        private ExceptionIgnoringAccessor() {
        }

        protected abstract java.lang.ClassLoader doGetClassLoader() throws java.lang.Throwable;

        protected final java.lang.ClassLoader getClassLoader() {
            try {
                return doGetClassLoader();
            } catch (java.lang.Throwable unused) {
                return null;
            }
        }

        @Override // io.jsonwebtoken.lang.Classes.ClassLoaderAccessor
        public java.io.InputStream getResourceStream(java.lang.String str) {
            java.lang.ClassLoader classLoader = getClassLoader();
            if (classLoader != null) {
                return classLoader.getResourceAsStream(str);
            }
            return null;
        }

        @Override // io.jsonwebtoken.lang.Classes.ClassLoaderAccessor
        public java.lang.Class loadClass(java.lang.String str) {
            java.lang.ClassLoader classLoader = getClassLoader();
            if (classLoader == null) {
                return null;
            }
            try {
                return classLoader.loadClass(str);
            } catch (java.lang.ClassNotFoundException unused) {
                return null;
            }
        }
    }

    private Classes() {
    }

    public static <T> java.lang.Class<T> forName(java.lang.String str) throws io.jsonwebtoken.lang.UnknownClassException {
        java.lang.Class loadClass = THREAD_CL_ACCESSOR.loadClass(str);
        if (loadClass == null) {
            loadClass = CLASS_CL_ACCESSOR.loadClass(str);
        }
        if (loadClass == null) {
            loadClass = SYSTEM_CL_ACCESSOR.loadClass(str);
        }
        if (loadClass != null) {
            return loadClass;
        }
        java.lang.String str2 = "Unable to load class named [" + str + "] from the thread context, current, or system/application ClassLoaders.  All heuristics have been exhausted.  Class could not be found.";
        if (str != null && str.startsWith("io.jsonwebtoken.impl")) {
            str2 = str2 + "  Have you remembered to include the jjwt-impl.jar in your runtime classpath?";
        }
        throw new io.jsonwebtoken.lang.UnknownClassException(str2);
    }

    public static <T> java.lang.reflect.Constructor<T> getConstructor(java.lang.Class<T> cls, java.lang.Class... clsArr) {
        try {
            return cls.getConstructor(clsArr);
        } catch (java.lang.NoSuchMethodException e9) {
            throw new java.lang.IllegalStateException(e9);
        }
    }

    public static java.io.InputStream getResourceAsStream(java.lang.String str) {
        java.io.InputStream resourceStream = THREAD_CL_ACCESSOR.getResourceStream(str);
        if (resourceStream == null) {
            resourceStream = CLASS_CL_ACCESSOR.getResourceStream(str);
        }
        return resourceStream == null ? SYSTEM_CL_ACCESSOR.getResourceStream(str) : resourceStream;
    }

    public static <T> T instantiate(java.lang.reflect.Constructor<T> constructor, java.lang.Object... objArr) {
        try {
            return constructor.newInstance(objArr);
        } catch (java.lang.Exception e9) {
            throw new io.jsonwebtoken.lang.InstantiationException("Unable to instantiate instance with constructor [" + constructor + "]", e9);
        }
    }

    public static <T> T invokeStatic(java.lang.String str, java.lang.String str2, java.lang.Class[] clsArr, java.lang.Object... objArr) {
        try {
            java.lang.reflect.Method declaredMethod = forName(str).getDeclaredMethod(str2, clsArr);
            declaredMethod.setAccessible(true);
            return (T) declaredMethod.invoke(null, objArr);
        } catch (java.lang.Exception e9) {
            throw new java.lang.IllegalStateException("Unable to invoke class method " + str + "#" + str2 + ".  Ensure the necessary implementation is in the runtime classpath.", e9);
        }
    }

    public static boolean isAvailable(java.lang.String str) {
        try {
            forName(str);
            return true;
        } catch (io.jsonwebtoken.lang.UnknownClassException unused) {
            return false;
        }
    }

    public static <T> T newInstance(java.lang.String str) {
        return (T) newInstance(forName(str));
    }

    public static <T> T newInstance(java.lang.String str, java.lang.Class[] clsArr, java.lang.Object... objArr) {
        return (T) instantiate(getConstructor(forName(str), clsArr), objArr);
    }

    public static <T> T newInstance(java.lang.String str, java.lang.Object... objArr) {
        return (T) newInstance(forName(str), objArr);
    }

    public static <T> T newInstance(java.lang.Class<T> cls) {
        if (cls != null) {
            try {
                return cls.newInstance();
            } catch (java.lang.Exception e9) {
                throw new io.jsonwebtoken.lang.InstantiationException("Unable to instantiate class [" + cls.getName() + "]", e9);
            }
        }
        throw new java.lang.IllegalArgumentException("Class method parameter cannot be null.");
    }

    public static <T> T newInstance(java.lang.Class<T> cls, java.lang.Object... objArr) {
        java.lang.Class[] clsArr = new java.lang.Class[objArr.length];
        for (int i9 = 0; i9 < objArr.length; i9++) {
            clsArr[i9] = objArr[i9].getClass();
        }
        return (T) instantiate(getConstructor(cls, clsArr), objArr);
    }
}
