package f4;

import android.os.Handler;
import android.os.Looper;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class p extends Handler {

    /* renamed from: a, reason: collision with root package name */
    private final Looper f18734a;

    public p(Looper looper) {
        super(looper);
        this.f18734a = Looper.getMainLooper();
    }

    public p(Looper looper, Handler.Callback callback) {
        super(looper, callback);
        this.f18734a = Looper.getMainLooper();
    }
}
