package W0;

import P0.AbstractC0299u;
import Z0.p;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class k {

    /* renamed from: a, reason: collision with root package name */
    private static final String f3217a;

    static {
        String i5 = AbstractC0299u.i("NetworkStateTracker");
        Intrinsics.checkNotNullExpressionValue(i5, "tagWithPrefix(\"NetworkStateTracker\")");
        f3217a = i5;
    }

    public static final h a(Context context, a1.c cVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cVar, "taskExecutor");
        return Build.VERSION.SDK_INT >= 24 ? new j(context, cVar) : new l(context, cVar);
    }

    public static final U0.e c(ConnectivityManager connectivityManager) {
        Intrinsics.checkNotNullParameter(connectivityManager, "<this>");
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        boolean z5 = false;
        boolean z6 = activeNetworkInfo != null && activeNetworkInfo.isConnected();
        boolean e5 = e(connectivityManager);
        boolean a5 = Q.a.a(connectivityManager);
        if (activeNetworkInfo != null && !activeNetworkInfo.isRoaming()) {
            z5 = true;
        }
        return new U0.e(z6, e5, a5, z5);
    }

    public static final U0.e d(NetworkCapabilities networkCapabilities) {
        Intrinsics.checkNotNullParameter(networkCapabilities, "<this>");
        return new U0.e(networkCapabilities.hasCapability(12), networkCapabilities.hasCapability(16), !networkCapabilities.hasCapability(11), networkCapabilities.hasCapability(18));
    }

    public static final boolean e(ConnectivityManager connectivityManager) {
        Intrinsics.checkNotNullParameter(connectivityManager, "<this>");
        if (Build.VERSION.SDK_INT < 23) {
            return false;
        }
        try {
            NetworkCapabilities a5 = Z0.o.a(connectivityManager, p.a(connectivityManager));
            if (a5 != null) {
                return Z0.o.b(a5, 16);
            }
            return false;
        } catch (SecurityException e5) {
            AbstractC0299u.e().d(f3217a, "Unable to validate active network", e5);
            return false;
        }
    }
}
