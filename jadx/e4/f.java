package e4;

import android.os.Handler;
import android.os.Looper;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class f extends Handler {

    /* renamed from: a, reason: collision with root package name */
    private final Looper f18493a;

    public f(Looper looper) {
        super(looper);
        this.f18493a = Looper.getMainLooper();
    }

    public f(Looper looper, Handler.Callback callback) {
        super(looper, callback);
        this.f18493a = Looper.getMainLooper();
    }
}
