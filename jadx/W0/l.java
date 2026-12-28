package W0;

import P0.AbstractC0299u;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class l extends e {

    /* renamed from: g, reason: collision with root package name */
    private final ConnectivityManager f3218g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(Context context, a1.c cVar) {
        super(context, cVar);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cVar, "taskExecutor");
        Object systemService = d().getSystemService("connectivity");
        Intrinsics.d(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        this.f3218g = (ConnectivityManager) systemService;
    }

    @Override // W0.e
    public IntentFilter j() {
        return new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
    }

    @Override // W0.e
    public void k(Intent intent) {
        String str;
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (Intrinsics.a(intent.getAction(), "android.net.conn.CONNECTIVITY_CHANGE")) {
            AbstractC0299u e5 = AbstractC0299u.e();
            str = k.f3217a;
            e5.a(str, "Network broadcast received");
            g(k.c(this.f3218g));
        }
    }

    @Override // W0.h
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public U0.e e() {
        return k.c(this.f3218g);
    }
}
