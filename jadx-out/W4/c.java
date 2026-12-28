package W4;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class c extends java.lang.Thread {

    /* renamed from: a, reason: collision with root package name */
    public android.os.Handler f5463a;

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        android.util.Log.i("ChoreographerCallback", "Starting looper thread");
        android.os.Looper.prepare();
        this.f5463a = new android.os.Handler();
        android.os.Looper.loop();
        android.util.Log.i("ChoreographerCallback", "Terminating looper thread");
    }
}
