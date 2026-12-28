package androidx.work.impl.background.systemalarm;

import P0.AbstractC0299u;
import Z0.E;
import android.content.Intent;
import androidx.lifecycle.AbstractServiceC0525v;
import androidx.work.impl.background.systemalarm.e;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class SystemAlarmService extends AbstractServiceC0525v implements e.c {

    /* renamed from: d, reason: collision with root package name */
    private static final String f8758d = AbstractC0299u.i("SystemAlarmService");

    /* renamed from: b, reason: collision with root package name */
    private e f8759b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f8760c;

    private void f() {
        e eVar = new e(this);
        this.f8759b = eVar;
        eVar.m(this);
    }

    @Override // androidx.work.impl.background.systemalarm.e.c
    public void a() {
        this.f8760c = true;
        AbstractC0299u.e().a(f8758d, "All commands completed in dispatcher");
        E.a();
        stopSelf();
    }

    @Override // androidx.lifecycle.AbstractServiceC0525v, android.app.Service
    public void onCreate() {
        super.onCreate();
        f();
        this.f8760c = false;
    }

    @Override // androidx.lifecycle.AbstractServiceC0525v, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.f8760c = true;
        this.f8759b.k();
    }

    @Override // androidx.lifecycle.AbstractServiceC0525v, android.app.Service
    public int onStartCommand(Intent intent, int i5, int i6) {
        super.onStartCommand(intent, i5, i6);
        if (this.f8760c) {
            AbstractC0299u.e().f(f8758d, "Re-initializing SystemAlarmDispatcher after a request to shut-down.");
            this.f8759b.k();
            f();
            this.f8760c = false;
        }
        if (intent == null) {
            return 3;
        }
        this.f8759b.b(intent, i6);
        return 3;
    }
}
