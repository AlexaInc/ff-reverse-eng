package Q0;

import android.os.Handler;
import android.os.Looper;

/* renamed from: Q0.e, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class C0305e implements P0.G {

    /* renamed from: a, reason: collision with root package name */
    private final Handler f2059a = R.h.a(Looper.getMainLooper());

    @Override // P0.G
    public void a(long j5, Runnable runnable) {
        this.f2059a.postDelayed(runnable, j5);
    }

    @Override // P0.G
    public void b(Runnable runnable) {
        this.f2059a.removeCallbacks(runnable);
    }
}
