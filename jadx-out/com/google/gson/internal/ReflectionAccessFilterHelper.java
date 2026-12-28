package com.google.gson.internal;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class ReflectionAccessFilterHelper {

    private static abstract class AccessChecker {
        public static final com.google.gson.internal.ReflectionAccessFilterHelper.AccessChecker INSTANCE;

        /* JADX WARN: Removed duplicated region for block: B:5:0x001f  */
        static {
            /*
                boolean r0 = com.google.gson.internal.JavaVersion.isJava9OrLater()
                if (r0 == 0) goto L1c
                java.lang.Class<java.lang.reflect.AccessibleObject> r0 = java.lang.reflect.AccessibleObject.class
                java.lang.String r1 = "canAccess"
                r2 = 1
                java.lang.Class[] r2 = new java.lang.Class[r2]     // Catch: java.lang.NoSuchMethodException -> L1c
                java.lang.Class<java.lang.Object> r3 = java.lang.Object.class
                r4 = 0
                r2[r4] = r3     // Catch: java.lang.NoSuchMethodException -> L1c
                java.lang.reflect.Method r0 = r0.getDeclaredMethod(r1, r2)     // Catch: java.lang.NoSuchMethodException -> L1c
                com.google.gson.internal.ReflectionAccessFilterHelper$AccessChecker$1 r1 = new com.google.gson.internal.ReflectionAccessFilterHelper$AccessChecker$1     // Catch: java.lang.NoSuchMethodException -> L1c
                r1.<init>()     // Catch: java.lang.NoSuchMethodException -> L1c
                goto L1d
            L1c:
                r1 = 0
            L1d:
                if (r1 != 0) goto L24
                com.google.gson.internal.ReflectionAccessFilterHelper$AccessChecker$2 r1 = new com.google.gson.internal.ReflectionAccessFilterHelper$AccessChecker$2
                r1.<init>()
            L24:
                com.google.gson.internal.ReflectionAccessFilterHelper.AccessChecker.INSTANCE = r1
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.gson.internal.ReflectionAccessFilterHelper.AccessChecker.<clinit>():void");
        }

        private AccessChecker() {
        }

        public abstract boolean canAccess(java.lang.reflect.AccessibleObject accessibleObject, java.lang.Object obj);
    }

    private ReflectionAccessFilterHelper() {
    }

    public static boolean canAccess(java.lang.reflect.AccessibleObject accessibleObject, java.lang.Object obj) {
        return com.google.gson.internal.ReflectionAccessFilterHelper.AccessChecker.INSTANCE.canAccess(accessibleObject, obj);
    }

    public static com.google.gson.ReflectionAccessFilter.FilterResult getFilterResult(java.util.List<com.google.gson.ReflectionAccessFilter> list, java.lang.Class<?> cls) {
        java.util.Iterator<com.google.gson.ReflectionAccessFilter> it = list.iterator();
        while (it.hasNext()) {
            com.google.gson.ReflectionAccessFilter.FilterResult check = it.next().check(cls);
            if (check != com.google.gson.ReflectionAccessFilter.FilterResult.INDECISIVE) {
                return check;
            }
        }
        return com.google.gson.ReflectionAccessFilter.FilterResult.ALLOW;
    }

    public static boolean isAndroidType(java.lang.Class<?> cls) {
        return isAndroidType(cls.getName());
    }

    public static boolean isAnyPlatformType(java.lang.Class<?> cls) {
        java.lang.String name = cls.getName();
        return isAndroidType(name) || name.startsWith("kotlin.") || name.startsWith("kotlinx.") || name.startsWith("scala.");
    }

    public static boolean isJavaType(java.lang.Class<?> cls) {
        return isJavaType(cls.getName());
    }

    private static boolean isAndroidType(java.lang.String str) {
        return str.startsWith("android.") || str.startsWith("androidx.") || isJavaType(str);
    }

    private static boolean isJavaType(java.lang.String str) {
        return str.startsWith("java.") || str.startsWith("javax.");
    }
}
