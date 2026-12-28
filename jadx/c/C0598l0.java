package c;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* renamed from: c.l0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0598l0 extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ E0 f9239a;

    public C0598l0(E0 e02) {
        this.f9239a = e02;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        P0.F("recv by UnityPlayerActivity", intent);
        P0.E(this.f9239a.f9088a, intent.getIntExtra("activity_pid", 0));
    }
}
