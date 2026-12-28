package U0;

import G7.n;
import G7.z;
import P0.AbstractC0299u;
import U0.b;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class c extends ConnectivityManager.NetworkCallback {

    /* renamed from: b, reason: collision with root package name */
    public static final a f2649b = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final Function1 f2650a;

    public static final class a {

        /* renamed from: U0.c$a$a, reason: collision with other inner class name */
        static final class C0054a extends n implements Function0 {

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ z f2651b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ ConnectivityManager f2652c;

            /* renamed from: d, reason: collision with root package name */
            final /* synthetic */ c f2653d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0054a(z zVar, ConnectivityManager connectivityManager, c cVar) {
                super(0);
                this.f2651b = zVar;
                this.f2652c = connectivityManager;
                this.f2653d = cVar;
            }

            public final void c() {
                String str;
                if (this.f2651b.a) {
                    AbstractC0299u e5 = AbstractC0299u.e();
                    str = l.f2685a;
                    e5.a(str, "NetworkRequestConstraintController unregister callback");
                    this.f2652c.unregisterNetworkCallback(this.f2653d);
                }
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                c();
                return Unit.a;
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Function0 a(ConnectivityManager connectivityManager, NetworkRequest networkRequest, Function1 function1) {
            String str;
            String str2;
            Intrinsics.checkNotNullParameter(connectivityManager, "connManager");
            Intrinsics.checkNotNullParameter(networkRequest, "networkRequest");
            Intrinsics.checkNotNullParameter(function1, "onConstraintState");
            c cVar = new c(function1, null);
            z zVar = new z();
            try {
                AbstractC0299u e5 = AbstractC0299u.e();
                str2 = l.f2685a;
                e5.a(str2, "NetworkRequestConstraintController register callback");
                connectivityManager.registerNetworkCallback(networkRequest, cVar);
                zVar.a = true;
            } catch (RuntimeException e6) {
                String name = e6.getClass().getName();
                Intrinsics.checkNotNullExpressionValue(name, "ex.javaClass.name");
                if (!StringsKt.x(name, "TooManyRequestsException", false, 2, (Object) null)) {
                    throw e6;
                }
                AbstractC0299u e7 = AbstractC0299u.e();
                str = l.f2685a;
                e7.b(str, "NetworkRequestConstraintController couldn't register callback", e6);
                function1.invoke(new b.C0053b(7));
            }
            return new C0054a(zVar, connectivityManager, cVar);
        }

        private a() {
        }
    }

    public /* synthetic */ c(Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
        this(function1);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        String str;
        Intrinsics.checkNotNullParameter(network, "network");
        Intrinsics.checkNotNullParameter(networkCapabilities, "networkCapabilities");
        AbstractC0299u e5 = AbstractC0299u.e();
        str = l.f2685a;
        e5.a(str, "NetworkRequestConstraintController onCapabilitiesChanged callback");
        this.f2650a.invoke(b.a.f2647a);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLost(Network network) {
        String str;
        Intrinsics.checkNotNullParameter(network, "network");
        AbstractC0299u e5 = AbstractC0299u.e();
        str = l.f2685a;
        e5.a(str, "NetworkRequestConstraintController onLost callback");
        this.f2650a.invoke(new b.C0053b(7));
    }

    private c(Function1 function1) {
        this.f2650a = function1;
    }
}
