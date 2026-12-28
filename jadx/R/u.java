package R;

import android.os.Build;
import android.os.Trace;
import android.util.Log;
import java.lang.reflect.Method;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class u {

    /* renamed from: a, reason: collision with root package name */
    private static long f2165a;

    /* renamed from: b, reason: collision with root package name */
    private static Method f2166b;

    /* renamed from: c, reason: collision with root package name */
    private static Method f2167c;

    /* renamed from: d, reason: collision with root package name */
    private static Method f2168d;

    /* renamed from: e, reason: collision with root package name */
    private static Method f2169e;

    static {
        if (Build.VERSION.SDK_INT < 29) {
            try {
                f2165a = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                Class cls = Long.TYPE;
                f2166b = Trace.class.getMethod("isTagEnabled", cls);
                Class cls2 = Integer.TYPE;
                f2167c = Trace.class.getMethod("asyncTraceBegin", cls, String.class, cls2);
                f2168d = Trace.class.getMethod("asyncTraceEnd", cls, String.class, cls2);
                f2169e = Trace.class.getMethod("traceCounter", cls, String.class, cls2);
            } catch (Exception e5) {
                Log.i("TraceCompat", "Unable to initialize via reflection.", e5);
            }
        }
    }

    public static void a(String str) {
        Trace.beginSection(str);
    }

    public static void b() {
        Trace.endSection();
    }
}
