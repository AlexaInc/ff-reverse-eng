package R;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class u {

    /* renamed from: a, reason: collision with root package name */
    private static long f3689a;

    /* renamed from: b, reason: collision with root package name */
    private static java.lang.reflect.Method f3690b;

    /* renamed from: c, reason: collision with root package name */
    private static java.lang.reflect.Method f3691c;

    /* renamed from: d, reason: collision with root package name */
    private static java.lang.reflect.Method f3692d;

    /* renamed from: e, reason: collision with root package name */
    private static java.lang.reflect.Method f3693e;

    static {
        if (android.os.Build.VERSION.SDK_INT < 29) {
            try {
                f3689a = android.os.Trace.class.getField("TRACE_TAG_APP").getLong(null);
                java.lang.Class cls = java.lang.Long.TYPE;
                f3690b = android.os.Trace.class.getMethod("isTagEnabled", cls);
                java.lang.Class cls2 = java.lang.Integer.TYPE;
                f3691c = android.os.Trace.class.getMethod("asyncTraceBegin", cls, java.lang.String.class, cls2);
                f3692d = android.os.Trace.class.getMethod("asyncTraceEnd", cls, java.lang.String.class, cls2);
                f3693e = android.os.Trace.class.getMethod("traceCounter", cls, java.lang.String.class, cls2);
            } catch (java.lang.Exception e9) {
                android.util.Log.i("TraceCompat", "Unable to initialize via reflection.", e9);
            }
        }
    }

    public static void a(java.lang.String str) {
        android.os.Trace.beginSection(str);
    }

    public static void b() {
        android.os.Trace.endSection();
    }
}
