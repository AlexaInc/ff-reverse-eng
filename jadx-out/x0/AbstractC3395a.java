package x0;

/* renamed from: x0.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC3395a {

    /* renamed from: a, reason: collision with root package name */
    private static final java.util.Set f32121a = new java.util.HashSet();

    /* renamed from: b, reason: collision with root package name */
    private static final boolean f32122b = n(java.lang.System.getProperty("java.vm.version"));

    /* renamed from: x0.a$a, reason: collision with other inner class name */
    private static final class C0401a {
        static void a(java.lang.ClassLoader classLoader, java.util.List list, java.io.File file) {
            java.io.IOException[] iOExceptionArr;
            java.lang.Object obj = x0.AbstractC3395a.g(classLoader, "pathList").get(classLoader);
            java.util.ArrayList arrayList = new java.util.ArrayList();
            x0.AbstractC3395a.f(obj, "dexElements", b(obj, new java.util.ArrayList(list), file, arrayList));
            if (arrayList.size() > 0) {
                int size = arrayList.size();
                int i9 = 0;
                while (i9 < size) {
                    java.lang.Object obj2 = arrayList.get(i9);
                    i9++;
                    android.util.Log.w("MultiDex", "Exception in makeDexElement", (java.io.IOException) obj2);
                }
                java.lang.reflect.Field g9 = x0.AbstractC3395a.g(obj, "dexElementsSuppressedExceptions");
                java.io.IOException[] iOExceptionArr2 = (java.io.IOException[]) g9.get(obj);
                if (iOExceptionArr2 == null) {
                    iOExceptionArr = (java.io.IOException[]) arrayList.toArray(new java.io.IOException[arrayList.size()]);
                } else {
                    java.io.IOException[] iOExceptionArr3 = new java.io.IOException[arrayList.size() + iOExceptionArr2.length];
                    arrayList.toArray(iOExceptionArr3);
                    java.lang.System.arraycopy(iOExceptionArr2, 0, iOExceptionArr3, arrayList.size(), iOExceptionArr2.length);
                    iOExceptionArr = iOExceptionArr3;
                }
                g9.set(obj, iOExceptionArr);
                java.io.IOException iOException = new java.io.IOException("I/O exception during makeDexElement");
                iOException.initCause((java.lang.Throwable) arrayList.get(0));
                throw iOException;
            }
        }

        private static java.lang.Object[] b(java.lang.Object obj, java.util.ArrayList arrayList, java.io.File file, java.util.ArrayList arrayList2) {
            return (java.lang.Object[]) x0.AbstractC3395a.h(obj, "makeDexElements", java.util.ArrayList.class, java.io.File.class, java.util.ArrayList.class).invoke(obj, arrayList, file, arrayList2);
        }
    }

    private static void d(android.content.Context context) {
        java.io.File file = new java.io.File(context.getFilesDir(), "secondary-dexes");
        if (file.isDirectory()) {
            android.util.Log.i("MultiDex", "Clearing old secondary dex dir (" + file.getPath() + ").");
            java.io.File[] listFiles = file.listFiles();
            if (listFiles == null) {
                android.util.Log.w("MultiDex", "Failed to list secondary dex dir content (" + file.getPath() + ").");
                return;
            }
            for (java.io.File file2 : listFiles) {
                android.util.Log.i("MultiDex", "Trying to delete old file " + file2.getPath() + " of size " + file2.length());
                if (file2.delete()) {
                    android.util.Log.i("MultiDex", "Deleted old file " + file2.getPath());
                } else {
                    android.util.Log.w("MultiDex", "Failed to delete old file " + file2.getPath());
                }
            }
            if (file.delete()) {
                android.util.Log.i("MultiDex", "Deleted old secondary dex dir " + file.getPath());
                return;
            }
            android.util.Log.w("MultiDex", "Failed to delete secondary dex dir " + file.getPath());
        }
    }

    private static void e(android.content.Context context, java.io.File file, java.io.File file2, java.lang.String str, java.lang.String str2, boolean z9) {
        java.util.Set set = f32121a;
        synchronized (set) {
            try {
                if (set.contains(file)) {
                    return;
                }
                set.add(file);
                android.util.Log.w("MultiDex", "MultiDex is not guaranteed to work in SDK version " + android.os.Build.VERSION.SDK_INT + ": SDK version higher than 20 should be backed by runtime with built-in multidex capabilty but it's not the case here: java.vm.version=\"" + java.lang.System.getProperty("java.vm.version") + "\"");
                java.lang.ClassLoader j9 = j(context);
                if (j9 == null) {
                    return;
                }
                try {
                    d(context);
                } catch (java.lang.Throwable th) {
                    android.util.Log.w("MultiDex", "Something went wrong when trying to clear old MultiDex extraction, continuing without cleaning.", th);
                }
                java.io.File k9 = k(context, file2, str);
                x0.b bVar = new x0.b(file, k9);
                try {
                    try {
                        m(j9, k9, bVar.h(context, str2, false));
                    } catch (java.io.IOException e9) {
                        if (!z9) {
                            throw e9;
                        }
                        android.util.Log.w("MultiDex", "Failed to install extracted secondary dex files, retrying with forced extraction", e9);
                        m(j9, k9, bVar.h(context, str2, true));
                    }
                    try {
                        e = null;
                    } catch (java.io.IOException e10) {
                        e = e10;
                    }
                    if (e != null) {
                        throw e;
                    }
                } finally {
                    try {
                        bVar.close();
                    } catch (java.io.IOException unused) {
                    }
                }
            } catch (java.lang.Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void f(java.lang.Object obj, java.lang.String str, java.lang.Object[] objArr) {
        java.lang.reflect.Field g9 = g(obj, str);
        java.lang.Object[] objArr2 = (java.lang.Object[]) g9.get(obj);
        java.lang.Object[] objArr3 = (java.lang.Object[]) java.lang.reflect.Array.newInstance(objArr2.getClass().getComponentType(), objArr2.length + objArr.length);
        java.lang.System.arraycopy(objArr2, 0, objArr3, 0, objArr2.length);
        java.lang.System.arraycopy(objArr, 0, objArr3, objArr2.length, objArr.length);
        g9.set(obj, objArr3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static java.lang.reflect.Field g(java.lang.Object obj, java.lang.String str) {
        for (java.lang.Class<?> cls = obj.getClass(); cls != null; cls = cls.getSuperclass()) {
            try {
                java.lang.reflect.Field declaredField = cls.getDeclaredField(str);
                if (!declaredField.isAccessible()) {
                    declaredField.setAccessible(true);
                }
                return declaredField;
            } catch (java.lang.NoSuchFieldException unused) {
            }
        }
        throw new java.lang.NoSuchFieldException("Field " + str + " not found in " + obj.getClass());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static java.lang.reflect.Method h(java.lang.Object obj, java.lang.String str, java.lang.Class... clsArr) {
        for (java.lang.Class<?> cls = obj.getClass(); cls != null; cls = cls.getSuperclass()) {
            try {
                java.lang.reflect.Method declaredMethod = cls.getDeclaredMethod(str, clsArr);
                if (!declaredMethod.isAccessible()) {
                    declaredMethod.setAccessible(true);
                }
                return declaredMethod;
            } catch (java.lang.NoSuchMethodException unused) {
            }
        }
        throw new java.lang.NoSuchMethodException("Method " + str + " with parameters " + java.util.Arrays.asList(clsArr) + " not found in " + obj.getClass());
    }

    private static android.content.pm.ApplicationInfo i(android.content.Context context) {
        try {
            return context.getApplicationInfo();
        } catch (java.lang.RuntimeException e9) {
            android.util.Log.w("MultiDex", "Failure while trying to obtain ApplicationInfo from Context. Must be running in test mode. Skip patching.", e9);
            return null;
        }
    }

    private static java.lang.ClassLoader j(android.content.Context context) {
        try {
            java.lang.ClassLoader classLoader = context.getClassLoader();
            if (classLoader instanceof dalvik.system.BaseDexClassLoader) {
                return classLoader;
            }
            android.util.Log.e("MultiDex", "Context class loader is null or not dex-capable. Must be running in test mode. Skip patching.");
            return null;
        } catch (java.lang.RuntimeException e9) {
            android.util.Log.w("MultiDex", "Failure while trying to obtain Context class loader. Must be running in test mode. Skip patching.", e9);
            return null;
        }
    }

    private static java.io.File k(android.content.Context context, java.io.File file, java.lang.String str) {
        java.io.File file2 = new java.io.File(file, "code_cache");
        try {
            o(file2);
        } catch (java.io.IOException unused) {
            file2 = new java.io.File(context.getFilesDir(), "code_cache");
            o(file2);
        }
        java.io.File file3 = new java.io.File(file2, str);
        o(file3);
        return file3;
    }

    public static void l(android.content.Context context) {
        android.util.Log.i("MultiDex", "Installing application");
        if (f32122b) {
            android.util.Log.i("MultiDex", "VM has multidex support, MultiDex support library is disabled.");
            return;
        }
        try {
            android.content.pm.ApplicationInfo i9 = i(context);
            if (i9 == null) {
                android.util.Log.i("MultiDex", "No ApplicationInfo available, i.e. running on a test Context: MultiDex support library is disabled.");
            } else {
                e(context, new java.io.File(i9.sourceDir), new java.io.File(i9.dataDir), "secondary-dexes", "", true);
                android.util.Log.i("MultiDex", "install done");
            }
        } catch (java.lang.Exception e9) {
            android.util.Log.e("MultiDex", "MultiDex installation failure", e9);
            throw new java.lang.RuntimeException("MultiDex installation failed (" + e9.getMessage() + ").");
        }
    }

    private static void m(java.lang.ClassLoader classLoader, java.io.File file, java.util.List list) {
        if (list.isEmpty()) {
            return;
        }
        x0.AbstractC3395a.C0401a.a(classLoader, list, file);
    }

    static boolean n(java.lang.String str) {
        boolean z9 = false;
        if (str != null) {
            java.util.StringTokenizer stringTokenizer = new java.util.StringTokenizer(str, ".");
            java.lang.String nextToken = stringTokenizer.hasMoreTokens() ? stringTokenizer.nextToken() : null;
            java.lang.String nextToken2 = stringTokenizer.hasMoreTokens() ? stringTokenizer.nextToken() : null;
            if (nextToken != null && nextToken2 != null) {
                try {
                    int parseInt = java.lang.Integer.parseInt(nextToken);
                    int parseInt2 = java.lang.Integer.parseInt(nextToken2);
                    if (parseInt > 2 || (parseInt == 2 && parseInt2 >= 1)) {
                        z9 = true;
                    }
                } catch (java.lang.NumberFormatException unused) {
                }
            }
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("VM with version ");
        sb.append(str);
        sb.append(z9 ? " has multidex support" : " does not have multidex support");
        android.util.Log.i("MultiDex", sb.toString());
        return z9;
    }

    private static void o(java.io.File file) {
        file.mkdir();
        if (file.isDirectory()) {
            return;
        }
        java.io.File parentFile = file.getParentFile();
        if (parentFile == null) {
            android.util.Log.e("MultiDex", "Failed to create dir " + file.getPath() + ". Parent file is null.");
        } else {
            android.util.Log.e("MultiDex", "Failed to create dir " + file.getPath() + ". parent file is a dir " + parentFile.isDirectory() + ", a file " + parentFile.isFile() + ", exists " + parentFile.exists() + ", readable " + parentFile.canRead() + ", writable " + parentFile.canWrite());
        }
        throw new java.io.IOException("Failed to create directory " + file.getPath());
    }
}
