package c;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* renamed from: c.i0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0592i0 extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ E0 f9226a;

    public C0592i0(E0 e02) {
        this.f9226a = e02;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        P0.F("recv by UnityPlayerActivity", intent);
        this.f9226a.f9088a.J(-1, "ping_resp");
    }
}
