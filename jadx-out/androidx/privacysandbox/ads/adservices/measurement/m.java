package androidx.privacysandbox.ads.adservices.measurement;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class m extends androidx.privacysandbox.ads.adservices.measurement.b {

    /* renamed from: b, reason: collision with root package name */
    private final android.adservices.measurement.MeasurementManager f10605b;

    static final class a extends x7.l implements kotlin.jvm.functions.Function2 {

        /* renamed from: a, reason: collision with root package name */
        int f10606a;

        /* renamed from: b, reason: collision with root package name */
        private /* synthetic */ java.lang.Object f10607b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.privacysandbox.ads.adservices.measurement.m f10608c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(androidx.privacysandbox.ads.adservices.measurement.n nVar, androidx.privacysandbox.ads.adservices.measurement.m mVar, v7.InterfaceC3351c interfaceC3351c) {
            super(2, interfaceC3351c);
            this.f10608c = mVar;
        }

        @Override // x7.AbstractC3459a
        public final v7.InterfaceC3351c create(java.lang.Object obj, v7.InterfaceC3351c interfaceC3351c) {
            androidx.privacysandbox.ads.adservices.measurement.m.a aVar = new androidx.privacysandbox.ads.adservices.measurement.m.a(null, this.f10608c, interfaceC3351c);
            aVar.f10607b = obj;
            return aVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final java.lang.Object invoke(O7.H h9, v7.InterfaceC3351c interfaceC3351c) {
            return ((androidx.privacysandbox.ads.adservices.measurement.m.a) create(h9, interfaceC3351c)).invokeSuspend(kotlin.Unit.f27331a);
        }

        @Override // x7.AbstractC3459a
        public final java.lang.Object invokeSuspend(java.lang.Object obj) {
            w7.b.e();
            if (this.f10606a != 0) {
                throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s7.AbstractC3244q.b(obj);
            throw null;
        }
    }

    public m(android.adservices.measurement.MeasurementManager mMeasurementManager) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(mMeasurementManager, "mMeasurementManager");
        this.f10605b = mMeasurementManager;
    }

    static /* synthetic */ java.lang.Object h(androidx.privacysandbox.ads.adservices.measurement.m mVar, androidx.privacysandbox.ads.adservices.measurement.a aVar, v7.InterfaceC3351c<? super kotlin.Unit> interfaceC3351c) {
        new O7.C0540m(w7.b.c(interfaceC3351c), 1).D();
        mVar.i();
        throw null;
    }

    static /* synthetic */ java.lang.Object j(androidx.privacysandbox.ads.adservices.measurement.m mVar, v7.InterfaceC3351c<? super java.lang.Integer> interfaceC3351c) {
        O7.C0540m c0540m = new O7.C0540m(w7.b.c(interfaceC3351c), 1);
        c0540m.D();
        mVar.i().getMeasurementApiStatus(new androidx.privacysandbox.ads.adservices.measurement.l(), R.t.a(c0540m));
        java.lang.Object x9 = c0540m.x();
        if (x9 == w7.b.e()) {
            x7.h.c(interfaceC3351c);
        }
        return x9;
    }

    static /* synthetic */ java.lang.Object k(androidx.privacysandbox.ads.adservices.measurement.m mVar, android.net.Uri uri, android.view.InputEvent inputEvent, v7.InterfaceC3351c<? super kotlin.Unit> interfaceC3351c) {
        O7.C0540m c0540m = new O7.C0540m(w7.b.c(interfaceC3351c), 1);
        c0540m.D();
        mVar.i().registerSource(uri, inputEvent, new androidx.privacysandbox.ads.adservices.measurement.l(), R.t.a(c0540m));
        java.lang.Object x9 = c0540m.x();
        if (x9 == w7.b.e()) {
            x7.h.c(interfaceC3351c);
        }
        return x9 == w7.b.e() ? x9 : kotlin.Unit.f27331a;
    }

    static /* synthetic */ java.lang.Object l(androidx.privacysandbox.ads.adservices.measurement.m mVar, androidx.privacysandbox.ads.adservices.measurement.n nVar, v7.InterfaceC3351c<? super kotlin.Unit> interfaceC3351c) {
        java.lang.Object b9 = O7.I.b(new androidx.privacysandbox.ads.adservices.measurement.m.a(nVar, mVar, null), interfaceC3351c);
        return b9 == w7.b.e() ? b9 : kotlin.Unit.f27331a;
    }

    static /* synthetic */ java.lang.Object m(androidx.privacysandbox.ads.adservices.measurement.m mVar, android.net.Uri uri, v7.InterfaceC3351c<? super kotlin.Unit> interfaceC3351c) {
        O7.C0540m c0540m = new O7.C0540m(w7.b.c(interfaceC3351c), 1);
        c0540m.D();
        mVar.i().registerTrigger(uri, new androidx.privacysandbox.ads.adservices.measurement.l(), R.t.a(c0540m));
        java.lang.Object x9 = c0540m.x();
        if (x9 == w7.b.e()) {
            x7.h.c(interfaceC3351c);
        }
        return x9 == w7.b.e() ? x9 : kotlin.Unit.f27331a;
    }

    static /* synthetic */ java.lang.Object n(androidx.privacysandbox.ads.adservices.measurement.m mVar, androidx.privacysandbox.ads.adservices.measurement.o oVar, v7.InterfaceC3351c<? super kotlin.Unit> interfaceC3351c) {
        new O7.C0540m(w7.b.c(interfaceC3351c), 1).D();
        mVar.i();
        throw null;
    }

    static /* synthetic */ java.lang.Object o(androidx.privacysandbox.ads.adservices.measurement.m mVar, androidx.privacysandbox.ads.adservices.measurement.p pVar, v7.InterfaceC3351c<? super kotlin.Unit> interfaceC3351c) {
        new O7.C0540m(w7.b.c(interfaceC3351c), 1).D();
        mVar.i();
        throw null;
    }

    @Override // androidx.privacysandbox.ads.adservices.measurement.b
    public java.lang.Object a(@org.jetbrains.annotations.NotNull androidx.privacysandbox.ads.adservices.measurement.a aVar, @org.jetbrains.annotations.NotNull v7.InterfaceC3351c<? super kotlin.Unit> interfaceC3351c) {
        return h(this, aVar, interfaceC3351c);
    }

    @Override // androidx.privacysandbox.ads.adservices.measurement.b
    public java.lang.Object b(@org.jetbrains.annotations.NotNull v7.InterfaceC3351c<? super java.lang.Integer> interfaceC3351c) {
        return j(this, interfaceC3351c);
    }

    @Override // androidx.privacysandbox.ads.adservices.measurement.b
    public java.lang.Object c(@org.jetbrains.annotations.NotNull android.net.Uri uri, android.view.InputEvent inputEvent, @org.jetbrains.annotations.NotNull v7.InterfaceC3351c<? super kotlin.Unit> interfaceC3351c) {
        return k(this, uri, inputEvent, interfaceC3351c);
    }

    @Override // androidx.privacysandbox.ads.adservices.measurement.b
    public java.lang.Object d(@org.jetbrains.annotations.NotNull androidx.privacysandbox.ads.adservices.measurement.n nVar, @org.jetbrains.annotations.NotNull v7.InterfaceC3351c<? super kotlin.Unit> interfaceC3351c) {
        return l(this, nVar, interfaceC3351c);
    }

    @Override // androidx.privacysandbox.ads.adservices.measurement.b
    public java.lang.Object e(@org.jetbrains.annotations.NotNull android.net.Uri uri, @org.jetbrains.annotations.NotNull v7.InterfaceC3351c<? super kotlin.Unit> interfaceC3351c) {
        return m(this, uri, interfaceC3351c);
    }

    @Override // androidx.privacysandbox.ads.adservices.measurement.b
    public java.lang.Object f(@org.jetbrains.annotations.NotNull androidx.privacysandbox.ads.adservices.measurement.o oVar, @org.jetbrains.annotations.NotNull v7.InterfaceC3351c<? super kotlin.Unit> interfaceC3351c) {
        return n(this, oVar, interfaceC3351c);
    }

    @Override // androidx.privacysandbox.ads.adservices.measurement.b
    public java.lang.Object g(@org.jetbrains.annotations.NotNull androidx.privacysandbox.ads.adservices.measurement.p pVar, @org.jetbrains.annotations.NotNull v7.InterfaceC3351c<? super kotlin.Unit> interfaceC3351c) {
        return o(this, pVar, interfaceC3351c);
    }

    protected final android.adservices.measurement.MeasurementManager i() {
        return this.f10605b;
    }
}
