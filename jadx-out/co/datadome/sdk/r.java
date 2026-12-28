package co.datadome.sdk;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class r {

    /* renamed from: a, reason: collision with root package name */
    static java.util.concurrent.atomic.AtomicBoolean f12559a = new java.util.concurrent.atomic.AtomicBoolean(false);

    static void a(java.lang.String str) {
        if (f12559a.get()) {
            android.util.Log.d("DataDome", str);
        }
    }
}
