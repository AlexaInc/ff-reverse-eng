package S;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class b {
    static android.os.Handler a() {
        return android.os.Looper.myLooper() == null ? new android.os.Handler(android.os.Looper.getMainLooper()) : new android.os.Handler();
    }
}
