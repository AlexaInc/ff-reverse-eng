package d4;

import android.os.Handler;
import android.os.Looper;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class g extends Handler {

    /* renamed from: a, reason: collision with root package name */
    private final Looper f18376a;

    public g(Looper looper) {
        super(looper);
        this.f18376a = Looper.getMainLooper();
    }

    public g(Looper looper, Handler.Callback callback) {
        super(looper, callback);
        this.f18376a = Looper.getMainLooper();
    }
}
