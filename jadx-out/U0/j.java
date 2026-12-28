package U0;

/* loaded from: /home/user/ff_apk/classes.dex */
final class j extends android.net.ConnectivityManager.NetworkCallback {

    /* renamed from: a, reason: collision with root package name */
    public static final U0.j f4731a = new U0.j();

    /* renamed from: b, reason: collision with root package name */
    private static final java.lang.Object f4732b = new java.lang.Object();

    /* renamed from: c, reason: collision with root package name */
    private static final java.util.Map f4733c = new java.util.LinkedHashMap();

    /* renamed from: d, reason: collision with root package name */
    private static android.net.NetworkCapabilities f4734d;

    /* renamed from: e, reason: collision with root package name */
    private static boolean f4735e;

    static final class a extends G7.n implements kotlin.jvm.functions.Function0 {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.functions.Function1 f4736b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ android.net.ConnectivityManager f4737c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ U0.j f4738d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(kotlin.jvm.functions.Function1 function1, android.net.ConnectivityManager connectivityManager, U0.j jVar) {
            super(0);
            this.f4736b = function1;
            this.f4737c = connectivityManager;
            this.f4738d = jVar;
        }

        public final void c() {
            java.lang.String str;
            java.lang.Object obj = U0.j.f4732b;
            kotlin.jvm.functions.Function1 function1 = this.f4736b;
            android.net.ConnectivityManager connectivityManager = this.f4737c;
            U0.j jVar = this.f4738d;
            synchronized (obj) {
                try {
                    U0.j.f4733c.remove(function1);
                    if (U0.j.f4733c.isEmpty()) {
                        P0.AbstractC0581u e9 = P0.AbstractC0581u.e();
                        str = U0.l.f4746a;
                        e9.a(str, "NetworkRequestConstraintController unregister shared callback");
                        connectivityManager.unregisterNetworkCallback(jVar);
                        U0.j jVar2 = U0.j.f4731a;
                        jVar2.e(null);
                        jVar2.f(false);
                    }
                    kotlin.Unit unit = kotlin.Unit.f27331a;
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ java.lang.Object invoke() {
            c();
            return kotlin.Unit.f27331a;
        }
    }

    private j() {
    }

    public final kotlin.jvm.functions.Function0 c(android.net.ConnectivityManager connManager, android.net.NetworkRequest networkRequest, kotlin.jvm.functions.Function1 onConstraintState) {
        java.lang.String str;
        boolean canBeSatisfiedBy;
        java.lang.String str2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(connManager, "connManager");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(networkRequest, "networkRequest");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(onConstraintState, "onConstraintState");
        synchronized (f4732b) {
            try {
                java.util.Map map = f4733c;
                boolean isEmpty = map.isEmpty();
                map.put(onConstraintState, networkRequest);
                if (isEmpty) {
                    P0.AbstractC0581u e9 = P0.AbstractC0581u.e();
                    str2 = U0.l.f4746a;
                    e9.a(str2, "NetworkRequestConstraintController register shared callback");
                    connManager.registerDefaultNetworkCallback(this);
                }
                P0.AbstractC0581u e10 = P0.AbstractC0581u.e();
                str = U0.l.f4746a;
                e10.a(str, "NetworkRequestConstraintController send initial capabilities");
                canBeSatisfiedBy = networkRequest.canBeSatisfiedBy(f4731a.d(connManager));
                onConstraintState.invoke(canBeSatisfiedBy ? U0.b.a.f4708a : new U0.b.C0098b(7));
                kotlin.Unit unit = kotlin.Unit.f27331a;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return new U0.j.a(onConstraintState, connManager, this);
    }

    public final android.net.NetworkCapabilities d(android.net.ConnectivityManager connectivityManager) {
        android.net.Network activeNetwork;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(connectivityManager, "<this>");
        if (f4735e) {
            return f4734d;
        }
        activeNetwork = connectivityManager.getActiveNetwork();
        android.net.NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
        f4734d = networkCapabilities;
        f4735e = true;
        return networkCapabilities;
    }

    public final void e(android.net.NetworkCapabilities networkCapabilities) {
        f4734d = networkCapabilities;
    }

    public final void f(boolean z9) {
        f4735e = z9;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onCapabilitiesChanged(android.net.Network network, android.net.NetworkCapabilities networkCapabilities) {
        java.lang.String str;
        boolean canBeSatisfiedBy;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(network, "network");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(networkCapabilities, "networkCapabilities");
        P0.AbstractC0581u e9 = P0.AbstractC0581u.e();
        str = U0.l.f4746a;
        e9.a(str, "NetworkRequestConstraintController onCapabilitiesChanged callback");
        synchronized (f4732b) {
            try {
                f4734d = networkCapabilities;
                for (java.util.Map.Entry entry : f4733c.entrySet()) {
                    kotlin.jvm.functions.Function1 function1 = (kotlin.jvm.functions.Function1) entry.getKey();
                    canBeSatisfiedBy = ((android.net.NetworkRequest) entry.getValue()).canBeSatisfiedBy(networkCapabilities);
                    function1.invoke(canBeSatisfiedBy ? U0.b.a.f4708a : new U0.b.C0098b(7));
                }
                kotlin.Unit unit = kotlin.Unit.f27331a;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLost(android.net.Network network) {
        java.lang.String str;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(network, "network");
        P0.AbstractC0581u e9 = P0.AbstractC0581u.e();
        str = U0.l.f4746a;
        e9.a(str, "NetworkRequestConstraintController onLost callback");
        synchronized (f4732b) {
            try {
                f4734d = null;
                java.util.Iterator it = f4733c.keySet().iterator();
                while (it.hasNext()) {
                    ((kotlin.jvm.functions.Function1) it.next()).invoke(new U0.b.C0098b(7));
                }
                kotlin.Unit unit = kotlin.Unit.f27331a;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }
}
