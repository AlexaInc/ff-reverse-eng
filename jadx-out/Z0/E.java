package Z0;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class E {

    /* renamed from: a, reason: collision with root package name */
    private static final java.lang.String f5892a;

    static {
        java.lang.String i9 = P0.AbstractC0581u.i("WakeLocks");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(i9, "tagWithPrefix(\"WakeLocks\")");
        f5892a = i9;
    }

    public static final void a() {
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
        Z0.F f9 = Z0.F.f5893a;
        synchronized (f9) {
            linkedHashMap.putAll(f9.a());
            kotlin.Unit unit = kotlin.Unit.f27331a;
        }
        for (java.util.Map.Entry entry : linkedHashMap.entrySet()) {
            android.os.PowerManager.WakeLock wakeLock = (android.os.PowerManager.WakeLock) entry.getKey();
            java.lang.String str = (java.lang.String) entry.getValue();
            if (wakeLock != null && wakeLock.isHeld()) {
                P0.AbstractC0581u.e().k(f5892a, "WakeLock held for " + str);
            }
        }
    }

    public static final android.os.PowerManager.WakeLock b(android.content.Context context, java.lang.String tag) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(tag, "tag");
        java.lang.Object systemService = context.getApplicationContext().getSystemService("power");
        kotlin.jvm.internal.Intrinsics.d(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        java.lang.String str = "WorkManager: " + tag;
        android.os.PowerManager.WakeLock wakeLock = ((android.os.PowerManager) systemService).newWakeLock(1, str);
        Z0.F f9 = Z0.F.f5893a;
        synchronized (f9) {
        }
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(wakeLock, "wakeLock");
        return wakeLock;
    }
}
