package com.google.firebase.crashlytics.internal.common;

/* renamed from: com.google.firebase.crashlytics.internal.common.h, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class AbstractC1843h {

    /* renamed from: a, reason: collision with root package name */
    private static final char[] f22068a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 com.google.firebase.crashlytics.internal.common.h$a, still in use, count: 1, list:
      (r0v0 com.google.firebase.crashlytics.internal.common.h$a) from 0x0084: INVOKE (r5v5 java.util.HashMap), ("x86"), (r0v0 com.google.firebase.crashlytics.internal.common.h$a) INTERFACE call: java.util.Map.put(java.lang.Object, java.lang.Object):java.lang.Object A[MD:(K, V):V (c)] (LINE:133)
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:252)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:180)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* renamed from: com.google.firebase.crashlytics.internal.common.h$a */
    static final class a {
        X86_32,
        X86_64,
        ARM_UNKNOWN,
        PPC,
        PPC64,
        ARMV6,
        ARMV7,
        UNKNOWN,
        ARMV7S,
        ARM64;


        /* renamed from: k, reason: collision with root package name */
        private static final java.util.Map f22079k;

        static {
            java.util.HashMap hashMap = new java.util.HashMap(4);
            f22079k = hashMap;
            hashMap.put("armeabi-v7a", new com.google.firebase.crashlytics.internal.common.AbstractC1843h.a());
            hashMap.put("armeabi", new com.google.firebase.crashlytics.internal.common.AbstractC1843h.a());
            hashMap.put("arm64-v8a", new com.google.firebase.crashlytics.internal.common.AbstractC1843h.a());
            hashMap.put("x86", new com.google.firebase.crashlytics.internal.common.AbstractC1843h.a());
        }

        private a() {
        }

        static com.google.firebase.crashlytics.internal.common.AbstractC1843h.a b() {
            java.lang.String str = android.os.Build.CPU_ABI;
            if (android.text.TextUtils.isEmpty(str)) {
                s5.f.f().i("Architecture#getValue()::Build.CPU_ABI returned null or empty");
                return UNKNOWN;
            }
            com.google.firebase.crashlytics.internal.common.AbstractC1843h.a aVar = (com.google.firebase.crashlytics.internal.common.AbstractC1843h.a) f22079k.get(str.toLowerCase(java.util.Locale.US));
            return aVar == null ? UNKNOWN : aVar;
        }

        public static com.google.firebase.crashlytics.internal.common.AbstractC1843h.a valueOf(java.lang.String str) {
            return (com.google.firebase.crashlytics.internal.common.AbstractC1843h.a) java.lang.Enum.valueOf(com.google.firebase.crashlytics.internal.common.AbstractC1843h.a.class, str);
        }

        public static com.google.firebase.crashlytics.internal.common.AbstractC1843h.a[] values() {
            return (com.google.firebase.crashlytics.internal.common.AbstractC1843h.a[]) f22080l.clone();
        }
    }

    public static java.lang.String A(java.lang.String str) {
        return s(str, "SHA-1");
    }

    public static java.lang.String B(java.io.InputStream inputStream) {
        java.util.Scanner useDelimiter = new java.util.Scanner(inputStream).useDelimiter("\\A");
        return useDelimiter.hasNext() ? useDelimiter.next() : "";
    }

    public static long a(android.content.Context context) {
        android.app.ActivityManager.MemoryInfo memoryInfo = new android.app.ActivityManager.MemoryInfo();
        ((android.app.ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
        return memoryInfo.availMem;
    }

    public static synchronized long b(android.content.Context context) {
        long j9;
        synchronized (com.google.firebase.crashlytics.internal.common.AbstractC1843h.class) {
            android.app.ActivityManager.MemoryInfo memoryInfo = new android.app.ActivityManager.MemoryInfo();
            ((android.app.ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
            j9 = memoryInfo.totalMem;
        }
        return j9;
    }

    public static long c(java.lang.String str) {
        long blockSize = new android.os.StatFs(str).getBlockSize();
        return (r0.getBlockCount() * blockSize) - (blockSize * r0.getAvailableBlocks());
    }

    public static boolean d(android.content.Context context) {
        if (!e(context, "android.permission.ACCESS_NETWORK_STATE")) {
            return true;
        }
        android.net.NetworkInfo activeNetworkInfo = ((android.net.ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnectedOrConnecting();
    }

    public static boolean e(android.content.Context context, java.lang.String str) {
        return context.checkCallingOrSelfPermission(str) == 0;
    }

    public static void f(java.io.Closeable closeable, java.lang.String str) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (java.io.IOException e9) {
                s5.f.f().e(str, e9);
            }
        }
    }

    public static void g(java.io.Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (java.lang.RuntimeException e9) {
                throw e9;
            } catch (java.lang.Exception unused) {
            }
        }
    }

    public static java.lang.String h(java.lang.String... strArr) {
        if (strArr != null && strArr.length != 0) {
            java.util.ArrayList arrayList = new java.util.ArrayList();
            int i9 = 0;
            for (java.lang.String str : strArr) {
                if (str != null) {
                    arrayList.add(str.replace("-", "").toLowerCase(java.util.Locale.US));
                }
            }
            java.util.Collections.sort(arrayList);
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            int size = arrayList.size();
            while (i9 < size) {
                java.lang.Object obj = arrayList.get(i9);
                i9++;
                sb.append((java.lang.String) obj);
            }
            java.lang.String sb2 = sb.toString();
            if (sb2.length() > 0) {
                return A(sb2);
            }
        }
        return null;
    }

    public static boolean i(android.content.Context context, java.lang.String str, boolean z9) {
        android.content.res.Resources resources;
        if (context != null && (resources = context.getResources()) != null) {
            int p9 = p(context, str, "bool");
            if (p9 > 0) {
                return resources.getBoolean(p9);
            }
            int p10 = p(context, str, "string");
            if (p10 > 0) {
                return java.lang.Boolean.parseBoolean(context.getString(p10));
            }
        }
        return z9;
    }

    public static java.util.List j(android.content.Context context) {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        int p9 = p(context, "com.google.firebase.crashlytics.build_ids_lib", "array");
        int p10 = p(context, "com.google.firebase.crashlytics.build_ids_arch", "array");
        int p11 = p(context, "com.google.firebase.crashlytics.build_ids_build_id", "array");
        if (p9 == 0 || p10 == 0 || p11 == 0) {
            s5.f.f().b(java.lang.String.format("Could not find resources: %d %d %d", java.lang.Integer.valueOf(p9), java.lang.Integer.valueOf(p10), java.lang.Integer.valueOf(p11)));
            return arrayList;
        }
        java.lang.String[] stringArray = context.getResources().getStringArray(p9);
        java.lang.String[] stringArray2 = context.getResources().getStringArray(p10);
        java.lang.String[] stringArray3 = context.getResources().getStringArray(p11);
        if (stringArray.length != stringArray3.length || stringArray2.length != stringArray3.length) {
            s5.f.f().b(java.lang.String.format("Lengths did not match: %d %d %d", java.lang.Integer.valueOf(stringArray.length), java.lang.Integer.valueOf(stringArray2.length), java.lang.Integer.valueOf(stringArray3.length)));
            return arrayList;
        }
        for (int i9 = 0; i9 < stringArray3.length; i9++) {
            arrayList.add(new com.google.firebase.crashlytics.internal.common.C1840e(stringArray[i9], stringArray2[i9], stringArray3[i9]));
        }
        return arrayList;
    }

    public static int k() {
        return com.google.firebase.crashlytics.internal.common.AbstractC1843h.a.b().ordinal();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    public static int l() {
        boolean x9 = x();
        ?? r02 = x9;
        if (y()) {
            r02 = (x9 ? 1 : 0) | 2;
        }
        return w() ? r02 | 4 : r02;
    }

    public static java.lang.String m(android.content.Context context) {
        int p9 = p(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
        if (p9 == 0) {
            p9 = p(context, "com.crashlytics.android.build_id", "string");
        }
        if (p9 != 0) {
            return context.getResources().getString(p9);
        }
        return null;
    }

    public static boolean n(android.content.Context context) {
        return (x() || ((android.hardware.SensorManager) context.getSystemService("sensor")).getDefaultSensor(8) == null) ? false : true;
    }

    public static java.lang.String o(android.content.Context context) {
        int i9 = context.getApplicationContext().getApplicationInfo().icon;
        if (i9 <= 0) {
            return context.getPackageName();
        }
        try {
            java.lang.String resourcePackageName = context.getResources().getResourcePackageName(i9);
            return "android".equals(resourcePackageName) ? context.getPackageName() : resourcePackageName;
        } catch (android.content.res.Resources.NotFoundException unused) {
            return context.getPackageName();
        }
    }

    public static int p(android.content.Context context, java.lang.String str, java.lang.String str2) {
        return context.getResources().getIdentifier(str, str2, o(context));
    }

    public static android.content.SharedPreferences q(android.content.Context context) {
        return context.getSharedPreferences("com.google.firebase.crashlytics", 0);
    }

    public static java.lang.String r(android.content.Context context) {
        int p9 = p(context, "com.google.firebase.crashlytics.version_control_info", "string");
        if (p9 == 0) {
            return null;
        }
        return context.getResources().getString(p9);
    }

    private static java.lang.String s(java.lang.String str, java.lang.String str2) {
        return t(str.getBytes(), str2);
    }

    private static java.lang.String t(byte[] bArr, java.lang.String str) {
        try {
            java.security.MessageDigest messageDigest = java.security.MessageDigest.getInstance(str);
            messageDigest.update(bArr);
            return u(messageDigest.digest());
        } catch (java.security.NoSuchAlgorithmException e9) {
            s5.f.f().e("Could not create hashing algorithm: " + str + ", returning empty string.", e9);
            return "";
        }
    }

    public static java.lang.String u(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        for (int i9 = 0; i9 < bArr.length; i9++) {
            byte b9 = bArr[i9];
            int i10 = i9 * 2;
            char[] cArr2 = f22068a;
            cArr[i10] = cArr2[(b9 & 255) >>> 4];
            cArr[i10 + 1] = cArr2[b9 & 15];
        }
        return new java.lang.String(cArr);
    }

    public static boolean v(android.content.Context context) {
        return (context.getApplicationInfo().flags & 2) != 0;
    }

    public static boolean w() {
        return android.os.Debug.isDebuggerConnected() || android.os.Debug.waitingForDebugger();
    }

    public static boolean x() {
        if (android.os.Build.PRODUCT.contains("sdk")) {
            return true;
        }
        java.lang.String str = android.os.Build.HARDWARE;
        return str.contains("goldfish") || str.contains("ranchu");
    }

    public static boolean y() {
        boolean x9 = x();
        java.lang.String str = android.os.Build.TAGS;
        if ((x9 || str == null || !str.contains("test-keys")) && !new java.io.File("/system/app/Superuser.apk").exists()) {
            return !x9 && new java.io.File("/system/xbin/su").exists();
        }
        return true;
    }

    public static boolean z(java.lang.String str, java.lang.String str2) {
        return str == null ? str2 == null : str.equals(str2);
    }
}
