package U0;

import G7.n;
import P0.AbstractC0299u;
import U0.b;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class j extends ConnectivityManager.NetworkCallback {

    /* renamed from: a, reason: collision with root package name */
    public static final j f2670a = new j();

    /* renamed from: b, reason: collision with root package name */
    private static final Object f2671b = new Object();

    /* renamed from: c, reason: collision with root package name */
    private static final Map f2672c = new LinkedHashMap();

    /* renamed from: d, reason: collision with root package name */
    private static NetworkCapabilities f2673d;

    /* renamed from: e, reason: collision with root package name */
    private static boolean f2674e;

    static final class a extends n implements Function0 {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1 f2675b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ ConnectivityManager f2676c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ j f2677d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Function1 function1, ConnectivityManager connectivityManager, j jVar) {
            super(0);
            this.f2675b = function1;
            this.f2676c = connectivityManager;
            this.f2677d = jVar;
        }

        public final void c() {
            String str;
            Object obj = j.f2671b;
            Function1 function1 = this.f2675b;
            ConnectivityManager connectivityManager = this.f2676c;
            j jVar = this.f2677d;
            synchronized (obj) {
                try {
                    j.f2672c.remove(function1);
                    if (j.f2672c.isEmpty()) {
                        AbstractC0299u e5 = AbstractC0299u.e();
                        str = l.f2685a;
                        e5.a(str, "NetworkRequestConstraintController unregister shared callback");
                        connectivityManager.unregisterNetworkCallback(jVar);
                        j jVar2 = j.f2670a;
                        jVar2.e(null);
                        jVar2.f(false);
                    }
                    Unit unit = Unit.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            c();
            return Unit.a;
        }
    }

    private j() {
    }

    public final Function0 c(ConnectivityManager connectivityManager, NetworkRequest networkRequest, Function1 function1) {
        String str;
        boolean canBeSatisfiedBy;
        String str2;
        Intrinsics.checkNotNullParameter(connectivityManager, "connManager");
        Intrinsics.checkNotNullParameter(networkRequest, "networkRequest");
        Intrinsics.checkNotNullParameter(function1, "onConstraintState");
        synchronized (f2671b) {
            try {
                Map map = f2672c;
                boolean isEmpty = map.isEmpty();
                map.put(function1, networkRequest);
                if (isEmpty) {
                    AbstractC0299u e5 = AbstractC0299u.e();
                    str2 = l.f2685a;
                    e5.a(str2, "NetworkRequestConstraintController register shared callback");
                    connectivityManager.registerDefaultNetworkCallback(this);
                }
                AbstractC0299u e6 = AbstractC0299u.e();
                str = l.f2685a;
                e6.a(str, "NetworkRequestConstraintController send initial capabilities");
                canBeSatisfiedBy = networkRequest.canBeSatisfiedBy(f2670a.d(connectivityManager));
                function1.invoke(canBeSatisfiedBy ? b.a.f2647a : new b.C0053b(7));
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return new a(function1, connectivityManager, this);
    }

    public final NetworkCapabilities d(ConnectivityManager connectivityManager) {
        Network activeNetwork;
        Intrinsics.checkNotNullParameter(connectivityManager, "<this>");
        if (f2674e) {
            return f2673d;
        }
        activeNetwork = connectivityManager.getActiveNetwork();
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
        f2673d = networkCapabilities;
        f2674e = true;
        return networkCapabilities;
    }

    public final void e(NetworkCapabilities networkCapabilities) {
        f2673d = networkCapabilities;
    }

    public final void f(boolean z5) {
        f2674e = z5;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        String str;
        boolean canBeSatisfiedBy;
        Intrinsics.checkNotNullParameter(network, "network");
        Intrinsics.checkNotNullParameter(networkCapabilities, "networkCapabilities");
        AbstractC0299u e5 = AbstractC0299u.e();
        str = l.f2685a;
        e5.a(str, "NetworkRequestConstraintController onCapabilitiesChanged callback");
        synchronized (f2671b) {
            try {
                f2673d = networkCapabilities;
                for (Map.Entry entry : f2672c.entrySet()) {
                    Function1 function1 = (Function1) entry.getKey();
                    canBeSatisfiedBy = ((NetworkRequest) entry.getValue()).canBeSatisfiedBy(networkCapabilities);
                    function1.invoke(canBeSatisfiedBy ? b.a.f2647a : new b.C0053b(7));
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLost(Network network) {
        String str;
        Intrinsics.checkNotNullParameter(network, "network");
        AbstractC0299u e5 = AbstractC0299u.e();
        str = l.f2685a;
        e5.a(str, "NetworkRequestConstraintController onLost callback");
        synchronized (f2671b) {
            try {
                f2673d = null;
                Iterator it = f2672c.keySet().iterator();
                while (it.hasNext()) {
                    ((Function1) it.next()).invoke(new b.C0053b(7));
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
