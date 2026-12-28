package T7;

/* loaded from: /home/user/ff_apk/classes3.dex */
abstract /* synthetic */ class I {

    /* renamed from: a, reason: collision with root package name */
    private static final int f4620a = java.lang.Runtime.getRuntime().availableProcessors();

    public static final int a() {
        return f4620a;
    }

    public static final java.lang.String b(java.lang.String str) {
        try {
            return java.lang.System.getProperty(str);
        } catch (java.lang.SecurityException unused) {
            return null;
        }
    }
}
