package k8;

/* renamed from: k8.e, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class C2691e {

    /* renamed from: a, reason: collision with root package name */
    public static final k8.C2691e f27304a = new k8.C2691e();

    /* renamed from: b, reason: collision with root package name */
    private static final java.util.concurrent.CopyOnWriteArraySet f27305b = new java.util.concurrent.CopyOnWriteArraySet();

    /* renamed from: c, reason: collision with root package name */
    private static final java.util.Map f27306c;

    static {
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
        java.lang.Package r22 = Z7.z.class.getPackage();
        java.lang.String name = r22 != null ? r22.getName() : null;
        if (name != null) {
            linkedHashMap.put(name, "OkHttp");
        }
        java.lang.String name2 = Z7.z.class.getName();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(name2, "OkHttpClient::class.java.name");
        linkedHashMap.put(name2, "okhttp.OkHttpClient");
        java.lang.String name3 = h8.C2091e.class.getName();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(name3, "Http2::class.java.name");
        linkedHashMap.put(name3, "okhttp.Http2");
        java.lang.String name4 = d8.e.class.getName();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(name4, "TaskRunner::class.java.name");
        linkedHashMap.put(name4, "okhttp.TaskRunner");
        linkedHashMap.put("okhttp3.mockwebserver.MockWebServer", "okhttp.MockWebServer");
        f27306c = kotlin.collections.F.t(linkedHashMap);
    }

    private C2691e() {
    }

    private final void c(java.lang.String str, java.lang.String str2) {
        java.util.logging.Logger logger = java.util.logging.Logger.getLogger(str);
        if (f27305b.add(logger)) {
            logger.setUseParentHandlers(false);
            logger.setLevel(android.util.Log.isLoggable(str2, 3) ? java.util.logging.Level.FINE : android.util.Log.isLoggable(str2, 4) ? java.util.logging.Level.INFO : java.util.logging.Level.WARNING);
            logger.addHandler(k8.f.f27307a);
        }
    }

    private final java.lang.String d(java.lang.String str) {
        java.lang.String str2 = (java.lang.String) f27306c.get(str);
        return str2 == null ? kotlin.text.StringsKt.R0(str, 23) : str2;
    }

    public final void a(java.lang.String loggerName, int i9, java.lang.String message, java.lang.Throwable th) {
        int min;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(loggerName, "loggerName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(message, "message");
        java.lang.String d9 = d(loggerName);
        if (android.util.Log.isLoggable(d9, i9)) {
            if (th != null) {
                message = message + '\n' + android.util.Log.getStackTraceString(th);
            }
            java.lang.String str = message;
            int length = str.length();
            int i10 = 0;
            while (i10 < length) {
                int Y8 = kotlin.text.StringsKt.Y(str, '\n', i10, false, 4, null);
                if (Y8 == -1) {
                    Y8 = length;
                }
                while (true) {
                    min = java.lang.Math.min(Y8, i10 + 4000);
                    java.lang.String substring = str.substring(i10, min);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                    android.util.Log.println(i9, d9, substring);
                    if (min >= Y8) {
                        break;
                    } else {
                        i10 = min;
                    }
                }
                i10 = min + 1;
            }
        }
    }

    public final void b() {
        for (java.util.Map.Entry entry : f27306c.entrySet()) {
            c((java.lang.String) entry.getKey(), (java.lang.String) entry.getValue());
        }
    }
}
