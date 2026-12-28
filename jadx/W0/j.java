package W0;

import P0.AbstractC0299u;
import Z0.q;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class j extends h {

    /* renamed from: f, reason: collision with root package name */
    private final ConnectivityManager f3214f;

    /* renamed from: g, reason: collision with root package name */
    private final a f3215g;

    public static final class a extends ConnectivityManager.NetworkCallback {
        a() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            String str;
            Intrinsics.checkNotNullParameter(network, "network");
            Intrinsics.checkNotNullParameter(networkCapabilities, "capabilities");
            AbstractC0299u e5 = AbstractC0299u.e();
            str = k.f3217a;
            e5.a(str, "Network capabilities changed: " + networkCapabilities);
            j jVar = j.this;
            jVar.g(Build.VERSION.SDK_INT >= 28 ? k.d(networkCapabilities) : k.c(jVar.f3214f));
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            String str;
            Intrinsics.checkNotNullParameter(network, "network");
            AbstractC0299u e5 = AbstractC0299u.e();
            str = k.f3217a;
            e5.a(str, "Network connection lost");
            j jVar = j.this;
            jVar.g(k.c(jVar.f3214f));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(Context context, a1.c cVar) {
        super(context, cVar);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cVar, "taskExecutor");
        Object systemService = d().getSystemService("connectivity");
        Intrinsics.d(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        this.f3214f = (ConnectivityManager) systemService;
        this.f3215g = new a();
    }

    @Override // W0.h
    public void h() {
        String str;
        String str2;
        String str3;
        try {
            AbstractC0299u e5 = AbstractC0299u.e();
            str3 = k.f3217a;
            e5.a(str3, "Registering network callback");
            q.a(this.f3214f, this.f3215g);
        } catch (IllegalArgumentException e6) {
            AbstractC0299u e7 = AbstractC0299u.e();
            str2 = k.f3217a;
            e7.d(str2, "Received exception while registering network callback", e6);
        } catch (SecurityException e8) {
            AbstractC0299u e9 = AbstractC0299u.e();
            str = k.f3217a;
            e9.d(str, "Received exception while registering network callback", e8);
        }
    }

    @Override // W0.h
    public void i() {
        String str;
        String str2;
        String str3;
        try {
            AbstractC0299u e5 = AbstractC0299u.e();
            str3 = k.f3217a;
            e5.a(str3, "Unregistering network callback");
            Z0.o.c(this.f3214f, this.f3215g);
        } catch (IllegalArgumentException e6) {
            AbstractC0299u e7 = AbstractC0299u.e();
            str2 = k.f3217a;
            e7.d(str2, "Received exception while unregistering network callback", e6);
        } catch (SecurityException e8) {
            AbstractC0299u e9 = AbstractC0299u.e();
            str = k.f3217a;
            e9.d(str, "Received exception while unregistering network callback", e8);
        }
    }

    @Override // W0.h
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public U0.e e() {
        return k.c(this.f3214f);
    }
}
