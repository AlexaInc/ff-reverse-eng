package W0;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class k {

    /* renamed from: a, reason: collision with root package name */
    private static final java.lang.String f5361a;

    static {
        java.lang.String i9 = P0.AbstractC0581u.i("NetworkStateTracker");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(i9, "tagWithPrefix(\"NetworkStateTracker\")");
        f5361a = i9;
    }

    public static final W0.h a(android.content.Context context, a1.c taskExecutor) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(taskExecutor, "taskExecutor");
        return android.os.Build.VERSION.SDK_INT >= 24 ? new W0.j(context, taskExecutor) : new W0.l(context, taskExecutor);
    }

    public static final U0.e c(android.net.ConnectivityManager connectivityManager) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(connectivityManager, "<this>");
        android.net.NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        boolean z9 = false;
        boolean z10 = activeNetworkInfo != null && activeNetworkInfo.isConnected();
        boolean e9 = e(connectivityManager);
        boolean a9 = Q.a.a(connectivityManager);
        if (activeNetworkInfo != null && !activeNetworkInfo.isRoaming()) {
            z9 = true;
        }
        return new U0.e(z10, e9, a9, z9);
    }

    public static final U0.e d(android.net.NetworkCapabilities networkCapabilities) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(networkCapabilities, "<this>");
        return new U0.e(networkCapabilities.hasCapability(12), networkCapabilities.hasCapability(16), !networkCapabilities.hasCapability(11), networkCapabilities.hasCapability(18));
    }

    public static final boolean e(android.net.ConnectivityManager connectivityManager) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(connectivityManager, "<this>");
        if (android.os.Build.VERSION.SDK_INT < 23) {
            return false;
        }
        try {
            android.net.NetworkCapabilities a9 = Z0.o.a(connectivityManager, Z0.p.a(connectivityManager));
            if (a9 != null) {
                return Z0.o.b(a9, 16);
            }
            return false;
        } catch (java.lang.SecurityException e9) {
            P0.AbstractC0581u.e().d(f5361a, "Unable to validate active network", e9);
            return false;
        }
    }
}
