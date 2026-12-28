package androidx.privacysandbox.ads.adservices.measurement;

import O7.H;
import O7.I;
import R.t;
import android.adservices.measurement.MeasurementManager;
import android.net.Uri;
import android.view.InputEvent;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import s7.q;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class m extends b {

    /* renamed from: b, reason: collision with root package name */
    private final MeasurementManager f7639b;

    static final class a extends x7.l implements Function2 {

        /* renamed from: a, reason: collision with root package name */
        int f7640a;

        /* renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f7641b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ m f7642c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(n nVar, m mVar, v7.c cVar) {
            super(2, cVar);
            this.f7642c = mVar;
        }

        public final v7.c create(Object obj, v7.c cVar) {
            a aVar = new a(null, this.f7642c, cVar);
            aVar.f7641b = obj;
            return aVar;
        }

        public final Object invoke(H h5, v7.c cVar) {
            return create(h5, cVar).invokeSuspend(Unit.a);
        }

        public final Object invokeSuspend(Object obj) {
            w7.b.e();
            if (this.f7640a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            q.b(obj);
            throw null;
        }
    }

    public m(MeasurementManager measurementManager) {
        Intrinsics.checkNotNullParameter(measurementManager, "mMeasurementManager");
        this.f7639b = measurementManager;
    }

    static /* synthetic */ Object h(m mVar, androidx.privacysandbox.ads.adservices.measurement.a aVar, v7.c<? super Unit> cVar) {
        new O7.m(w7.b.c(cVar), 1).D();
        mVar.i();
        throw null;
    }

    static /* synthetic */ Object j(m mVar, v7.c<? super Integer> cVar) {
        O7.m mVar2 = new O7.m(w7.b.c(cVar), 1);
        mVar2.D();
        mVar.i().getMeasurementApiStatus(new l(), t.a(mVar2));
        Object x5 = mVar2.x();
        if (x5 == w7.b.e()) {
            x7.h.c(cVar);
        }
        return x5;
    }

    static /* synthetic */ Object k(m mVar, Uri uri, InputEvent inputEvent, v7.c<? super Unit> cVar) {
        O7.m mVar2 = new O7.m(w7.b.c(cVar), 1);
        mVar2.D();
        mVar.i().registerSource(uri, inputEvent, new l(), t.a(mVar2));
        Object x5 = mVar2.x();
        if (x5 == w7.b.e()) {
            x7.h.c(cVar);
        }
        return x5 == w7.b.e() ? x5 : Unit.a;
    }

    static /* synthetic */ Object l(m mVar, n nVar, v7.c<? super Unit> cVar) {
        Object b5 = I.b(new a(nVar, mVar, null), cVar);
        return b5 == w7.b.e() ? b5 : Unit.a;
    }

    static /* synthetic */ Object m(m mVar, Uri uri, v7.c<? super Unit> cVar) {
        O7.m mVar2 = new O7.m(w7.b.c(cVar), 1);
        mVar2.D();
        mVar.i().registerTrigger(uri, new l(), t.a(mVar2));
        Object x5 = mVar2.x();
        if (x5 == w7.b.e()) {
            x7.h.c(cVar);
        }
        return x5 == w7.b.e() ? x5 : Unit.a;
    }

    static /* synthetic */ Object n(m mVar, o oVar, v7.c<? super Unit> cVar) {
        new O7.m(w7.b.c(cVar), 1).D();
        mVar.i();
        throw null;
    }

    static /* synthetic */ Object o(m mVar, p pVar, v7.c<? super Unit> cVar) {
        new O7.m(w7.b.c(cVar), 1).D();
        mVar.i();
        throw null;
    }

    @Override // androidx.privacysandbox.ads.adservices.measurement.b
    public Object a(@NotNull androidx.privacysandbox.ads.adservices.measurement.a aVar, @NotNull v7.c<? super Unit> cVar) {
        return h(this, aVar, cVar);
    }

    @Override // androidx.privacysandbox.ads.adservices.measurement.b
    public Object b(@NotNull v7.c<? super Integer> cVar) {
        return j(this, cVar);
    }

    @Override // androidx.privacysandbox.ads.adservices.measurement.b
    public Object c(@NotNull Uri uri, InputEvent inputEvent, @NotNull v7.c<? super Unit> cVar) {
        return k(this, uri, inputEvent, cVar);
    }

    @Override // androidx.privacysandbox.ads.adservices.measurement.b
    public Object d(@NotNull n nVar, @NotNull v7.c<? super Unit> cVar) {
        return l(this, nVar, cVar);
    }

    @Override // androidx.privacysandbox.ads.adservices.measurement.b
    public Object e(@NotNull Uri uri, @NotNull v7.c<? super Unit> cVar) {
        return m(this, uri, cVar);
    }

    @Override // androidx.privacysandbox.ads.adservices.measurement.b
    public Object f(@NotNull o oVar, @NotNull v7.c<? super Unit> cVar) {
        return n(this, oVar, cVar);
    }

    @Override // androidx.privacysandbox.ads.adservices.measurement.b
    public Object g(@NotNull p pVar, @NotNull v7.c<? super Unit> cVar) {
        return o(this, pVar, cVar);
    }

    protected final MeasurementManager i() {
        return this.f7639b;
    }
}
