package com.google.android.gms.measurement;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class AppMeasurementReceiver extends r0.AbstractC3151a implements r4.r {

    /* renamed from: c, reason: collision with root package name */
    private r4.C3191s f18780c;

    @Override // r4.r
    public void a(android.content.Context context, android.content.Intent intent) {
        r0.AbstractC3151a.c(context, intent);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(android.content.Context context, android.content.Intent intent) {
        if (this.f18780c == null) {
            this.f18780c = new r4.C3191s(this);
        }
        this.f18780c.a(context, intent);
    }
}
