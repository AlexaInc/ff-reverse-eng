package com.google.android.play.core.review;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class k {

    /* renamed from: a, reason: collision with root package name */
    private static final java.util.Set f21312a = new java.util.HashSet(java.util.Arrays.asList("native", "unity"));

    /* renamed from: b, reason: collision with root package name */
    private static final java.util.Map f21313b = new java.util.HashMap();

    /* renamed from: c, reason: collision with root package name */
    private static final T4.i f21314c = new T4.i("PlayCoreVersion");

    public static android.os.Bundle a() {
        android.os.Bundle bundle = new android.os.Bundle();
        java.util.Map b9 = b();
        bundle.putInt("playcore_version_code", ((java.lang.Integer) b9.get("java")).intValue());
        if (b9.containsKey("native")) {
            bundle.putInt("playcore_native_version", ((java.lang.Integer) b9.get("native")).intValue());
        }
        if (b9.containsKey("unity")) {
            bundle.putInt("playcore_unity_version", ((java.lang.Integer) b9.get("unity")).intValue());
        }
        return bundle;
    }

    public static synchronized java.util.Map b() {
        java.util.Map map;
        synchronized (com.google.android.play.core.review.k.class) {
            map = f21313b;
            map.put("java", 11004);
        }
        return map;
    }
}
