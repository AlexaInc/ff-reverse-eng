package Z0;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class p {
    public static final android.net.Network a(android.net.ConnectivityManager connectivityManager) {
        android.net.Network activeNetwork;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(connectivityManager, "<this>");
        activeNetwork = connectivityManager.getActiveNetwork();
        return activeNetwork;
    }
}
