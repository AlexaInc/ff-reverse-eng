package com.google.android.gms.common.api.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zabv extends android.content.BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    android.content.Context f15837a;

    /* renamed from: b, reason: collision with root package name */
    private final com.google.android.gms.common.api.internal.zabu f15838b;

    public zabv(com.google.android.gms.common.api.internal.zabu zabuVar) {
        this.f15838b = zabuVar;
    }

    public final void a(android.content.Context context) {
        this.f15837a = context;
    }

    public final synchronized void b() {
        try {
            android.content.Context context = this.f15837a;
            if (context != null) {
                context.unregisterReceiver(this);
            }
            this.f15837a = null;
        } catch (java.lang.Throwable th) {
            throw th;
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(android.content.Context context, android.content.Intent intent) {
        android.net.Uri data = intent.getData();
        if ("com.google.android.gms".equals(data != null ? data.getSchemeSpecificPart() : null)) {
            this.f15838b.a();
            b();
        }
    }
}
