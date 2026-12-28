package c;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* renamed from: c.x0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0621x0 extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ E0 f9256a;

    public C0621x0(E0 e02) {
        this.f9256a = e02;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        intent.setExtrasClassLoader(a.e1.class.getClassLoader());
        P0.F("recv by UnityPlayerActivity", intent);
        this.f9256a.f9088a.e(intent.getIntExtra("web_view_id", -1), (a.e1) intent.getParcelableExtra("web_view_status"));
    }
}
