package Q0;

/* renamed from: Q0.e, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public class C0587e implements P0.G {

    /* renamed from: a, reason: collision with root package name */
    private final android.os.Handler f3459a = R.h.a(android.os.Looper.getMainLooper());

    @Override // P0.G
    public void a(long j9, java.lang.Runnable runnable) {
        this.f3459a.postDelayed(runnable, j9);
    }

    @Override // P0.G
    public void b(java.lang.Runnable runnable) {
        this.f3459a.removeCallbacks(runnable);
    }
}
