package com.google.android.gms.common.api.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zabv extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    Context f12754a;

    /* renamed from: b, reason: collision with root package name */
    private final zabu f12755b;

    public zabv(zabu zabuVar) {
        this.f12755b = zabuVar;
    }

    public final void a(Context context) {
        this.f12754a = context;
    }

    public final synchronized void b() {
        try {
            Context context = this.f12754a;
            if (context != null) {
                context.unregisterReceiver(this);
            }
            this.f12754a = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Uri data = intent.getData();
        if ("com.google.android.gms".equals(data != null ? data.getSchemeSpecificPart() : null)) {
            this.f12755b.a();
            b();
        }
    }
}
