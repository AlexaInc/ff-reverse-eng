package androidx.lifecycle;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.lifecycle.v, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractServiceC0525v extends Service implements r {

    /* renamed from: a, reason: collision with root package name */
    private final S f7362a = new S(this);

    @Override // androidx.lifecycle.r
    public AbstractC0515k getLifecycle() {
        return this.f7362a.a();
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        this.f7362a.b();
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        this.f7362a.c();
        super.onCreate();
    }

    @Override // android.app.Service
    public void onDestroy() {
        this.f7362a.d();
        super.onDestroy();
    }

    @Override // android.app.Service
    public void onStart(Intent intent, int i5) {
        this.f7362a.e();
        super.onStart(intent, i5);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i5, int i6) {
        return super.onStartCommand(intent, i5, i6);
    }
}
