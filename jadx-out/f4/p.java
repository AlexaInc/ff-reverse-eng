package f4;

/* loaded from: /home/user/ff_apk/classes.dex */
public class p extends android.os.Handler {

    /* renamed from: a, reason: collision with root package name */
    private final android.os.Looper f23891a;

    public p(android.os.Looper looper) {
        super(looper);
        this.f23891a = android.os.Looper.getMainLooper();
    }

    public p(android.os.Looper looper, android.os.Handler.Callback callback) {
        super(looper, callback);
        this.f23891a = android.os.Looper.getMainLooper();
    }
}
