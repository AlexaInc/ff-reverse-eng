package r8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class a {
    public static java.lang.Object a(java.lang.Class cls, java.lang.reflect.InvocationHandler invocationHandler) {
        if (invocationHandler == null) {
            return null;
        }
        return cls.cast(java.lang.reflect.Proxy.newProxyInstance(r8.a.class.getClassLoader(), new java.lang.Class[]{cls}, invocationHandler));
    }

    public static boolean b(java.util.Collection collection, java.lang.String str) {
        if (collection.contains(str)) {
            return true;
        }
        if (!c()) {
            return false;
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append(str);
        sb.append(":dev");
        return collection.contains(sb.toString());
    }

    private static boolean c() {
        java.lang.String str = android.os.Build.TYPE;
        return "eng".equals(str) || "userdebug".equals(str);
    }
}
