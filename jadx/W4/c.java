package W4;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class c extends Thread {

    /* renamed from: a, reason: collision with root package name */
    public Handler f3319a;

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Log.i("ChoreographerCallback", "Starting looper thread");
        Looper.prepare();
        this.f3319a = new Handler();
        Looper.loop();
        Log.i("ChoreographerCallback", "Terminating looper thread");
    }
}
