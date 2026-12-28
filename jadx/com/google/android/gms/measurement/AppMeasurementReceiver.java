package com.google.android.gms.measurement;

import android.content.Context;
import android.content.Intent;
import r0.AbstractC2303a;
import r4.C2343s;
import r4.r;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class AppMeasurementReceiver extends AbstractC2303a implements r {

    /* renamed from: c, reason: collision with root package name */
    private C2343s f15697c;

    @Override // r4.r
    public void a(Context context, Intent intent) {
        AbstractC2303a.c(context, intent);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (this.f15697c == null) {
            this.f15697c = new C2343s(this);
        }
        this.f15697c.a(context, intent);
    }
}
